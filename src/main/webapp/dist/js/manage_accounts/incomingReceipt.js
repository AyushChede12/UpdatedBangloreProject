(function (window, $) {
	'use strict';

	var ledgersCache = [];

	function resolveGlByNo(glNo) {
		var code = $.trim(glNo);
		if (!code) return;
		var match = ledgersCache.find(function (l) {
			return String(l.glHeadNo || '') === code || String(l.id || '') === code;
		});
		if (match) {
			$('#selectGlHead').val(match.ledgername);
			$('#glHeadNo').val(match.glHeadNo);
		}
	}

	function syncInstrumentFields() {
		var amt = parseFloat($('#amount').val());
		if (isNaN(amt) || amt <= 0) {
			$('#instrumentAmount').val('');
			$('#amountInWords').val('');
			return;
		}
		$('#instrumentAmount').val(amt.toFixed(2));
		$('#amountInWords').val(AccountsUI.numberToWords(amt));
		if (!$('#instrumentDate').val()) {
			$('#instrumentDate').val($('#entryDate').val() || new Date().toISOString().slice(0, 10));
		}
		if (!$('#inFavourOf').val() && $('#selectAccountHolder').val()) {
			$('#inFavourOf').val($('#selectAccountHolder').val());
		}
	}

	function loadReceiptsTable() {
		$.get('/api/accounts/receipts', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#tboady');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="9" class="text-center text-muted">No incoming receipts recorded yet.</td></tr>');
				return;
			}
			$.each(list, function (idx, r) {
				var statusBadge = r.status === 'CLEARED' ? 'label-success' : 'label-warning';
				var tr = '<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.voucherNo || r.id) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.glHeadName || r.glHeadNo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.accountNo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.accountHolder) + '</td>' +
					'<td>' + AccountsUI.formatAmount(r.accountBalance) + '</td>' +
					'<td><strong>' + AccountsUI.formatAmount(r.amount) + '</strong> (' + AccountsUI.escapeHtml(r.instrumentType || r.modeCashBank) + ')</td>' +
					'<td><span class="label ' + statusBadge + '">' + AccountsUI.escapeHtml(r.status) + '</span></td>' +
					'<td><button type="button" class="btn btn-xs btn-danger btn-delete-receipt" data-id="' + r.id + '"><i class="fa fa-trash"></i> Delete</button></td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});
	}

	function refreshNumbers() {
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#voucherNo').val(nums.receiptVoucherNo || '');
			$('#entryDate').val(nums.today || '');
			$('#instrumentDate').val(nums.today || '');
			var $scroll = $('#scroll');
			if ($scroll.length) {
				$scroll.empty().append('<option value="' + AccountsUI.escapeHtml(nums.scrollNo) + '">' + AccountsUI.escapeHtml(nums.scrollNo) + '</option>');
			}
		});
	}

	function saveReceipt() {
		var amt = parseFloat($('#amount').val());
		if (isNaN(amt) || amt <= 0) {
			AccountsUI.notify('Please enter a valid Transaction Amount greater than 0.', true);
			return;
		}
		var payload = {
			voucherNo: $('#voucherNo').val() || '',
			entryDate: $('#entryDate').val() || '',
			scrollNo: $('#scroll').val() || '',
			modeCashBank: $('input[name="typeCashBank"]:checked').val() || 'Bank',
			bankOrCash: $('#debitBank').val() || 'Cash',
			glHeadNoSource: $('#glHeadNodebit').val() || '',
			sourceBalance: parseFloat($('#debitBalance').val()) || 0,
			details: $('#details').val() || '',
			branchCode: $('#branchCode').val() || '',
			branchName: $('#creditBank').val() || '',
			glHeadNo: $('#glHeadNo').val() || '',
			glHeadName: $('#selectGlHead').val() || '',
			accountNo: $('#accountNo').val() || '',
			accountHolder: $('#selectAccountHolder').val() || $('#searchAccountHolder').val() || '',
			accountBalance: parseFloat($('#balance').val()) || 0,
			unclearBalance: parseFloat($('#unclearBalance').val()) || 0,
			amount: amt,
			transactionType: ($('input[name="transactionType"]:checked').val() || 'CREDIT').toUpperCase(),
			instrumentType: $('#instrumentType').val() || 'Cash',
			instrumentAmount: parseFloat($('#instrumentAmount').val()) || amt,
			amountInWords: $('#amountInWords').val() || AccountsUI.numberToWords(amt),
			instrumentDate: $('#instrumentDate').val() || $('#entryDate').val(),
			instrumentNo: $('#instrumentNo').val() || '',
			inFavourOf: $('#inFavourOf').val() || '',
			bankName: $('#bankName').val() || '',
			bankBranch: $('#bankBranch').val() || '',
			drawnOnBank: $('#drawnOnBank').val() || '',
			drawnOnBranch: $('#drawnOnBranch').val() || ''
		};

		$('#btnSave').prop('disabled', true);
		AccountsUI.postJson('/api/accounts/receipts/save', payload, function (res) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Incoming receipt saved.', false);
			$('#amount, #instrumentAmount, #amountInWords, #instrumentNo, #details').val('');
			refreshNumbers();
			if (payload.accountNo) {
				AccountsUI.lookupAccount(payload.accountNo, null, function (acc) {
					$('#balance').val(acc.balance);
					$('#unclearBalance').val(acc.unclearBalance || 0);
				});
			}
			loadReceiptsTable();
		}, function (err) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify(err, true);
		});
	}

	window.getTheValueInFields = function () {
		var $opt = $('#debitBank option:selected');
		$('#glHeadNodebit').val($opt.attr('data-gl') || '');
		$('#accountNoBank').val($opt.attr('data-acc') || '');
		$('#debitBalance').val($opt.attr('data-bal') || '0');
	};
	window.getTheValueInFields2 = function () {
		resolveGlByNo($('#glHeadNo').val());
	};
	window.setthroughAccountNo = function () {
		var accNo = $('#accountNo').val();
		if (!accNo) return;
		AccountsUI.lookupAccount(accNo, null, function (acc) {
			$('#searchAccountHolder').val(acc.customerName || '');
			$('#selectAccountHolder').val(acc.customerName || '');
			$('#balance').val(acc.balance !== undefined ? acc.balance : 0);
			$('#unclearBalance').val(acc.unclearBalance !== undefined ? acc.unclearBalance : 0);
			$('#inFavourOf').val(acc.customerName || '');
			if (acc.branchName) $('#creditBank').val(acc.branchName).trigger('change');
		});
	};
	window.setTheintrumentDetails = syncInstrumentFields;

	$(document).ready(function () {
		AccountsUI.loadBranches($('#creditBank'), $('#branchCode'), false);
		AccountsUI.loadBanks($('#debitBank'), true);
		$.get('/api/accounts/ledgers', function (res) {
			ledgersCache = (res && res.data) ? res.data : [];
			var dlId = 'receiptGlDatalist';
			var $dl = $('#' + dlId);
			if (!$dl.length) $dl = $('<datalist id="' + dlId + '"></datalist>').appendTo('body');
			$dl.empty();
			$.each(ledgersCache, function (_, l) {
				$dl.append('<option value="' + AccountsUI.escapeHtml(l.glHeadNo) + '">' + AccountsUI.escapeHtml(l.ledgername) + '</option>');
			});
			$('#glHeadNo').attr('list', dlId);
			if (ledgersCache.length && !$('#glHeadNo').val()) {
				$('#glHeadNo').val(ledgersCache[0].glHeadNo);
				$('#selectGlHead').val(ledgersCache[0].ledgername);
			}
		});

		AccountsUI.populateSavingsHolders(null, $('#accountNo'), function (acc) {
			$('#searchAccountHolder').val(acc.customerName || '');
			$('#selectAccountHolder').val(acc.customerName || '');
			$('#balance').val(acc.balance !== undefined ? acc.balance : 0);
			$('#unclearBalance').val(acc.unclearBalance !== undefined ? acc.unclearBalance : 0);
			$('#inFavourOf').val(acc.customerName || '');
			if (acc.branchName) $('#creditBank').val(acc.branchName).trigger('change');
		});

		$('#instrumentType').empty().append(
			'<option value="Cash">Cash</option>' +
			'<option value="Cheque">Cheque</option>' +
			'<option value="DD">Demand Draft (DD)</option>' +
			'<option value="NEFT">NEFT</option>' +
			'<option value="RTGS">RTGS</option>' +
			'<option value="IMPS">IMPS</option>' +
			'<option value="UPI">UPI</option>'
		);

		refreshNumbers();
		loadReceiptsTable();

		$('#glHeadNo').on('input change blur', function () {
			resolveGlByNo($(this).val());
		});
		$('#amount').on('input change blur', syncInstrumentFields);
		$('input[name="typeCashBank"]').on('change', function () {
			if ($(this).val() === 'Cash') {
				$('#debitBank').val('Cash').trigger('change');
				$('#instrumentType').val('Cash');
			}
		});

		$('#btnSave').on('click', function (e) {
			e.preventDefault();
			saveReceipt();
		});

		$('#tboady').on('click', '.btn-delete-receipt', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this receipt entry? Cleared balance will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/receipts/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Receipt deleted.', false);
				loadReceiptsTable();
			});
		});
	});
})(window, jQuery);
