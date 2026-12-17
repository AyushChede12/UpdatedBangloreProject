(function (window, $) {
	'use strict';

	var editingPaymentId = null;

	function ensureCancelButton() {
		if (!$('#btnCancelPaymentEdit').length && $('#btnSavePayment').length) {
			$('<a href="javascript:void(0)" id="btnCancelPaymentEdit" class="btn btn-warning" style="display:none;margin-left:6px;"> Cancel Edit</a>')
				.insertAfter('#btnSavePayment')
				.on('click', function (e) {
					e.preventDefault();
					resetPaymentForm();
				});
		}
	}

	function resetPaymentForm() {
		editingPaymentId = null;
		$('#btnSavePayment').text(' Save');
		$('#btnCancelPaymentEdit').hide();
		$('#transactionAmount').val('');
		$('#Remarks').val('');
		refreshVoucher();
	}

	function loadPayments(useFilter) {
		var params = {};
		if (useFilter) {
			var br = $('#searchBranchName').val();
			var fDt = $('#searchFromDate').val();
			var tDt = $('#searchToDate').val();
			if (br && br !== 'ALL') params.branchName = br;
			if (fDt) params.fromDate = fDt;
			if (tDt) params.toDate = tDt;
		}
		$.get('/api/accounts/payments', params, function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#paymentTableBody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="10" class="text-center text-muted">No outgoing payments found.</td></tr>');
				return;
			}
			$.each(list, function (idx, p) {
				var tr = '<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(p.reciept) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(p.txndate) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(p.selectbranch) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(p.selectledger) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(p.selectype) + '</td>' +
					'<td><span class="label label-info">' + AccountsUI.escapeHtml(p.dtransfer) + '</span></td>' +
					'<td><strong>' + AccountsUI.formatAmount(p.amount) + '</strong></td>' +
					'<td>' + AccountsUI.escapeHtml(p.narration || '-') + '</td>' +
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-payment" data-id="' + p.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-delete-payment" data-id="' + p.id + '"><i class="fa fa-trash"></i> Delete</button>' +
					'</td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});
	}

	function refreshVoucher() {
		if (editingPaymentId) return;
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#VoucherId').val(nums.paymentVoucherNo || '');
			if (!$('#entryDate').val()) {
				$('#entryDate').val(nums.today || '');
			}
		});
	}

	function savePayment() {
		var branch = $('#selectBranchName').val();
		var voucherId = $('#VoucherId').val();
		var txnDate = $('#entryDate').val();
		var crLedger = $('#selectCreditLedger').val();
		var drLedger = $('#selectDebitLedger').val();
		var mode = $('#SelectTransferMode').val();
		var amount = $('#transactionAmount').val();
		var narration = $('#Remarks').val();

		if (!branch) {
			AccountsUI.notify('Please select Branch Name.', true);
			return;
		}
		if (!crLedger || !drLedger) {
			AccountsUI.notify('Please select both Credit Ledger (Source) and Debit Ledger (Destination).', true);
			return;
		}
		if (!amount || isNaN(parseFloat(amount)) || parseFloat(amount) <= 0) {
			AccountsUI.notify('Please enter a valid Transaction Amount.', true);
			return;
		}

		var payload = {
			selectbranch: branch,
			reciept: voucherId,
			txndate: txnDate,
			selectledger: crLedger,
			selectype: drLedger,
			dtransfer: mode || 'Cash',
			amount: String(parseFloat(amount).toFixed(2)),
			narration: $.trim(narration || ''),
			createdBy: 'Admin'
		};

		var url = editingPaymentId
			? '/api/accounts/payments/update/' + editingPaymentId
			: '/api/accounts/payments/save';

		$('#btnSavePayment').prop('disabled', true);
		AccountsUI.postJson(url, payload, function (res) {
			$('#btnSavePayment').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Outgoing payment saved successfully.', false);
			resetPaymentForm();
			loadPayments(false);
		}, function (err) {
			$('#btnSavePayment').prop('disabled', false);
			AccountsUI.notify(err, true);
		});
	}

	$(document).ready(function () {
		ensureCancelButton();
		AccountsUI.loadBranches($('#searchBranchName'), null, true);
		AccountsUI.loadBranches($('#selectBranchName'), null, false);
		AccountsUI.loadLedgers($('#selectCreditLedger'), null, false);
		AccountsUI.loadLedgers($('#selectDebitLedger'), null, false);

		var $mode = $('#SelectTransferMode');
		if ($mode.find('option').length <= 1) {
			$mode.empty().append(
				'<option value="">-- Select Transfer Mode --</option>' +
				'<option value="Cash">Cash</option>' +
				'<option value="NEFT">NEFT</option>' +
				'<option value="RTGS">RTGS</option>' +
				'<option value="IMPS">IMPS</option>' +
				'<option value="Cheque">Cheque</option>' +
				'<option value="UPI">UPI</option>'
			);
		}

		refreshVoucher();
		loadPayments(false);

		$('#ContentPlaceHolder1_btnSearch, #btnShowPayment').on('click', function (e) {
			e.preventDefault();
			loadPayments($(this).attr('id') === 'ContentPlaceHolder1_btnSearch');
		});

		$('#btnSavePayment').on('click', function (e) {
			e.preventDefault();
			savePayment();
		});

		$('#paymentTableBody').on('click', '.btn-edit-payment', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/payments/' + id, function (res) {
				var p = res && res.data;
				if (!p) return;
				editingPaymentId = p.id;
				$('#selectBranchName').val(p.selectbranch || '');
				$('#VoucherId').val(p.reciept || '');
				$('#entryDate').val(p.txndate || '');
				$('#selectCreditLedger').val(p.selectledger || '');
				$('#selectDebitLedger').val(p.selectype || '');
				$('#SelectTransferMode').val(p.dtransfer || 'Cash');
				$('#transactionAmount').val(p.amount || '');
				$('#Remarks').val(p.narration || '');
				$('#btnSavePayment').text(' Update Payment');
				$('#btnCancelPaymentEdit').show();
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#paymentTableBody').on('click', '.btn-delete-payment', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this outgoing payment entry? Synced Account/Bank transactions will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/payments/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Payment deleted.', false);
				if (editingPaymentId === id) resetPaymentForm();
				loadPayments(false);
			});
		});
	});
})(window, jQuery);
