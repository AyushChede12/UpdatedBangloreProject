(function (window, $) {
	'use strict';

	var ledgersCache = [];

	function resolveGlHeadByNo(glNo) {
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

	function resolveGlHeadByName(name) {
		var q = $.trim(name).toLowerCase();
		if (!q) return;
		var match = ledgersCache.find(function (l) {
			return (l.ledgername || '').toLowerCase() === q;
		});
		if (match) {
			$('#glHeadNo').val(match.glHeadNo);
			$('#selectGlHead').val(match.ledgername);
		}
	}

	function populatePendingDropdown(entries) {
		var $pending = $('#pendingTransaction');
		if (!$pending.length) return;
		$pending.empty().append('<option value="">-- Recent / Pending Vouchers --</option>');
		$.each(entries.slice(0, 15), function (_, item) {
			$pending.append(
				'<option value="' + AccountsUI.escapeHtml(item.voucherNo) + '">' +
				AccountsUI.escapeHtml(item.voucherNo) + ' - ' +
				AccountsUI.escapeHtml(item.accountHolder || item.glHeadName || '') +
				' (Rs. ' + AccountsUI.formatAmount(item.amount) + ')' +
				'</option>'
			);
		});
	}

	function loadLedgerEntriesTable() {
		$.get('/api/accounts/ledger-entries', function (res) {
			var list = (res && res.data) ? res.data : [];
			populatePendingDropdown(list);
			var $tbody = $('#dataTable tbody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="10" class="text-center text-muted">No cashier / ledger entries found.</td></tr>');
				return;
			}
			$.each(list, function (idx, row) {
				var badgeClass = row.paymentType === 'DEBIT' ? 'label-danger' : 'label-success';
				var accInfo = [row.glHeadName, row.accountNo, row.accountHolder].filter(Boolean).join(' | ');
				var tr = '<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(row.scrollNo || row.voucherNo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(row.entryDate) + '</td>' +
					'<td><strong>' + AccountsUI.formatAmount(row.amount) + '</strong>' +
					(row.penaltyAmount > 0 ? '<br><small class="text-muted">Penalty: ' + AccountsUI.formatAmount(row.penaltyAmount) + '</small>' : '') +
					'</td>' +
					'<td><span class="label ' + badgeClass + '">' + AccountsUI.escapeHtml(row.paymentType) + '</span></td>' +
					'<td>' + AccountsUI.escapeHtml(accInfo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(row.narration || row.specialInstruction || '-') + '</td>' +
					'<td>' + AccountsUI.escapeHtml(row.createdBy || 'Admin') + '</td>' +
					'<td>' + AccountsUI.escapeHtml(row.voucherNo) + '</td>' +
					'<td><button type="button" class="btn btn-xs btn-danger btn-delete-entry" data-id="' + row.id + '"><i class="fa fa-trash"></i> Delete</button></td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});
	}

	function initLedgersDatalist() {
		$.get('/api/accounts/ledgers', function (res) {
			ledgersCache = (res && res.data) ? res.data : [];
			var dlId = 'glHeadDatalist';
			var $dl = $('#' + dlId);
			if (!$dl.length) {
				$dl = $('<datalist id="' + dlId + '"></datalist>').appendTo('body');
			}
			$dl.empty();
			$.each(ledgersCache, function (_, l) {
				$dl.append('<option value="' + AccountsUI.escapeHtml(l.glHeadNo) + '">' + AccountsUI.escapeHtml(l.ledgername) + ' (' + AccountsUI.escapeHtml(l.selectgroup) + ')</option>');
			});
			$('#glHeadNo').attr('list', dlId);
			if (ledgersCache.length && !$('#glHeadNo').val()) {
				$('#glHeadNo').val(ledgersCache[0].glHeadNo);
				$('#selectGlHead').val(ledgersCache[0].ledgername);
			}
		});
	}

	function refreshVoucherAndScroll() {
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#voucherNo').val(nums.ledgerVoucherNo || '');
			$('#scroll').val(nums.scrollNo || '');
			$('#entryDate').val(nums.today || '');
		});
	}

	function saveDataCashier() {
		var amountVal = parseFloat($('#amount').val());
		if (isNaN(amountVal) || amountVal <= 0) {
			AccountsUI.notify('Please enter a valid Amount greater than 0.', true);
			return;
		}
		var payload = {
			pendingTransaction: $('#pendingTransaction').val() || '',
			branchCode: $('#branchCode').val() || '',
			branchName: $('#selectBranch').val() || '',
			glHeadNo: $('#glHeadNo').val() || '',
			glHeadName: $('#selectGlHead').val() || '',
			accountNo: $('#accountNo').val() || '',
			accountHolder: $('#selectAccountHolder').val() || '',
			balance: parseFloat($('#balance').val()) || 0,
			panAadhar: $('#panAadhar').val() || '',
			amount: amountVal,
			penaltyAmount: parseFloat($('#penaultyAmount').val()) || 0,
			scrollNo: $('#scroll').val() || '',
			entryDate: $('#entryDate').val() || '',
			specialInstruction: $.trim($('#specialInstruction').val() || ''),
			narration: $.trim($('#cashierNarration').val() || ''),
			voucherNo: $('#voucherNo').val() || '',
			paymentType: $('input[name="paymentType"]:checked').val() || $('#paymentType').val() || 'CREDIT'
		};

		$('#btnSave').prop('disabled', true);
		AccountsUI.postJson('/api/accounts/ledger-entries/save', payload, function (res) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Cashier entry saved successfully.', false);
			$('#amount').val('');
			$('#penaultyAmount').val('0');
			$('#specialInstruction').val('');
			$('#cashierNarration').val('');
			refreshVoucherAndScroll();
			if (payload.accountNo) {
				AccountsUI.lookupAccount(payload.accountNo, null, function (acc) {
					$('#balance').val(acc.balance);
				});
			}
			loadLedgerEntriesTable();
		}, function (errMsg) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify(errMsg, true);
		});
	}

	window.saveDataCashier = saveDataCashier;
	window.getTheValueInFields2 = function () {
		resolveGlHeadByNo($('#glHeadNo').val());
	};
	window.setthroughAccountNo = function () {
		var accNo = $('#accountNo').val();
		if (!accNo) return;
		AccountsUI.lookupAccount(accNo, null, function (acc) {
			$('#selectAccountHolder').val(acc.customerName || '');
			$('#balance').val(acc.balance !== undefined ? acc.balance : 0);
			if (acc.panAadhar) $('#panAadhar').val(acc.panAadhar);
			if (acc.branchName) {
				$('#selectBranch').val(acc.branchName).trigger('change');
			}
		}, function () {
			$('#selectAccountHolder').val('');
			$('#balance').val('');
		});
	};
	window.setTheValueOfINDemonination = function () {
		// kept for JSP onchange compatibility
	};

	$(document).ready(function () {
		AccountsUI.loadBranches($('#selectBranch'), $('#branchCode'), false);
		initLedgersDatalist();
		AccountsUI.populateSavingsHolders(null, $('#accountNo'), function (acc) {
			$('#selectAccountHolder').val(acc.customerName || '');
			$('#balance').val(acc.balance !== undefined ? acc.balance : 0);
			if (acc.panAadhar) $('#panAadhar').val(acc.panAadhar);
			if (acc.branchName) $('#selectBranch').val(acc.branchName).trigger('change');
		});
		refreshVoucherAndScroll();
		loadLedgerEntriesTable();

		$('#glHeadNo').on('input change blur', function () {
			resolveGlHeadByNo($(this).val());
		});
		$('#selectGlHead').on('change blur', function () {
			resolveGlHeadByName($(this).val());
		});

		$('#dataTable tbody').on('click', '.btn-delete-entry', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Are you sure you want to delete this entry? Account balance will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/ledger-entries/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Entry deleted.', false);
				loadLedgerEntriesTable();
			});
		});
	});
})(window, jQuery);
