(function (window, $) {
	'use strict';

	// 1. AccountLegMaster.jsp
	function initLedgerMasterPage() {
		if (!$('#ContentPlaceHolder1_gvLedgers').length) return;
		var editingLedgerId = null;

		function resetLedgerMasterForm() {
			editingLedgerId = null;
			$('#ledgername').val('');
			$('#savebtn').text('Save');
		}

		function renderLedgers() {
			$.get('/api/accounts/ledgers', function (res) {
				var list = (res && res.data) ? res.data : [];
				var $tbl = $('#ContentPlaceHolder1_gvLedgers');
				$tbl.find('tr:gt(0)').remove();
				if (!list.length) {
					$tbl.append('<tr><td colspan="3" class="text-center text-muted">No ledgers found.</td></tr>');
					return;
				}
				$.each(list, function (_, l) {
					$tbl.append(
						'<tr>' +
						'<td>' + AccountsUI.escapeHtml(l.glHeadNo) + ' - ' + AccountsUI.escapeHtml(l.ledgername) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(l.selectgroup) + '</td>' +
						'<td>' +
						'<button type="button" class="btn btn-xs btn-primary btn-edit-master-ledger" data-id="' + l.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
						'<button type="button" class="btn btn-xs btn-danger btn-del-master-ledger" data-id="' + l.id + '"><i class="fa fa-trash"></i> Delete</button>' +
						'</td>' +
						'</tr>'
					);
				});
			});
		}

		renderLedgers();

		window.validateFormFields = function () {
			var name = $.trim($('#ledgername').val() || '');
			var grp = $('#selectgroup').val() || '';
			if (!name) {
				$('#ledgerNameMsg').show();
				AccountsUI.notify('Please enter Ledger Name.', true);
				return false;
			}
			$('#ledgerNameMsg').hide();
			var url = editingLedgerId ? '/api/accounts/ledgers/update/' + editingLedgerId : '/api/accounts/ledgers/save';
			AccountsUI.postJson(url, {
				ledgername: name,
				selectgroup: grp === '509' ? 'Bank A/C' : grp
			}, function (res) {
				AccountsUI.notify((res && res.message) || 'Ledger saved.', false);
				resetLedgerMasterForm();
				renderLedgers();
			});
			return false;
		};

		$('#savebtn').off('click').on('click', function (e) {
			e.preventDefault();
			window.validateFormFields();
		});

		$('#clearbtn').off('click').on('click', function () {
			resetLedgerMasterForm();
		});

		$('#ContentPlaceHolder1_gvLedgers').on('click', '.btn-edit-master-ledger', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/ledgers/' + id, function (res) {
				var l = res && res.data;
				if (!l) return;
				editingLedgerId = l.id;
				$('#ledgername').val(l.ledgername || '');
				$('#selectgroup').val(l.selectgroup || '');
				$('#savebtn').text('Update');
			});
		});

		$('#ContentPlaceHolder1_gvLedgers').on('click', '.btn-del-master-ledger', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this ledger master record?')) return;
			AccountsUI.postAction('/api/accounts/ledgers/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Ledger deleted.', false);
				if (editingLedgerId === id) resetLedgerMasterForm();
				renderLedgers();
			});
		});
	}

	// 2. BankStatement.jsp (Reads from BankTransaction common table)
	function initBankStatementPage() {
		if (!$('#accountno').length) return;

		function populateAccounts() {
			var $sel = $('#accountno');
			$sel.empty().append('<option value="">-- All Bank & Customer Accounts --</option>');
			$.get('/api/accounts/banks', function (res) {
				var banks = (res && res.data) ? res.data : [];
				$.each(banks, function (_, b) {
					if (b.accountNo) {
						$sel.append('<option value="' + AccountsUI.escapeHtml(b.accountNo) + '">' + AccountsUI.escapeHtml(b.bankName + ' - ' + b.accountNo) + '</option>');
					}
				});
			});
			$.get('/api/accounts/savings-accounts', function (res) {
				var savings = (res && res.data) ? res.data : [];
				$.each(savings, function (_, s) {
					if (s.accountNo) {
						$sel.append('<option value="' + AccountsUI.escapeHtml(s.accountNo) + '">' + AccountsUI.escapeHtml(s.customerName + ' - ' + s.accountNo) + '</option>');
					}
				});
			});
		}

		window.BankStatementAjax = function () {
			var params = {
				accountNo: $('#accountno').val() || '',
				fromDate: $('#fromdate').val() || '',
				toDate: $('#todate').val() || ''
			};
			$.get('/api/accounts/bank-statement', params, function (res) {
				var data = (res && res.data) ? res.data : {};
				var rows = data.rows || [];
				var $tbody = $('#tableBody');
				$tbody.empty();
				if (params.accountNo) {
					$tbody.append(
						'<tr style="background:#eef8f8;font-weight:bold;">' +
						'<td colspan="4" class="text-right">Opening Balance (' + AccountsUI.escapeHtml(data.accountName || params.accountNo) + ')</td>' +
						'<td>-</td><td>-</td>' +
						'<td>' + AccountsUI.formatAmount(data.openingBalance) + '</td>' +
						'</tr>'
					);
				}
				if (!rows.length) {
					$tbody.append('<tr><td colspan="7" class="text-center text-muted">No BankTransaction entries found for the selected criteria.</td></tr>');
					return;
				}
				$.each(rows, function (_, r) {
					var badge = r.status === 'PENDING' ? ' <span class="label label-warning">PENDING</span>'
						: (r.status === 'BOUNCED' ? ' <span class="label label-danger">BOUNCED</span>' : '');
					$tbody.append(
						'<tr>' +
						'<td>' + AccountsUI.escapeHtml(r.branchName || '-') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.accountNo || params.accountNo || '-') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.entryDate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml((r.voucherNo || '') + ' [' + (r.instrumentType || '') + '] ' + (r.narration || r.glHead || '')) + badge + '</td>' +
						'<td class="text-success">' + AccountsUI.formatAmount(r.credit) + '</td>' +
						'<td class="text-danger">' + AccountsUI.formatAmount(r.debit) + '</td>' +
						'<td><strong>' + AccountsUI.formatAmount(r.runningBalance) + '</strong></td>' +
						'</tr>'
					);
				});
				$tbody.append(
					'<tr style="background:#f4f9f9;font-weight:bold;">' +
					'<td colspan="4" class="text-right">Period Totals (Uncleared: ' + AccountsUI.formatAmount(data.totalUncleared) + ')</td>' +
					'<td class="text-success">' + AccountsUI.formatAmount(data.totalCredit) + '</td>' +
					'<td class="text-danger">' + AccountsUI.formatAmount(data.totalDebit) + '</td>' +
					'<td>Closing: ' + AccountsUI.formatAmount(data.closingBalance) + '</td>' +
					'</tr>'
				);
			});
			return false;
		};

		populateAccounts();
		window.BankStatementAjax();
	}

	// 3. ContraEntry.jsp
	function initContraEntryPage() {
		if (!$('#selectcrledger').length || !$('#selectdrledger').length) return;
		var editingContraId = null;

		function resetContraForm() {
			editingContraId = null;
			$('#save').val('Save');
			$('#amount, #remarks').val('');
			$('#selectcrledger, #selectdrledger').val('');
			AccountsUI.fetchNextNumbers(function (nums) {
				$('#receiptno').val(nums.contraVoucherNo || '');
			});
		}

		AccountsUI.loadBranches($('#selectbranch'), null, true);
		AccountsUI.loadBranches($('#selectbranchs'), null, false);
		AccountsUI.loadLedgers($('#selectcrledger'), null, false);
		AccountsUI.loadLedgers($('#selectdrledger'), null, false);
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#receiptno').val(nums.contraVoucherNo || '');
			if (!$('#txndate').val()) $('#txndate').val(nums.today || '');
		});

		function loadContras(useFilter) {
			var params = {};
			if (useFilter) {
				if ($('#selectbranch').val() && $('#selectbranch').val() !== 'ALL') params.branchName = $('#selectbranch').val();
				if ($('#fromdate').val()) params.fromDate = $('#fromdate').val();
				if ($('#todate').val()) params.toDate = $('#todate').val();
			}
			$.get('/api/accounts/contras', params, function (res) {
				var list = (res && res.data) ? res.data : [];
				var $tbody = $('#tableBody');
				$tbody.empty();
				if (!list.length) {
					$tbody.append('<tr><td colspan="7" class="text-center text-muted">No contra entries found.</td></tr>');
					return;
				}
				$.each(list, function (_, c) {
					$tbody.append(
						'<tr>' +
						'<td>' + AccountsUI.escapeHtml(c.selectbranch) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(c.txndate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(c.selectcrledger) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(c.selectdrledger) + '</td>' +
						'<td><strong>' + AccountsUI.formatAmount(c.amount) + '</strong></td>' +
						'<td>' + AccountsUI.escapeHtml(c.remarks || '-') + '</td>' +
						'<td>' +
						'<button type="button" class="btn btn-xs btn-primary btn-edit-contra" data-id="' + c.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
						'<button type="button" class="btn btn-xs btn-danger btn-del-contra" data-id="' + c.id + '"><i class="fa fa-trash"></i> Delete</button>' +
						'</td>' +
						'</tr>'
					);
				});
			});
		}

		window.CountryEntryAjax = function () {
			loadContras(true);
			return false;
		};

		$('#form1').off('submit').on('submit', function (e) {
			e.preventDefault();
			var payload = {
				selectbranch: $('#selectbranchs').val() || '',
				receiptno: $('#receiptno').val() || '',
				txndate: $('#txndate').val() || '',
				selectcrledger: $('#selectcrledger').val() || '',
				selectdrledger: $('#selectdrledger').val() || '',
				amount: $('#amount').val() || '',
				remarks: $.trim($('#remarks').val() || '')
			};
			var url = editingContraId ? '/api/accounts/contras/update/' + editingContraId : '/api/accounts/contras/save';
			AccountsUI.postJson(url, payload, function (res) {
				AccountsUI.notify((res && res.message) || 'Contra entry saved.', false);
				resetContraForm();
				loadContras(false);
			});
		});

		$('#tableBody').on('click', '.btn-edit-contra', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/contras/' + id, function (res) {
				var c = res && res.data;
				if (!c) return;
				editingContraId = c.id;
				$('#selectbranchs').val(c.selectbranch || '');
				$('#receiptno').val(c.receiptno || '');
				$('#txndate').val(c.txndate || '');
				$('#selectcrledger').val(c.selectcrledger || '');
				$('#selectdrledger').val(c.selectdrledger || '');
				$('#amount').val(c.amount || '');
				$('#remarks').val(c.remarks || '');
				$('#save').val('Update Contra');
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#tableBody').on('click', '.btn-del-contra', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this contra entry? Synced bank balances and ledger rows will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/contras/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Contra deleted.', false);
				if (editingContraId === id) resetContraForm();
				loadContras(false);
			});
		});

		loadContras(false);
	}

	// 4. LedgerReport.jsp (Reads from AccountTransaction common table)
	function initLedgerReportPage() {
		if (!$('#selectledger').length || !$('#tableBody1').length) return;

		AccountsUI.loadLedgers($('#selectledger'), null, true);

		window.getLedgerReport = function () {
			var params = {
				ledgerName: $('#selectledger').val() || 'ALL',
				fromDate: $('#fromdate').val() || '',
				toDate: $('#todate').val() || ''
			};
			$.get('/api/accounts/ledger-report', params, function (res) {
				var data = (res && res.data) ? res.data : {};
				var rows = data.rows || [];
				var $tbody = $('#tableBody1');
				$tbody.empty();
				if (!rows.length) {
					$tbody.append('<tr><td colspan="6" class="text-center text-muted">No AccountTransaction entries found.</td></tr>');
					return;
				}
				$.each(rows, function (_, r) {
					$tbody.append(
						'<tr>' +
						'<td>' + AccountsUI.escapeHtml(r.entryDate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.voucherNo) + '</td>' +
						'<td>' + AccountsUI.escapeHtml((r.glHead || '') + (r.contraGlHead ? ' (vs ' + r.contraGlHead + ')' : '') + (r.narration ? ' - ' + r.narration : '')) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.accountNo || r.sourceModule) + '</td>' +
						'<td class="text-danger">' + AccountsUI.formatAmount(r.debit) + '</td>' +
						'<td class="text-success">' + AccountsUI.formatAmount(r.credit) + '</td>' +
						'</tr>'
					);
				});
				$tbody.append(
					'<tr style="font-weight:bold;background:#f4f9f9;">' +
					'<td colspan="4" class="text-right">Totals (Net Balance Cr - Dr: ' + AccountsUI.formatAmount(data.netBalance) + ')</td>' +
					'<td class="text-danger">' + AccountsUI.formatAmount(data.totalDebit) + '</td>' +
					'<td class="text-success">' + AccountsUI.formatAmount(data.totalCredit) + '</td>' +
					'</tr>'
				);
			});
			return false;
		};

		window.getLedgerReport();
	}

	$(document).ready(function () {
		initLedgerMasterPage();
		initBankStatementPage();
		initContraEntryPage();
		initLedgerReportPage();
		initCashBookPage();
		initTransferBookPage();
		initDayBookPage();
		initJournalReportPage();
	});

	// 5. CashBook.jsp
	function initCashBookPage() {
		if (!$('#button1').length || !$('#fromDate').length || !$('#tableBody1').length) return;
		AccountsUI.loadBranches($('#selectbranch'), null, true);

		function loadCashBook(showDetails) {
			var params = {
				branchName: $('#selectbranch').val() || 'ALL',
				fromDate: $('#fromDate').val() || '',
				toDate: $('#toDate').val() || ''
			};
			$.get('/api/accounts/cash-book', params, function (res) {
				var data = (res && res.data) ? res.data : {};
				var rows = data.rows || [];
				if (!showDetails) {
					$('#table1').show();
					$('#table2').hide();
					$('#tableBody').empty().append(
						'<tr><td class="text-success"><strong>' + AccountsUI.formatAmount(data.totalCredit) + '</strong></td>' +
						'<td class="text-danger"><strong>' + AccountsUI.formatAmount(data.totalDebit) + '</strong></td></tr>' +
						'<tr style="background:#eef8f8;font-weight:bold;"><td colspan="2">Net Cash Balance: ' + AccountsUI.formatAmount(data.netBalance) + '</td></tr>'
					);
				} else {
					$('#table2').show();
					$('#table1').hide();
					var $tbody = $('#tableBody1');
					$tbody.empty();
					if (!rows.length) {
						$tbody.append('<tr><td colspan="9" class="text-center text-muted">No Cash Book transactions found.</td></tr>');
						return;
					}
					$.each(rows, function (idx, r) {
						$tbody.append(
							'<tr>' +
							'<td>' + (idx + 1) + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.branchName || '-') + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.txnDate) + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.voucherNo + ' - ' + (r.glHeadName || '')) + '</td>' +
							'<td class="text-success">' + AccountsUI.formatAmount(r.creditAmount) + '</td>' +
							'<td class="text-danger">' + AccountsUI.formatAmount(r.debitAmount) + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.accountNo || '-') + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.accountHolder || '-') + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.sourceModule) + '</td>' +
							'</tr>'
						);
					});
				}
			});
		}

		window.getCashStatement = function () { loadCashBook(false); return false; };
		window.getCashStatement123 = function () { loadCashBook(true); return false; };
		loadCashBook(true);
	}

	// 6. TransferBookPage.jsp
	function initTransferBookPage() {
		if (!$('#button1').length || !$('#fromdate').length || !$('#tableBody1').length) return;
		AccountsUI.loadBranches($('#selectbranch'), null, true);

		function loadTransferBook(showDetails) {
			var params = {
				branchName: $('#selectbranch').val() || 'ALL',
				fromDate: $('#fromdate').val() || '',
				toDate: $('#todate').val() || ''
			};
			$.get('/api/accounts/transfer-book', params, function (res) {
				var data = (res && res.data) ? res.data : {};
				var rows = data.rows || [];
				if (!showDetails) {
					$('#table1').show();
					$('#table2').hide();
					$('#tableBody').empty().append(
						'<tr><td>1</td><td class="text-success"><strong>' + AccountsUI.formatAmount(data.totalCredit) + '</strong></td>' +
						'<td class="text-danger"><strong>' + AccountsUI.formatAmount(data.totalDebit) + '</strong></td></tr>'
					);
				} else {
					$('#table2').show();
					$('#table1').hide();
					var $tbody = $('#tableBody1');
					$tbody.empty();
					if (!rows.length) {
						$tbody.append('<tr><td colspan="8" class="text-center text-muted">No funds transfer records found.</td></tr>');
						return;
					}
					$.each(rows, function (idx, r) {
						$tbody.append(
							'<tr>' +
							'<td>' + (idx + 1) + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.branchName || '-') + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.txnDate) + '</td>' +
							'<td class="text-danger">' + AccountsUI.formatAmount(r.debitAmount) + '</td>' +
							'<td class="text-success">' + AccountsUI.formatAmount(r.creditAmount) + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.accountNo || '-') + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.accountHolder || r.glHeadName || '-') + '</td>' +
							'<td>' + AccountsUI.escapeHtml(r.sourceModule) + ' (' + AccountsUI.escapeHtml(r.voucherNo) + ')</td>' +
							'</tr>'
						);
					});
				}
			});
		}

		window.getTransferStatement = function () { loadTransferBook(false); return false; };
		window.getTransferStatement123 = function () { loadTransferBook(true); return false; };
		loadTransferBook(true);
	}

	// 7. DayBook.jsp
	function initDayBookPage() {
		if (!$('#fDate').length || !$('#tDate').length || !$('#tableBody').length) return;
		AccountsUI.loadBranches($('#selectbranch'), null, true);
		AccountsUI.loadLedgers($('#selectledger'), null, true);

		window.getSelectedDayBook = function () {
			var params = {
				branchName: $('#selectbranch').val() || 'ALL',
				ledgerName: $('#selectledger').val() || 'ALL',
				fromDate: $('#fDate').val() || '',
				toDate: $('#tDate').val() || ''
			};
			$.get('/api/accounts/day-book', params, function (res) {
				var data = (res && res.data) ? res.data : {};
				var rows = data.rows || [];
				var $tbody = $('#tableBody');
				$tbody.empty();
				if (!rows.length) {
					$tbody.append('<tr><td colspan="9" class="text-center text-muted">No day book transactions found.</td></tr>');
					return;
				}
				$.each(rows, function (idx, r) {
					$tbody.append(
						'<tr>' +
						'<td>' + (idx + 1) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.voucherNo) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.txnDate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.branchName || '-') + '</td>' +
						'<td>' + AccountsUI.escapeHtml((r.glHeadName || '') + (r.accountNo ? ' [' + r.accountNo + ']' : '')) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.paymentMode + ' / ' + r.sourceModule) + '</td>' +
						'<td class="text-danger">' + AccountsUI.formatAmount(r.debitAmount) + '</td>' +
						'<td class="text-success">' + AccountsUI.formatAmount(r.creditAmount) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.narration || '-') + '</td>' +
						'</tr>'
					);
				});
				$tbody.append(
					'<tr style="font-weight:bold;background:#f4f9f9;">' +
					'<td colspan="6" class="text-right">Totals (Net Cr - Dr: ' + AccountsUI.formatAmount(data.netBalance) + ')</td>' +
					'<td class="text-danger">' + AccountsUI.formatAmount(data.totalDebit) + '</td>' +
					'<td class="text-success">' + AccountsUI.formatAmount(data.totalCredit) + '</td>' +
					'<td></td></tr>'
				);
			});
			return false;
		};

		window.getSelectedDayBook();
	}

	// 8. JournalReport.jsp
	function initJournalReportPage() {
		if (!$('#selectbranch').length || !$('#tableBody1').length || $('#button1').length) return;
		AccountsUI.loadBranches($('#selectbranch'), null, true);

		window.getJournalReport = function () {
			var params = {
				branchName: $('#selectbranch').val() || 'ALL',
				fromDate: $('#fromdate').val() || '',
				toDate: $('#todate').val() || ''
			};
			$.get('/api/accounts/journal-report', params, function (res) {
				var data = (res && res.data) ? res.data : {};
				var rows = data.rows || [];
				var $tbody = $('#tableBody1');
				$tbody.empty();
				if (!rows.length) {
					$tbody.append('<tr><td colspan="5" class="text-center text-muted">No journal report entries found.</td></tr>');
					return;
				}
				$.each(rows, function (_, r) {
					$tbody.append(
						'<tr>' +
						'<td>' + AccountsUI.escapeHtml(r.voucherNo) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.txnDate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml((r.glHeadName || '') + (r.contraGlHeadName ? ' vs ' + r.contraGlHeadName : '') + (r.narration ? ' - ' + r.narration : '')) + '</td>' +
						'<td class="text-danger">' + AccountsUI.formatAmount(r.debitAmount) + '</td>' +
						'<td class="text-success">' + AccountsUI.formatAmount(r.creditAmount) + '</td>' +
						'</tr>'
					);
				});
				$tbody.append(
					'<tr style="font-weight:bold;background:#f4f9f9;">' +
					'<td colspan="3" class="text-right">Journal Totals (Cr vs Dr Balanced)</td>' +
					'<td class="text-danger">' + AccountsUI.formatAmount(data.totalDebit) + '</td>' +
					'<td class="text-success">' + AccountsUI.formatAmount(data.totalCredit) + '</td>' +
					'</tr>'
				);
			});
			return false;
		};

		window.getJournalReport();
	}
})(window, jQuery);
