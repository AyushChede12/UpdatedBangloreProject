(function (window, $) {
	'use strict';

	function loadJournalsTable(useFilter) {
		var params = {};
		if (useFilter) {
			var br = $('#selectbranch').val();
			var fDt = $('#fromdate').val();
			var tDt = $('#todate').val();
			if (br && br !== 'ALL') params.branchName = br;
			if (fDt) params.fromDate = fDt;
			if (tDt) params.toDate = tDt;
		}
		$.get('/api/accounts/journals', params, function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#journalTableBody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="9" class="text-center text-muted">No journal vouchers found.</td></tr>');
				return;
			}
			$.each(list, function (idx, j) {
				var tr = '<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(j.receiptno) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(j.txndate) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(j.selectbranch) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(j.selectcrledger) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(j.selectdrledger) + '</td>' +
					'<td><strong>' + AccountsUI.formatAmount(j.amount) + '</strong></td>' +
					'<td>' + AccountsUI.escapeHtml(j.remarks || '-') + '</td>' +
					'<td><button type="button" class="btn btn-xs btn-danger btn-delete-journal" data-id="' + j.id + '"><i class="fa fa-trash"></i> Delete</button></td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});
	}

	function refreshVoucher() {
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#receiptno').val(nums.journalVoucherNo || '');
			if (!$('#txndate').val()) {
				$('#txndate').val(nums.today || '');
			}
		});
	}

	function saveJournal() {
		var branch = $('#selectbranchs').val();
		var cr = $('#selectcrledger').val();
		var dr = $('#selectdrledger').val();
		var amt = $('#amount').val();

		if (!branch) {
			AccountsUI.notify('Please select Branch.', true);
			return;
		}
		if (!cr || !dr) {
			AccountsUI.notify('Please select both Credit Ledger and Debit Ledger.', true);
			return;
		}
		if (!amt || isNaN(parseFloat(amt)) || parseFloat(amt) <= 0) {
			AccountsUI.notify('Please enter a valid Amount greater than 0.', true);
			return;
		}

		var payload = {
			selectbranch: branch,
			receiptno: $('#receiptno').val() || '',
			txndate: $('#txndate').val() || '',
			selectcrledger: cr,
			selectdrledger: dr,
			amount: String(parseFloat(amt).toFixed(2)),
			remarks: $.trim($('#remarks').val() || ''),
			createdBy: 'Admin'
		};

		$('#btnSaveJournal').prop('disabled', true);
		AccountsUI.postJson('/api/accounts/journals/save', payload, function (res) {
			$('#btnSaveJournal').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Journal voucher posted.', false);
			$('#amount, #remarks').val('');
			refreshVoucher();
			loadJournalsTable(false);
		}, function (err) {
			$('#btnSaveJournal').prop('disabled', false);
			AccountsUI.notify(err, true);
		});
	}

	$(document).ready(function () {
		AccountsUI.loadBranches($('#selectbranch'), null, true);
		AccountsUI.loadBranches($('#selectbranchs'), null, false);
		AccountsUI.loadLedgers($('#selectcrledger'), null, false);
		AccountsUI.loadLedgers($('#selectdrledger'), null, false);
		refreshVoucher();
		loadJournalsTable(false);

		$('#btnSearchJournal').on('click', function (e) {
			e.preventDefault();
			loadJournalsTable(true);
		});

		$('#btnSaveJournal').on('click', function (e) {
			e.preventDefault();
			saveJournal();
		});

		$('#btnResetJournal').on('click', function (e) {
			e.preventDefault();
			$('#amount, #remarks').val('');
			$('#selectcrledger, #selectdrledger').val('');
			refreshVoucher();
		});

		$('#journalTableBody').on('click', '.btn-delete-journal', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this manual journal voucher?')) return;
			AccountsUI.postAction('/api/accounts/journals/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Journal entry deleted.', false);
				loadJournalsTable(false);
			});
		});
	});
})(window, jQuery);
