(function (window, $) {
	'use strict';

	var ledgersCache = [];
	var editingEntryId = null;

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

	function ensureCancelButton() {
		if (!$('#btnCancelEdit').length && $('#btnSave').length) {
			$('<input type="button" id="btnCancelEdit" value="Cancel Edit" class="btn btn-warning pull-right margin-r-5" style="display:none;" />')
				.insertBefore('#btnSave')
				.on('click', resetFormMode);
		}
	}

	function resetFormMode() {
		editingEntryId = null;
		$('#btnSave').val('Save Entry');
		$('#btnCancelEdit').hide();
		$('#amount').val('');
		$('#penaultyAmount').val('0');
		$('#specialInstruction').val('');
		$('#cashierNarration').val('');
		refreshVoucherAndScroll();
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
					'<br><small class="text-info">Bal: ' + AccountsUI.formatAmount(row.balance) + '</small></td>' +
					'<td><span class="label ' + badgeClass + '">' + AccountsUI.escapeHtml(row.paymentType) + '</span></td>' +
					'<td>' + AccountsUI.escapeHtml(accInfo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(row.narration || row.specialInstruction || '-') + '</td>' +
					'<td>' + AccountsUI.escapeHtml(row.createdBy || 'Admin') + '</td>' +
					'<td>' + AccountsUI.escapeHtml(row.voucherNo) + '</td>' +
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-entry" data-id="' + row.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-delete-entry" data-id="' + row.id + '"><i class="fa fa-trash"></i> Delete</button>' +
					'</td>' +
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
			var dlNameId = 'glHeadNameDatalist';
			var $dlName = $('#' + dlNameId);
			if (!$dlName.length) {
				$dlName = $('<datalist id="' + dlNameId + '"></datalist>').appendTo('body');
			}
			$dlName.empty();
			$.each(ledgersCache, function (_, l) {
				$dl.append('<option value="' + AccountsUI.escapeHtml(l.glHeadNo) + '">' + AccountsUI.escapeHtml(l.ledgername) + ' (' + AccountsUI.escapeHtml(l.selectgroup) + ')</option>');
				$dlName.append('<option value="' + AccountsUI.escapeHtml(l.ledgername) + '">GL No: ' + AccountsUI.escapeHtml(l.glHeadNo) + '</option>');
			});
			$('#glHeadNo').attr('list', dlId);
			$('#selectGlHead').attr('list', dlNameId);
			if (ledgersCache.length && !$('#glHeadNo').val()) {
				$('#glHeadNo').val(ledgersCache[0].glHeadNo);
				$('#selectGlHead').val(ledgersCache[0].ledgername);
			}
		});
	}

	function refreshVoucherAndScroll() {
		if (editingEntryId) return;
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
			paymentType: $('input[name="paymentType"]:checked').val() || 'CREDIT'
		};

		var url = editingEntryId
			? '/api/accounts/ledger-entries/update/' + editingEntryId
			: '/api/accounts/ledger-entries/save';

		$('#btnSave').prop('disabled', true);
		AccountsUI.postJson(url, payload, function (res) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Cashier entry saved successfully.', false);
			if (payload.accountNo) {
				AccountsUI.lookupAccount(payload.accountNo, null, function (acc) {
					$('#balance').val(acc.balance);
				});
			}
			resetFormMode();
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
	window.setTheValueOfINDemonination = function () {};

	$(document).ready(function () {
		ensureCancelButton();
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

		$('#dataTable tbody').on('click', '.btn-edit-entry', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/ledger-entries/' + id, function (res) {
				var e = res && res.data;
				if (!e) return;
				editingEntryId = e.id;
				$('#voucherNo').val(e.voucherNo || '');
				$('#scroll').val(e.scrollNo || '');
				$('#entryDate').val(e.entryDate || '');
				$('#branchCode').val(e.branchCode || '');
				if (e.branchName) $('#selectBranch').val(e.branchName);
				$('#glHeadNo').val(e.glHeadNo || '');
				$('#selectGlHead').val(e.glHeadName || '');
				$('#accountNo').val(e.accountNo || '');
				$('#selectAccountHolder').val(e.accountHolder || '');
				$('#balance').val(e.balance !== undefined ? e.balance : '');
				$('#panAadhar').val(e.panAadhar || '');
				$('#amount').val(e.amount || '');
				$('#penaultyAmount').val(e.penaltyAmount || 0);
				$('#specialInstruction').val(e.specialInstruction || '');
				$('#cashierNarration').val(e.narration || '');
				$('input[name="paymentType"][value="' + (e.paymentType || 'CREDIT').toUpperCase() + '"]').prop('checked', true);
				$('#btnSave').val('Update Entry');
				$('#btnCancelEdit').show();
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#dataTable tbody').on('click', '.btn-delete-entry', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this entry? Account balance and synced Account/Bank Transaction rows will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/ledger-entries/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Entry deleted.', false);
				if (editingEntryId === id) resetFormMode();
				loadLedgerEntriesTable();
			});
		});
	});
})(window, jQuery);
