(function (window, $) {
	'use strict';

	var editingJournalId = null;

	function resetJournalForm() {
		editingJournalId = null;
		$('#btnSaveJournal').text('Save Journal');
		$('#amount, #remarks').val('');
		$('#selectcrledger, #selectdrledger').val('');
		refreshVoucher();
	}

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
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-journal" data-id="' + j.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-delete-journal" data-id="' + j.id + '"><i class="fa fa-trash"></i> Delete</button>' +
					'</td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});
	}

	function refreshVoucher() {
		if (editingJournalId) return;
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

		var url = editingJournalId
			? '/api/accounts/journals/update/' + editingJournalId
			: '/api/accounts/journals/save';

		$('#btnSaveJournal').prop('disabled', true);
		AccountsUI.postJson(url, payload, function (res) {
			$('#btnSaveJournal').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Journal voucher posted.', false);
			resetJournalForm();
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
			resetJournalForm();
		});

		$('#journalTableBody').on('click', '.btn-edit-journal', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/journals/' + id, function (res) {
				var j = res && res.data;
				if (!j) return;
				editingJournalId = j.id;
				$('#selectbranchs').val(j.selectbranch || '');
				$('#receiptno').val(j.receiptno || '');
				$('#txndate').val(j.txndate || '');
				$('#selectcrledger').val(j.selectcrledger || '');
				$('#selectdrledger').val(j.selectdrledger || '');
				$('#amount').val(j.amount || '');
				$('#remarks').val(j.remarks || '');
				$('#btnSaveJournal').text('Update Journal');
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#journalTableBody').on('click', '.btn-delete-journal', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this manual journal voucher and its synced AccountTransaction legs?')) return;
			AccountsUI.postAction('/api/accounts/journals/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Journal entry deleted.', false);
				if (editingJournalId === id) resetJournalForm();
				loadJournalsTable(false);
			});
		});
	});
})(window, jQuery);
