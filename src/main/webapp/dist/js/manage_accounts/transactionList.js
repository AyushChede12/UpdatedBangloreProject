(function (window, $) {
	'use strict';

	var activeTableMode = 'ACCOUNT'; // 'ACCOUNT' -> AccountTransaction, 'BANK' -> BankTransaction
	var lastLoadedRows = [];
	var banksCache = [];
	var ledgersCache = [];

	function loadCrudDatalists() {
		$.get('/api/accounts/ledgers', function (res) {
			ledgersCache = (res && res.data) ? res.data : [];
			var $dl = $('#crudGlDatalist');
			if (!$dl.length) $dl = $('<datalist id="crudGlDatalist"></datalist>').appendTo('body');
			$dl.empty();
			$.each(ledgersCache, function (_, l) {
				$dl.append('<option value="' + AccountsUI.escapeHtml(l.ledgername) + '">GL: ' + AccountsUI.escapeHtml(l.glHeadNo) + ' (' + AccountsUI.escapeHtml(l.selectgroup) + ')</option>');
			});
		});
		$.get('/api/accounts/banks', function (res) {
			banksCache = (res && res.data) ? res.data : [];
			var $dl = $('#crudBankDatalist');
			if (!$dl.length) $dl = $('<datalist id="crudBankDatalist"></datalist>').appendTo('body');
			$dl.empty();
			$dl.append('<option value="Cash">Cash Counter</option>');
			$.each(banksCache, function (_, b) {
				$dl.append('<option value="' + AccountsUI.escapeHtml(b.bankName) + '">A/C: ' + AccountsUI.escapeHtml(b.accountNo || '-') + '</option>');
			});
		});
	}

	function updateSummaryTotals(rows) {
		var totalCr = 0;
		var totalDr = 0;
		var totalUnclear = 0;
		$.each(rows, function (_, r) {
			var cr = parseFloat(r.creditAmount || 0);
			var dr = parseFloat(r.debitAmount || 0);
			var uc = parseFloat(r.unclearedAmount || 0);
			if (r.status === 'PENDING' && activeTableMode === 'BANK') {
				totalUnclear += uc;
			} else if (r.status !== 'BOUNCED' && r.status !== 'PENDING') {
				totalCr += cr;
				totalDr += dr;
			} else if (activeTableMode === 'ACCOUNT') {
				totalCr += cr;
				totalDr += dr;
			}
		});
		$('#sumCredit').text(AccountsUI.formatAmount(totalCr));
		$('#sumDebit').text(AccountsUI.formatAmount(totalDr));
		$('#sumNet').text(AccountsUI.formatAmount(totalCr - totalDr));
		$('#sumUnclear').text(AccountsUI.formatAmount(totalUnclear));
	}

	function loadCommonTable() {
		var voucherNo = $.trim($('#voucherNo').val() || '');
		var branch = $('#branchFilter').val();
		var fDt = $('#fromDateFilter').val();
		var tDt = $('#toDateFilter').val();
		var accBank = $.trim($('#accountOrBankFilter').val() || '');
		var params = {};
		if (voucherNo) params.voucherNo = voucherNo;
		if (branch && branch !== 'ALL') params.branchName = branch;
		if (fDt) params.fromDate = fDt;
		if (tDt) params.toDate = tDt;

		if (activeTableMode === 'ACCOUNT') {
			var modFilter = $('#moduleFilter').val();
			if (modFilter && modFilter !== 'ALL') params.moduleFilter = modFilter;
			if (accBank) params.ledgerName = accBank;
			$.get('/api/accounts/account-transactions', params, function (res) {
				var list = (res && res.data) ? res.data : [];
				lastLoadedRows = list;
				updateSummaryTotals(list);
				var $tbody = $('#dataTable tbody');
				$tbody.empty();
				if (!list.length) {
					$tbody.append('<tr><td colspan="12" class="text-center text-muted">No AccountTransaction records found.</td></tr>');
					return;
				}
				$.each(list, function (idx, r) {
					var tr = '<tr>' +
						'<td><input type="checkbox" class="txn-select-chk" data-id="' + r.id + '"> ' + (idx + 1) + '</td>' +
						'<td><strong>' + AccountsUI.escapeHtml(r.voucherNo) + '</strong></td>' +
						'<td><span class="label label-default">' + AccountsUI.escapeHtml(r.sourceModule) + '</span></td>' +
						'<td>' + AccountsUI.escapeHtml(r.txnDate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.glHeadName || '-') + (r.contraGlHeadName ? '<br><small class="text-muted">vs ' + AccountsUI.escapeHtml(r.contraGlHeadName) + '</small>' : '') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.accountNo || '-') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.accountHolder || '-') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.narration || '-') + '</td>' +
						'<td class="text-danger"><strong>' + AccountsUI.formatAmount(r.debitAmount) + '</strong></td>' +
						'<td class="text-success"><strong>' + AccountsUI.formatAmount(r.creditAmount) + '</strong></td>' +
						'<td>' + AccountsUI.escapeHtml(r.paymentMode || '-') + ' <span class="label label-info">' + AccountsUI.escapeHtml(r.status) + '</span>' +
						'<br><small>Bal: ' + AccountsUI.formatAmount(r.openingBalance) + ' &rarr; ' + AccountsUI.formatAmount(r.closingBalance) + '</small></td>' +
						'<td>' +
						'<button type="button" class="btn btn-xs btn-primary btn-edit-common" data-id="' + r.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
						'<button type="button" class="btn btn-xs btn-danger btn-del-common" data-id="' + r.id + '"><i class="fa fa-trash"></i></button>' +
						'</td>' +
						'</tr>';
					$tbody.append(tr);
				});
			});
		} else {
			if (accBank) params.accountOrBank = accBank;
			$.get('/api/accounts/bank-transactions', params, function (res) {
				var list = (res && res.data) ? res.data : [];
				lastLoadedRows = list;
				updateSummaryTotals(list);
				var $tbody = $('#dataTable tbody');
				$tbody.empty();
				if (!list.length) {
					$tbody.append('<tr><td colspan="12" class="text-center text-muted">No BankTransaction records found.</td></tr>');
					return;
				}
				$.each(list, function (idx, r) {
					var stBadge = r.status === 'CLEARED' || r.status === 'COMPLETED' || r.status === 'PAID' ? 'label-success' : (r.status === 'BOUNCED' ? 'label-danger' : 'label-warning');
					var tr = '<tr>' +
						'<td><input type="checkbox" class="txn-select-chk" data-id="' + r.id + '"> ' + (idx + 1) + '</td>' +
						'<td><strong>' + AccountsUI.escapeHtml(r.voucherNo) + '</strong></td>' +
						'<td><span class="label label-primary">' + AccountsUI.escapeHtml(r.sourceModule) + '</span></td>' +
						'<td>' + AccountsUI.escapeHtml(r.txnDate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.bankName || '-') + (r.bankAccountNo ? '<br><small>' + AccountsUI.escapeHtml(r.bankAccountNo) + '</small>' : '') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.customerAccountNo || '-') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.customerName || '-') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.remarks || '-') + '</td>' +
						'<td class="text-danger"><strong>' + AccountsUI.formatAmount(r.debitAmount) + '</strong></td>' +
						'<td class="text-success"><strong>' + AccountsUI.formatAmount(r.creditAmount) + '</strong></td>' +
						'<td>' + AccountsUI.escapeHtml(r.instrumentType || '-') + ' <span class="label ' + stBadge + '">' + AccountsUI.escapeHtml(r.status) + '</span>' +
						'<br><small>Bal: ' + AccountsUI.formatAmount(r.openingBalance) + ' &rarr; ' + AccountsUI.formatAmount(r.closingBalance) + '</small>' +
						(r.unclearedAmount > 0 ? '<br><small class="text-warning">Unclear: ' + AccountsUI.formatAmount(r.unclearedAmount) + '</small>' : '') +
						'</td>' +
						'<td>' +
						'<button type="button" class="btn btn-xs btn-primary btn-edit-common" data-id="' + r.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
						'<button type="button" class="btn btn-xs btn-danger btn-del-common" data-id="' + r.id + '"><i class="fa fa-trash"></i></button>' +
						'</td>' +
						'</tr>';
					$tbody.append(tr);
				});
			});
		}
	}

	function openCrudModal(editData) {
		var isEdit = !!(editData && editData.id);
		var isAcc = activeTableMode === 'ACCOUNT';
		$('#crudTxnId').val(isEdit ? editData.id : '');
		$('#crudModeTarget').val(activeTableMode);
		$('#crudModalTitle').text(
			(isEdit ? 'Edit ' : 'Add New ') +
			(isAcc ? 'AccountTransaction Record' : 'BankTransaction Record')
		);
		$('#lblCrudGlOrBank').text(isAcc ? 'G.L. Head Name *' : 'Bank Name *');
		$('#lblCrudContraOrBankAcc').text(isAcc ? 'Contra G.L. Head' : 'Bank Account No.');
		$('#crudGlOrBank').attr('list', isAcc ? 'crudGlDatalist' : 'crudBankDatalist');
		$('#crudVoucherNo').val(isEdit ? (editData.voucherNo || '') : '');
		$('#crudTxnDate').val(isEdit ? (editData.txnDate || '') : new Date().toISOString().slice(0, 10));
		$('#crudBranchName').val(isEdit ? (editData.branchName || '') : '');
		$('#crudGlOrBank').val(isEdit ? (isAcc ? (editData.glHeadName || '') : (editData.bankName || '')) : '');
		$('#crudContraOrBankAcc').val(isEdit ? (isAcc ? (editData.contraGlHeadName || '') : (editData.bankAccountNo || '')) : '');
		$('#crudAccountNo').val(isEdit ? (isAcc ? (editData.accountNo || '') : (editData.customerAccountNo || '')) : '');
		$('#crudHolderName').val(isEdit ? (isAcc ? (editData.accountHolder || '') : (editData.customerName || '')) : '');
		$('#crudTxnType').val(isEdit ? (editData.transactionType || 'CREDIT') : 'CREDIT');
		var amt = isEdit ? Math.max(editData.creditAmount || 0, editData.debitAmount || 0) : '';
		$('#crudAmount').val(amt);
		$('#crudInstMode').val(isEdit ? (isAcc ? (editData.paymentMode || 'CASH') : (editData.instrumentType || 'NEFT')) : (isAcc ? 'CASH' : 'NEFT'));
		$('#crudInstrumentNo').val(isEdit ? (editData.instrumentNo || '') : '');
		$('#crudInstrumentDate').val(isEdit ? (editData.instrumentDate || '') : '');
		$('#crudStatus').val(isEdit ? (editData.status || 'CLEARED') : (isAcc ? 'POSTED' : 'CLEARED'));
		$('#crudNarration').val(isEdit ? (isAcc ? (editData.narration || '') : (editData.remarks || '')) : '');
		$('#txnCrudModal').modal('show');
	}

	function submitCrudModal() {
		var id = $('#crudTxnId').val();
		var target = $('#crudModeTarget').val() || activeTableMode;
		var amt = parseFloat($('#crudAmount').val());
		if (isNaN(amt) || amt <= 0) {
			AccountsUI.notify('Please enter a valid Amount greater than 0.', true);
			return;
		}
		var txType = $('#crudTxnType').val() || 'CREDIT';
		if (target === 'ACCOUNT') {
			var payload = {
				voucherNo: $.trim($('#crudVoucherNo').val() || ''),
				txnDate: $('#crudTxnDate').val(),
				branchName: $('#crudBranchName').val(),
				glHeadName: $('#crudGlOrBank').val(),
				contraGlHeadName: $('#crudContraOrBankAcc').val(),
				accountNo: $('#crudAccountNo').val(),
				accountHolder: $('#crudHolderName').val(),
				transactionType: txType,
				debitAmount: txType === 'DEBIT' ? amt : 0,
				creditAmount: txType === 'CREDIT' ? amt : 0,
				netAmount: amt,
				paymentMode: $('#crudInstMode').val(),
				status: $('#crudStatus').val(),
				narration: $('#crudNarration').val()
			};
			var url = id ? '/api/accounts/account-transactions/update/' + id : '/api/accounts/account-transactions/save';
			AccountsUI.postJson(url, payload, function (res) {
				$('#txnCrudModal').modal('hide');
				AccountsUI.notify((res && res.message) || 'Saved AccountTransaction.', false);
				loadCommonTable();
			});
		} else {
			var bPayload = {
				voucherNo: $.trim($('#crudVoucherNo').val() || ''),
				txnDate: $('#crudTxnDate').val(),
				branchName: $('#crudBranchName').val(),
				bankName: $('#crudGlOrBank').val(),
				bankAccountNo: $('#crudContraOrBankAcc').val(),
				customerAccountNo: $('#crudAccountNo').val(),
				customerName: $('#crudHolderName').val(),
				transactionType: txType,
				debitAmount: txType === 'DEBIT' ? amt : 0,
				creditAmount: txType === 'CREDIT' ? amt : 0,
				instrumentType: $('#crudInstMode').val(),
				instrumentNo: $.trim($('#crudInstrumentNo').val() || ''),
				instrumentDate: $('#crudInstrumentDate').val() || '',
				status: $('#crudStatus').val(),
				remarks: $('#crudNarration').val()
			};
			var bUrl = id ? '/api/accounts/bank-transactions/update/' + id : '/api/accounts/bank-transactions/save';
			AccountsUI.postJson(bUrl, bPayload, function (res) {
				$('#txnCrudModal').modal('hide');
				AccountsUI.notify((res && res.message) || 'Saved BankTransaction.', false);
				loadCommonTable();
			});
		}
	}

	window.exportThePdf = function () {
		if (!lastLoadedRows.length) {
			AccountsUI.notify('No transactions to export.', true);
			return;
		}
		var isAcc = activeTableMode === 'ACCOUNT';
		var headers = isAcc
			? ['Sr No', 'Voucher No', 'Module', 'Date', 'GL Head', 'Account No', 'Account Holder', 'Debit', 'Credit', 'Opening Bal', 'Closing Bal', 'Mode', 'Status', 'Narration']
			: ['Sr No', 'Voucher No', 'Module', 'Date', 'Bank Name', 'Customer A/C', 'Customer Name', 'Debit', 'Credit', 'Unclear', 'Opening Bal', 'Closing Bal', 'Instrument', 'Status', 'Remarks'];
		var csvLines = [headers.join(',')];
		$.each(lastLoadedRows, function (idx, r) {
			var vals = isAcc
				? [idx + 1, r.voucherNo, r.sourceModule, r.txnDate, r.glHeadName, r.accountNo, r.accountHolder, r.debitAmount, r.creditAmount, r.openingBalance, r.closingBalance, r.paymentMode, r.status, r.narration]
				: [idx + 1, r.voucherNo, r.sourceModule, r.txnDate, r.bankName, r.customerAccountNo, r.customerName, r.debitAmount, r.creditAmount, r.unclearedAmount, r.openingBalance, r.closingBalance, r.instrumentType, r.status, r.remarks];
			csvLines.push(vals.map(function (v) {
				return '"' + String(v === null || v === undefined ? '' : v).replace(/"/g, '""') + '"';
			}).join(','));
		});
		var blob = new Blob([csvLines.join('\n')], { type: 'text/csv;charset=utf-8;' });
		var link = document.createElement('a');
		link.href = URL.createObjectURL(blob);
		link.download = (isAcc ? 'AccountTransactions_' : 'BankTransactions_') + new Date().toISOString().slice(0, 10) + '.csv';
		document.body.appendChild(link);
		link.click();
		document.body.removeChild(link);
		AccountsUI.notify('Exported to CSV.', false);
	};

	$(document).ready(function () {
		AccountsUI.loadBranches($('#branchFilter'), null, true);
		AccountsUI.loadBranches($('#crudBranchName'), null, false);
		loadCrudDatalists();
		AccountsUI.populateSavingsHolders(null, $('#crudAccountNo'), function (acc) {
			$('#crudHolderName').val(acc.customerName || '');
			if (acc.branchName) $('#crudBranchName').val(acc.branchName);
		});
		$('#voucherNo').prop('disabled', false);
		loadCommonTable();

		$('#crudGlOrBank').on('change blur', function () {
			if (activeTableMode !== 'BANK') return;
			var val = $.trim($(this).val() || '').toLowerCase();
			var match = banksCache.find(function (b) { return (b.bankName || '').toLowerCase() === val; });
			if (match && match.accountNo && !$('#crudContraOrBankAcc').val()) {
				$('#crudContraOrBankAcc').val(match.accountNo);
			}
		});

		$('#tabAccountTxn').on('click', function () {
			activeTableMode = 'ACCOUNT';
			$('#tabAccountTxn').addClass('btn-primary').removeClass('btn-default');
			$('#tabBankTxn').addClass('btn-default').removeClass('btn-primary');
			loadCommonTable();
		});

		$('#tabBankTxn').on('click', function () {
			activeTableMode = 'BANK';
			$('#tabBankTxn').addClass('btn-primary').removeClass('btn-default');
			$('#tabAccountTxn').addClass('btn-default').removeClass('btn-primary');
			loadCommonTable();
		});

		$('input[name="transaction"]').on('change', function () {
			if ($('#allTransaction').is(':checked')) {
				$('#voucherNo').val('');
				loadCommonTable();
			} else {
				$('#voucherNo').focus();
			}
		});

		$('#voucherNo').on('input', function () {
			if ($.trim($(this).val())) {
				$('#voucherTransaction').prop('checked', true);
			}
		});

		$('#btnShow, #moduleFilter, #branchFilter').on('click change', function (e) {
			if ($(this).is('#btnShow')) e.preventDefault();
			loadCommonTable();
		});

		$('#btnAddNewTxn').on('click', function (e) {
			e.preventDefault();
			openCrudModal(null);
		});

		$('#btnSaveCrudModal').on('click', function (e) {
			e.preventDefault();
			submitCrudModal();
		});

		$('#dataTable tbody').on('click', '.btn-edit-common', function () {
			var id = $(this).data('id');
			var url = activeTableMode === 'ACCOUNT'
				? '/api/accounts/account-transactions/' + id
				: '/api/accounts/bank-transactions/' + id;
			$.get(url, function (res) {
				if (res && res.data) openCrudModal(res.data);
			});
		});

		$('#dataTable tbody').on('click', '.btn-del-common', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this transaction? Customer/Bank balance will be reversed.')) return;
			var url = activeTableMode === 'ACCOUNT'
				? '/api/accounts/account-transactions/delete/' + id
				: '/api/accounts/bank-transactions/delete/' + id;
			AccountsUI.postAction(url, function (res) {
				AccountsUI.notify((res && res.message) || 'Deleted.', false);
				loadCommonTable();
			});
		});

		$('#btnDelete').on('click', function (e) {
			e.preventDefault();
			var $checked = $('.txn-select-chk:checked');
			if (!$checked.length) {
				AccountsUI.notify('Please select at least one row checkbox to delete.', true);
				return;
			}
			if (!confirm('Delete ' + $checked.length + ' selected record(s)? Balances will be reversed cleanly.')) {
				return;
			}
			var pending = $checked.length;
			$checked.each(function () {
				var id = $(this).data('id');
				var url = activeTableMode === 'ACCOUNT'
					? '/api/accounts/account-transactions/delete/' + id
					: '/api/accounts/bank-transactions/delete/' + id;
				AccountsUI.postAction(url, function () {
					pending--;
					if (pending === 0) {
						AccountsUI.notify('Selected transactions deleted.', false);
						loadCommonTable();
					}
				}, function (err) {
					pending--;
					AccountsUI.notify(err, true);
				});
			});
		});
	});
})(window, jQuery);
