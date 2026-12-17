(function (window, $) {
	'use strict';

	var editingId = null;

	function recalculateTotals() {
		var totDep = (parseFloat($('#fddeposit').val()) || 0)
			+ (parseFloat($('#misdeposit').val()) || 0)
			+ (parseFloat($('#rddeposit').val()) || 0)
			+ (parseFloat($('#savingsdeposit').val()) || 0)
			+ (parseFloat($('#flexideposit').val()) || 0);
		var totWd = (parseFloat($('#savingswithdrawal').val()) || 0)
			+ (parseFloat($('#flexiwithdrawal').val()) || 0)
			+ (parseFloat($('#maturityprincipal').val()) || 0);
		var bal = totDep - totWd;
		$('#totaldeposit').val(totDep.toFixed(2));
		$('#totalwithdrawal').val(totWd.toFixed(2));
		$('#totalbalance').val(bal.toFixed(2));
	}

	function resetForm() {
		editingId = null;
		$('#btnSaveMandate').text('Save Mandate Deposit');
		$('#fddeposit, #misdeposit, #rddeposit, #savingsdeposit, #flexideposit, #savingswithdrawal, #flexiwithdrawal, #maturityprincipal, #previousfddeposited, #unencumberedamount').val('0');
		$('#bankaddress, #fdno, #fdamt, #maturityamt, #remarks').val('');
		recalculateTotals();
	}

	function loadTable() {
		$.get('/api/accounts/mandates', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#mandateTableBody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="9" class="text-center text-muted">No mandate deposits recorded yet.</td></tr>');
				return;
			}
			$.each(list, function (idx, r) {
				$tbody.append(
					'<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td><strong>' + AccountsUI.escapeHtml(r.bankname) + '</strong><br><small>' + AccountsUI.escapeHtml(r.bankaddress || '') + '</small></td>' +
					'<td>' + AccountsUI.escapeHtml(r.fdno || '-') + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.fddate || '-') + ' &rarr; ' + AccountsUI.escapeHtml(r.maturitydate || '-') + '</td>' +
					'<td>Dep: ' + AccountsUI.formatAmount(r.totaldeposit) + '<br>Wd: ' + AccountsUI.formatAmount(r.totalwithdrawal) + '</td>' +
					'<td><strong>' + AccountsUI.formatAmount(r.totalbalance) + '</strong></td>' +
					'<td class="text-success"><strong>' + AccountsUI.formatAmount(r.fdamt) + '</strong></td>' +
					'<td>' + AccountsUI.formatAmount(r.maturityamt) + '</td>' +
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-mnd" data-id="' + r.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-del-mnd" data-id="' + r.id + '"><i class="fa fa-trash"></i> Delete</button>' +
					'</td>' +
					'</tr>'
				);
			});
		});
	}

	$(document).ready(function () {
		AccountsUI.loadBanks($('#bankname'), false);
		var today = new Date().toISOString().slice(0, 10);
		$('#fromdate, #todate, #fddate').val(today);
		loadTable();

		$('.mnd-calc').on('input change', recalculateTotals);
		$('#btnResetMandate').on('click', resetForm);

		$('#btnSaveMandate').on('click', function () {
			recalculateTotals();
			var bank = $('#bankname').val();
			var fdamt = parseFloat($('#fdamt').val()) || 0;
			if (!bank) { AccountsUI.notify('Please select Bank Name.', true); return; }
			if (fdamt <= 0) { AccountsUI.notify('FD Amount must be greater than 0.', true); return; }

			var payload = {
				fromdate: $('#fromdate').val() || '',
				todate: $('#todate').val() || '',
				fddeposit: $('#fddeposit').val() || '0',
				misdeposit: $('#misdeposit').val() || '0',
				rddeposit: $('#rddeposit').val() || '0',
				savingsdeposit: $('#savingsdeposit').val() || '0',
				flexideposit: $('#flexideposit').val() || '0',
				totaldeposit: $('#totaldeposit').val() || '0',
				savingswithdrawal: $('#savingswithdrawal').val() || '0',
				flexiwithdrawal: $('#flexiwithdrawal').val() || '0',
				maturityprincipal: $('#maturityprincipal').val() || '0',
				totalwithdrawal: $('#totalwithdrawal').val() || '0',
				totalbalance: $('#totalbalance').val() || '0',
				previousfddeposited: $('#previousfddeposited').val() || '0',
				unencumbered: $('#unencumbered').val() || '10%',
				unencumberedamount: $('#unencumberedamount').val() || '0',
				bankname: bank,
				bankaddress: $.trim($('#bankaddress').val() || ''),
				fdno: $.trim($('#fdno').val() || ''),
				fdamt: String(fdamt.toFixed(2)),
				maturityamt: $('#maturityamt').val() || '0',
				fddate: $('#fddate').val() || today,
				maturitydate: $('#maturitydate').val() || '',
				paymentby: $('#paymentby').val() || 'NEFT',
				remarks: $.trim($('#remarks').val() || '')
			};

			var url = editingId ? '/api/accounts/mandates/update/' + editingId : '/api/accounts/mandates/save';
			AccountsUI.postJson(url, payload, function (res) {
				AccountsUI.notify((res && res.message) || 'Mandate deposit saved.', false);
				resetForm();
				loadTable();
			});
		});

		$('#mandateTableBody').on('click', '.btn-edit-mnd', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/mandates/' + id, function (res) {
				var r = res && res.data;
				if (!r) return;
				editingId = r.id;
				$('#fromdate').val(r.fromdate || '');
				$('#todate').val(r.todate || '');
				$('#fddeposit').val(r.fddeposit || 0);
				$('#misdeposit').val(r.misdeposit || 0);
				$('#rddeposit').val(r.rddeposit || 0);
				$('#savingsdeposit').val(r.savingsdeposit || 0);
				$('#flexideposit').val(r.flexideposit || 0);
				$('#totaldeposit').val(r.totaldeposit || 0);
				$('#savingswithdrawal').val(r.savingswithdrawal || 0);
				$('#flexiwithdrawal').val(r.flexiwithdrawal || 0);
				$('#maturityprincipal').val(r.maturityprincipal || 0);
				$('#totalwithdrawal').val(r.totalwithdrawal || 0);
				$('#totalbalance').val(r.totalbalance || 0);
				$('#previousfddeposited').val(r.previousfddeposited || 0);
				$('#unencumbered').val(r.unencumbered || '');
				$('#unencumberedamount').val(r.unencumberedamount || 0);
				$('#bankname').val(r.bankname || '');
				$('#bankaddress').val(r.bankaddress || '');
				$('#fdno').val(r.fdno || '');
				$('#fdamt').val(r.fdamt || '');
				$('#maturityamt').val(r.maturityamt || '');
				$('#fddate').val(r.fddate || '');
				$('#maturitydate').val(r.maturitydate || '');
				$('#paymentby').val(r.paymentby || 'NEFT');
				$('#remarks').val(r.remarks || '');
				$('#btnSaveMandate').text('Update Mandate Deposit');
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#mandateTableBody').on('click', '.btn-del-mnd', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this mandate deposit? Bank balance and synced transactions will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/mandates/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Deleted.', false);
				if (editingId === id) resetForm();
				loadTable();
			});
		});
	});
})(window, jQuery);
