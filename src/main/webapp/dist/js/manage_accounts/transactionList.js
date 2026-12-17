(function (window, $) {
	'use strict';

	var lastLoadedRows = [];

	function loadTransactions() {
		var mode = $('input[name="transaction"]:checked').val() || 'all';
		var voucherNo = mode === 'voucher' ? $.trim($('#voucherNo').val() || '') : '';
		var params = {};
		if (voucherNo) params.voucherNo = voucherNo;

		$.get('/api/accounts/transactions', params, function (res) {
			var list = (res && res.data) ? res.data : [];
			lastLoadedRows = list;
			var $tbody = $('#dataTable tbody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="12" class="text-center text-muted">No matching transactions found.</td></tr>');
				return;
			}
			$.each(list, function (idx, r) {
				var dr = r.drCr === 'DEBIT' || r.drCr === 'JOURNAL' || r.drCr === 'CONTRA' ? AccountsUI.formatAmount(r.amount) : '0.00';
				var cr = r.drCr === 'CREDIT' || r.drCr === 'JOURNAL' || r.drCr === 'CONTRA' ? AccountsUI.formatAmount(r.amount) : '0.00';
				var tr = '<tr>' +
					'<td><input type="checkbox" class="txn-select-chk" data-module="' + AccountsUI.escapeHtml(r.sourceModule) + '" data-id="' + AccountsUI.escapeHtml(r.sourceId) + '"> ' + (idx + 1) + '</td>' +
					'<td><strong>' + AccountsUI.escapeHtml(r.voucherNo) + '</strong></td>' +
					'<td>' + AccountsUI.escapeHtml(r.type) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.entryDate) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.glHead) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.accountNo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.accountHolder) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.narration || '-') + '</td>' +
					'<td class="text-danger">' + dr + '</td>' +
					'<td class="text-success">' + cr + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.mode) + ' <span class="label label-info">' + AccountsUI.escapeHtml(r.status) + '</span></td>' +
					'<td>' + AccountsUI.escapeHtml(r.branchName) + '</td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});
	}

	window.exportThePdf = function () {
		if (!lastLoadedRows.length) {
			AccountsUI.notify('No transactions to export.', true);
			return;
		}
		var headers = ['Sr No', 'Voucher No', 'Type', 'Date', 'GL Head', 'Account No', 'Account Holder', 'Details', 'Dr/Cr', 'Amount', 'Mode', 'Status', 'Branch'];
		var csvLines = [headers.join(',')];
		$.each(lastLoadedRows, function (idx, r) {
			var vals = [
				idx + 1,
				r.voucherNo || '',
				r.type || '',
				r.entryDate || '',
				r.glHead || '',
				r.accountNo || '',
				r.accountHolder || '',
				r.narration || '',
				r.drCr || '',
				r.amount || 0,
				r.mode || '',
				r.status || '',
				r.branchName || ''
			].map(function (v) {
				return '"' + String(v).replace(/"/g, '""') + '"';
			});
			csvLines.push(vals.join(','));
		});
		var blob = new Blob([csvLines.join('\n')], { type: 'text/csv;charset=utf-8;' });
		var link = document.createElement('a');
		link.href = URL.createObjectURL(blob);
		link.download = 'TransactionRegister_' + new Date().toISOString().slice(0, 10) + '.csv';
		document.body.appendChild(link);
		link.click();
		document.body.removeChild(link);
		AccountsUI.notify('Transaction register exported to CSV.', false);
	};

	$(document).ready(function () {
		loadTransactions();

		$('input[name="transaction"]').on('change', function () {
			var isVoucher = $('#voucherTransaction').is(':checked');
			$('#voucherNo').prop('disabled', !isVoucher);
			if (!isVoucher) $('#voucherNo').val('');
		});

		$('#btnShow').on('click', function (e) {
			e.preventDefault();
			loadTransactions();
		});

		$('#btnDelete').on('click', function (e) {
			e.preventDefault();
			var $checked = $('.txn-select-chk:checked');
			if (!$checked.length) {
				AccountsUI.notify('Please select at least one transaction row checkbox to delete.', true);
				return;
			}
			if (!confirm('Delete ' + $checked.length + ' selected transaction(s)? Balances will be updated accordingly.')) {
				return;
			}
			var pending = $checked.length;
			$checked.each(function () {
				var mod = $(this).data('module');
				var id = $(this).data('id');
				AccountsUI.postAction('/api/accounts/transactions/delete?sourceModule=' + encodeURIComponent(mod) + '&sourceId=' + encodeURIComponent(id), function () {
					pending--;
					if (pending === 0) {
						AccountsUI.notify('Selected transactions deleted.', false);
						loadTransactions();
					}
				}, function (err) {
					pending--;
					AccountsUI.notify(err, true);
				});
			});
		});
	});
})(window, jQuery);
