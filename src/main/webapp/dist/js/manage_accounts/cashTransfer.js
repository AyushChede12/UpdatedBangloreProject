(function (window, $) {
	'use strict';

	function loadGlDropdown() {
		$.get('/api/accounts/ledgers', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $dd = $('#numberDropdown');
			$dd.empty().append('<option value="">-- Select G.L. Head No --</option>');
			$.each(list, function (_, l) {
				$dd.append(
					'<option value="' + AccountsUI.escapeHtml(l.glHeadNo) + '" data-name="' + AccountsUI.escapeHtml(l.ledgername) + '">' +
					AccountsUI.escapeHtml(l.glHeadNo + ' - ' + l.ledgername) +
					'</option>'
				);
			});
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
					'<td><button type="button" class="btn btn-xs btn-danger btn-delete-transfer" data-id="' + t.id + '"><i class="fa fa-trash"></i> Reverse/Delete</button></td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});
	}

	function refreshVoucher() {
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#voucherNo').val(nums.transferVoucherNo || '');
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

		$('#btnSave').prop('disabled', true);
		AccountsUI.postJson('/api/accounts/transfers/save', payload, function (res) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Transfer completed successfully.', false);
			$('#transAmount, #toAccountNo, #remarks').val('');
			refreshVoucher();
			if (payload.accountNo) {
				AccountsUI.lookupAccount(payload.accountNo, null, function (acc) {
					$('#balanceDebit').val(acc.balance);
				});
			}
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
			$('#accountNo, #searchAccountHolder, #balanceDebit, #unclearBalance, #transAmount, #toAccountNo, #remarks').val('');
			$('#selectAccountHolder').val('');
		});

		$('#transferTableBody').on('click', '.btn-delete-transfer', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Reverse and delete this transfer entry?')) return;
			AccountsUI.postAction('/api/accounts/transfers/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Transfer reversed.', false);
				loadTransfersTable();
			});
		});
	});
})(window, jQuery);
