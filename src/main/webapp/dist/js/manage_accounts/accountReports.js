(function (window, $) {
	'use strict';

	// 1. AccountLegMaster.jsp
	function initLedgerMasterPage() {
		if (!$('#ContentPlaceHolder1_gvLedgers').length) return;

		function renderLedgers() {
			$.get('/api/accounts/ledgers', function (res) {
				var list = (res && res.data) ? res.data : [];
				var $tbl = $('#ContentPlaceHolder1_gvLedgers');
				$tbl.find('tr:gt(0)').remove();
				if (!list.length) {
					$tbl.append('<tr><td colspan="4" class="text-center text-muted">No ledgers found.</td></tr>');
					return;
				}
				$.each(list, function (_, l) {
					$tbl.append(
						'<tr>' +
						'<td>' + AccountsUI.escapeHtml(l.glHeadNo) + ' - ' + AccountsUI.escapeHtml(l.ledgername) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(l.selectgroup) + '</td>' +
						'<td>' +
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
			AccountsUI.postJson('/api/accounts/ledgers/save', {
				ledgername: name,
				selectgroup: grp === '509' ? 'Bank A/C' : grp
			}, function (res) {
				AccountsUI.notify((res && res.message) || 'Ledger saved.', false);
				$('#ledgername').val('');
				renderLedgers();
			});
			return false;
		};

		$('#savebtn').off('click').on('click', function (e) {
			e.preventDefault();
			window.validateFormFields();
		});

		$('#ContentPlaceHolder1_gvLedgers').on('click', '.btn-del-master-ledger', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this ledger master record?')) return;
			AccountsUI.postAction('/api/accounts/ledgers/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Ledger deleted.', false);
				renderLedgers();
			});
		});
	}

	// 2. BankStatement.jsp
	function initBankStatementPage() {
		if (!$('#accountno').length) return;

		function populateAccounts() {
			var $sel = $('#accountno');
			$sel.empty().append('<option value="">-- Select Bank / Savings A/C No --</option>');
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
				if (!rows.length) {
					$tbody.append('<tr><td colspan="7" class="text-center text-muted">No statement entries found for the selected criteria.</td></tr>');
					return;
				}
				$.each(rows, function (_, r) {
					$tbody.append(
						'<tr>' +
						'<td>' + AccountsUI.escapeHtml(r.branchName || r.type) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.accountNo || params.accountNo || '-') + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.entryDate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.voucherNo + ' - ' + (r.narration || r.glHead)) + '</td>' +
						'<td class="text-success">' + AccountsUI.formatAmount(r.credit) + '</td>' +
						'<td class="text-danger">' + AccountsUI.formatAmount(r.debit) + '</td>' +
						'<td><strong>' + AccountsUI.formatAmount(r.runningBalance) + '</strong></td>' +
						'</tr>'
					);
				});
			});
			return false;
		};

		populateAccounts();
		window.BankStatementAjax();
	}

	// 3. ContraEntry.jsp
	function initContraEntryPage() {
		if (!$('#selectcrledger').length || !$('#selectdrledger').length) return;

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
					$tbody.append('<tr><td colspan="6" class="text-center text-muted">No contra entries found.</td></tr>');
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
			AccountsUI.postJson('/api/accounts/contras/save', payload, function (res) {
				AccountsUI.notify((res && res.message) || 'Contra entry saved.', false);
				$('#amount, #remarks').val('');
				AccountsUI.fetchNextNumbers(function (nums) {
					$('#receiptno').val(nums.contraVoucherNo || '');
				});
				loadContras(false);
			});
		});

		loadContras(false);
	}

	// 4. LedgerReport.jsp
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
					$tbody.append('<tr><td colspan="6" class="text-center text-muted">No ledger transactions found.</td></tr>');
					return;
				}
				$.each(rows, function (_, r) {
					var dr = (r.drCr === 'DEBIT' || r.drCr === 'JOURNAL' || r.drCr === 'CONTRA') ? AccountsUI.formatAmount(r.amount) : '0.00';
					var cr = (r.drCr === 'CREDIT' || r.drCr === 'JOURNAL' || r.drCr === 'CONTRA') ? AccountsUI.formatAmount(r.amount) : '0.00';
					$tbody.append(
						'<tr>' +
						'<td>' + AccountsUI.escapeHtml(r.entryDate) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.voucherNo) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.glHead + (r.narration ? ' - ' + r.narration : '')) + '</td>' +
						'<td>' + AccountsUI.escapeHtml(r.accountNo || r.sourceModule) + '</td>' +
						'<td class="text-danger">' + dr + '</td>' +
						'<td class="text-success">' + cr + '</td>' +
						'</tr>'
					);
				});
				$tbody.append(
					'<tr style="font-weight:bold;background:#f4f9f9;">' +
					'<td colspan="4" class="text-right">Totals (Net Balance: ' + AccountsUI.formatAmount(data.netBalance) + ')</td>' +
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
	});
})(window, jQuery);
