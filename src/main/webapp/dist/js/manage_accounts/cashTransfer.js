(function (window, $) {
	'use strict';

	var editingTransferId = null;

	function resetTransferForm() {
		editingTransferId = null;
		$('#btnSave').val('Debit / Transfer');
		$('#accountNo, #searchAccountHolder, #selectAccountHolder, #balanceDebit, #unclearBalance, #transAmount, #toAccountNo, #toGlHead, #remarks').val('');
		refreshVoucher();
	}

	function loadGlDropdown() {
		$.get('/api/accounts/ledgers', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $dd = $('#numberDropdown');
			var $dl = $('#transferGlNameDatalist');
			if (!$dl.length) $dl = $('<datalist id="transferGlNameDatalist"></datalist>').appendTo('body');
			$dl.empty();
			$dd.empty().append('<option value="">-- Select G.L. Head No --</option>');
			$.each(list, function (_, l) {
				$dd.append(
					'<option value="' + AccountsUI.escapeHtml(l.glHeadNo) + '" data-name="' + AccountsUI.escapeHtml(l.ledgername) + '">' +
					AccountsUI.escapeHtml(l.glHeadNo + ' - ' + l.ledgername) +
					'</option>'
				);
				$dl.append('<option value="' + AccountsUI.escapeHtml(l.ledgername) + '">GL No: ' + AccountsUI.escapeHtml(l.glHeadNo) + '</option>');
			});
			$('#selectGlHead, #toGlHead').attr('list', 'transferGlNameDatalist');
			$dd.off('change.trfGl').on('change.trfGl', function () {
				var name = $(this).find('option:selected').attr('data-name') || '';
				$('#selectGlHead').val(name);
			});
		});
	}

	function loadTransfersTable() {
		$.get('/api/accounts/transfers', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#transferTableBody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="9" class="text-center text-muted">No transfers recorded yet.</td></tr>');
				return;
			}
			$.each(list, function (idx, t) {
				var tr = '<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(t.voucherNo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(t.entryDate) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(t.glHeadName || t.glHeadNo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(t.accountNo) + (t.toAccountNo ? ' -> ' + AccountsUI.escapeHtml(t.toAccountNo) : '') + '</td>' +
					'<td>' + AccountsUI.escapeHtml(t.accountHolder) + '</td>' +
					'<td>' + AccountsUI.formatAmount(t.balance) + '</td>' +
					'<td><strong>' + AccountsUI.formatAmount(t.transAmount) + '</strong></td>' +
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-transfer" data-id="' + t.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-delete-transfer" data-id="' + t.id + '"><i class="fa fa-trash"></i> Reverse/Delete</button>' +
					'</td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});
	}

	function refreshVoucher() {
		if (editingTransferId) return;
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#voucherNo').val(nums.transferVoucherNo || '');
			if ($('#entryDate').length && !$('#entryDate').val()) {
				$('#entryDate').val(nums.today || '');
			}
		});
	}

	function saveTransfer() {
		var amt = parseFloat($('#transAmount').val());
		if (isNaN(amt) || amt <= 0) {
			AccountsUI.notify('Please enter a valid Transfer Amount greater than 0.', true);
			return;
		}
		var payload = {
			voucherNo: $('#voucherNo').val() || '',
			entryDate: $('#entryDate').val() || '',
			branchCode: $('#branchCode').val() || '',
			branchName: $('#selectBranch').val() || '',
			glHeadNo: $('#numberDropdown').val() || '',
			glHeadName: $('#selectGlHead').val() || '',
			accountNo: $('#accountNo').val() || '',
			accountHolder: $('#selectAccountHolder').val() || $('#searchAccountHolder').val() || '',
			balance: parseFloat($('#balanceDebit').val()) || 0,
			unclearBalance: parseFloat($('#unclearBalance').val()) || 0,
			transAmount: amt,
			toAccountNo: $('#toAccountNo').val() || '',
			toGlHead: $('#toGlHead').val() || '',
			remarks: $('#remarks').val() || ''
		};

		var url = editingTransferId
			? '/api/accounts/transfers/update/' + editingTransferId
			: '/api/accounts/transfers/save';

		$('#btnSave').prop('disabled', true);
		AccountsUI.postJson(url, payload, function (res) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Transfer completed successfully.', false);
			if (payload.accountNo) {
				AccountsUI.lookupAccount(payload.accountNo, null, function (acc) {
					$('#balanceDebit').val(acc.balance);
				});
			}
			resetTransferForm();
			loadTransfersTable();
		}, function (err) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify(err, true);
		});
	}

	window.getBranchCodeByBranchName = function () {
		var code = $('#selectBranch option:selected').attr('data-code') || '';
		$('#branchCode').val(code);
	};

	$(document).ready(function () {
		AccountsUI.loadBranches($('#selectBranch'), $('#branchCode'), false);
		loadGlDropdown();
		AccountsUI.populateSavingsHolders($('#selectAccountHolder'), $('#accountNo'), function (acc) {
			$('#searchAccountHolder').val(acc.customerName || '');
			$('#selectAccountHolder').val(acc.customerName || '');
			$('#balanceDebit').val(acc.balance !== undefined ? acc.balance : 0);
			$('#unclearBalance').val(acc.unclearBalance !== undefined ? acc.unclearBalance : 0);
			if (acc.branchName) $('#selectBranch').val(acc.branchName).trigger('change');
		});
		if ($('#toAccountNo').length) {
			$('#toAccountNo').attr('list', 'accountsSavingsDatalist');
		}
		refreshVoucher();
		loadTransfersTable();

		$('#searchAccountHolder').on('change blur', function () {
			var q = $.trim($(this).val());
			if (!q) return;
			AccountsUI.lookupAccount(null, q, function (acc) {
				$('#accountNo').val(acc.accountNo || '');
				$('#selectAccountHolder').val(acc.customerName || '');
				$('#balanceDebit').val(acc.balance !== undefined ? acc.balance : 0);
				$('#unclearBalance').val(acc.unclearBalance !== undefined ? acc.unclearBalance : 0);
			});
		});

		$('#btnSave').on('click', function (e) {
			e.preventDefault();
			saveTransfer();
		});

		$('#btnDelete').on('click', function (e) {
			e.preventDefault();
			resetTransferForm();
		});

		$('#transferTableBody').on('click', '.btn-edit-transfer', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/transfers/' + id, function (res) {
				var t = res && res.data;
				if (!t) return;
				editingTransferId = t.id;
				$('#voucherNo').val(t.voucherNo || '');
				$('#entryDate').val(t.entryDate || '');
				$('#branchCode').val(t.branchCode || '');
				$('#selectBranch').val(t.branchName || '');
				$('#numberDropdown').val(t.glHeadNo || '');
				$('#selectGlHead').val(t.glHeadName || '');
				$('#accountNo').val(t.accountNo || '');
				$('#searchAccountHolder, #selectAccountHolder').val(t.accountHolder || '');
				$('#balanceDebit').val(t.balance !== undefined ? t.balance : '');
				$('#unclearBalance').val(t.unclearBalance || 0);
				$('#transAmount').val(t.transAmount || '');
				$('#toAccountNo').val(t.toAccountNo || '');
				$('#toGlHead').val(t.toGlHead || '');
				$('#remarks').val(t.remarks || '');
				$('#btnSave').val('Update Transfer');
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#transferTableBody').on('click', '.btn-delete-transfer', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Reverse and delete this transfer entry?')) return;
			AccountsUI.postAction('/api/accounts/transfers/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Transfer reversed.', false);
				if (editingTransferId === id) resetTransferForm();
				loadTransfersTable();
			});
		});
	});
})(window, jQuery);
