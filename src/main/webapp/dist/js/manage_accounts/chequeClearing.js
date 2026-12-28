(function (window, $) {
	'use strict';

	var ledgersCache = [];
	var editingChequeId = null;

	function resolveGl(glNo) {
		var code = $.trim(glNo);
		if (!code) return;
		var match = ledgersCache.find(function (l) {
			return String(l.glHeadNo || '') === code || String(l.id || '') === code;
		});
		if (match) {
			$('#glHeadNo').val(match.glHeadNo);
			$('#uniqueId').val(match.glHeadNo);
			$('#glHeadName').val(match.ledgername);
		}
	}

	function resetChequeForm() {
		editingChequeId = null;
		$('#btnSave').val('Save');
		$('#accountNo, #selectAccountHolder, #balance, #transactionAmount, #narration, #chequeNo').val('');
		refreshNumbers();
	}

	function loadChequeTables() {
		$.get('/api/accounts/cheques', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#chequeTableBody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="9" class="text-center text-muted">No cheque clearing records found.</td></tr>');
				return;
			}
			$.each(list, function (idx, c) {
				var st = (c.status || 'PENDING').toUpperCase();
				var badge = st === 'CLEARED' ? 'label-success' : (st === 'BOUNCED' ? 'label-danger' : 'label-warning');
				var actions = '<button type="button" class="btn btn-xs btn-primary btn-edit-cheque" data-id="' + c.id + '"><i class="fa fa-edit"></i> Edit</button> ';
				if (st !== 'CLEARED') {
					actions += '<button type="button" class="btn btn-xs btn-success btn-cheque-status" data-id="' + c.id + '" data-status="CLEARED">Clear</button> ';
				}
				if (st !== 'BOUNCED') {
					actions += '<button type="button" class="btn btn-xs btn-warning btn-cheque-status" data-id="' + c.id + '" data-status="BOUNCED">Bounce</button> ';
				}
				actions += '<button type="button" class="btn btn-xs btn-danger btn-delete-cheque" data-id="' + c.id + '"><i class="fa fa-trash"></i></button>';

				var tr = '<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(c.voucherNo) + (c.chequeNo ? '<br><small>Chq: ' + AccountsUI.escapeHtml(c.chequeNo) + '</small>' : '') + '</td>' +
					'<td>' + AccountsUI.escapeHtml(c.glHeadName || c.glHeadNo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(c.accountNo) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(c.accountHolder) + '</td>' +
					'<td>' + AccountsUI.formatAmount(c.balance) + '</td>' +
					'<td><strong>' + AccountsUI.formatAmount(c.transactionAmount) + '</strong></td>' +
					'<td><span class="label ' + badge + '">' + AccountsUI.escapeHtml(st) + '</span></td>' +
					'<td>' + actions + '</td>' +
					'</tr>';
				$tbody.append(tr);
			});
		});

		$.get('/api/accounts/cheques/pending', function (res) {
			var pending = (res && res.data) ? res.data : [];
			var $pendingSelect = $('#pendingChequeSelect');
			if (!$pendingSelect.length) return;
			$pendingSelect.empty().append('<option value="">-- Select Uncleared Cheque Receipt (Optional) --</option>');
			$.each(pending, function (_, r) {
				$pendingSelect.append(
					'<option value="' + AccountsUI.escapeHtml(r.voucherNo) + '" ' +
					'data-acc="' + AccountsUI.escapeHtml(r.accountNo) + '" ' +
					'data-holder="' + AccountsUI.escapeHtml(r.accountHolder) + '" ' +
					'data-amt="' + (r.amount || 0) + '" ' +
					'data-chq="' + AccountsUI.escapeHtml(r.instrumentNo || '') + '" ' +
					'data-gl="' + AccountsUI.escapeHtml(r.glHeadNo || '') + '" ' +
					'data-glname="' + AccountsUI.escapeHtml(r.glHeadName || '') + '" ' +
					'data-bank="' + AccountsUI.escapeHtml(r.bankOrCash || '') + '">' +
					AccountsUI.escapeHtml(r.voucherNo) + ' | Chq: ' + AccountsUI.escapeHtml(r.instrumentNo || '-') +
					' | ' + AccountsUI.escapeHtml(r.accountHolder) + ' (Rs. ' + AccountsUI.formatAmount(r.amount) + ')' +
					'</option>'
				);
			});
		});
	}

	function refreshNumbers() {
		if (editingChequeId) return;
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#voucherNo').val(nums.chequeVoucherNo || '');
			$('#entryDate').val(nums.today || '');
			var $scroll = $('#scroll');
			if ($scroll.length) {
				$scroll.empty().append('<option value="' + AccountsUI.escapeHtml(nums.scrollNo) + '">' + AccountsUI.escapeHtml(nums.scrollNo) + '</option>');
			}
		});
	}

	function saveCheque() {
		var amt = parseFloat($('#transactionAmount').val());
		if (isNaN(amt) || amt <= 0) {
			AccountsUI.notify('Please enter a valid Transaction Amount greater than 0.', true);
			return;
		}
		var payload = {
			voucherNo: $('#voucherNo').val() || '',
			entryDate: $('#entryDate').val() || '',
			scrollNo: $('#scroll').val() || '',
			modeCashBank: $('input[name="typeCashBank"]:checked').val() || 'Bank',
			bankOrCash: $('#selectBank').val() || 'Cash',
			sourceBalance: parseFloat($('#balanceDebit').val()) || 0,
			narration: $.trim($('#narration').val() || ''),
			branchCode: $('#branchCode').val() || '1',
			branchName: $('#branch').val() || 'H.O.',
			glHeadNo: $('#glHeadNo').val() || '',
			glHeadName: $('#glHeadName').val() || '',
			accountNo: $('#accountNo').val() || '',
			accountHolder: $('#selectAccountHolder').val() || '',
			balance: parseFloat($('#balance').val()) || 0,
			transactionAmount: amt,
			transactionType: ($('input[name="transactionType"]:checked').val() || 'CREDIT').toUpperCase(),
			chequeNo: $('#chequeNo').val() || '',
			status: $('#chequeStatus').val() || 'CLEARED'
		};

		var url = editingChequeId
			? '/api/accounts/cheques/update/' + editingChequeId
			: '/api/accounts/cheques/save';

		$('#btnSave').prop('disabled', true);
		AccountsUI.postJson(url, payload, function (res) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify((res && res.message) || 'Cheque clearing entry saved.', false);
			if (payload.accountNo) {
				AccountsUI.lookupAccount(payload.accountNo, null, function (acc) {
					$('#balance').val(acc.balance);
				});
			}
			resetChequeForm();
			loadChequeTables();
		}, function (err) {
			$('#btnSave').prop('disabled', false);
			AccountsUI.notify(err, true);
		});
	}

	window.getBalanceByBranchName = function () {
		var $opt = $('#selectBank option:selected');
		$('#uniqueIdD').val($opt.attr('data-gl') || '');
		$('#balanceDebit').val($opt.attr('data-bal') || '0');
	};

	$(document).ready(function () {
		AccountsUI.loadBranches($('#branch'), $('#branchCode'), false);
		AccountsUI.loadBanks($('#selectBank'), true);
		$.get('/api/accounts/ledgers', function (res) {
			ledgersCache = (res && res.data) ? res.data : [];
			var dlId = 'chequeGlDatalist';
			var $dl = $('#' + dlId);
			if (!$dl.length) $dl = $('<datalist id="' + dlId + '"></datalist>').appendTo('body');
			$dl.empty();
			$.each(ledgersCache, function (_, l) {
				$dl.append('<option value="' + AccountsUI.escapeHtml(l.glHeadNo) + '">' + AccountsUI.escapeHtml(l.ledgername) + '</option>');
			});
			$('#glHeadNo').attr('list', dlId);
			if (ledgersCache.length && !$('#glHeadNo').val()) {
				$('#glHeadNo').val(ledgersCache[0].glHeadNo);
				$('#uniqueId').val(ledgersCache[0].glHeadNo);
				$('#glHeadName').val(ledgersCache[0].ledgername);
			}
		});
		AccountsUI.populateSavingsHolders(null, $('#accountNo'), function (acc) {
			$('#selectAccountHolder').val(acc.customerName || '');
			$('#balance').val(acc.balance !== undefined ? acc.balance : 0);
			if (acc.branchName) $('#branch').val(acc.branchName);
			if (acc.branchCode) $('#branchCode').val(acc.branchCode);
		});

		refreshNumbers();
		loadChequeTables();

		$('#glHeadNo').on('input change blur', function () {
			resolveGl($(this).val());
		});

		$('#pendingChequeSelect').on('change', function () {
			var $opt = $(this).find('option:selected');
			if (!$opt.val()) return;
			$('#voucherNo').val($opt.val());
			$('#accountNo').val($opt.attr('data-acc') || '').trigger('change');
			$('#selectAccountHolder').val($opt.attr('data-holder') || '');
			$('#transactionAmount').val($opt.attr('data-amt') || '');
			$('#chequeNo').val($opt.attr('data-chq') || '');
			if ($opt.attr('data-gl')) $('#glHeadNo').val($opt.attr('data-gl'));
			if ($opt.attr('data-glname')) $('#glHeadName').val($opt.attr('data-glname'));
			if ($opt.attr('data-bank')) $('#selectBank').val($opt.attr('data-bank')).trigger('change');
		});

		$('#btnSave').on('click', function (e) {
			e.preventDefault();
			saveCheque();
		});

		$('#resetBtn').on('click', function (e) {
			e.preventDefault();
			resetChequeForm();
		});

		$('#chequeTableBody').on('click', '.btn-edit-cheque', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/cheques/' + id, function (res) {
				var c = res && res.data;
				if (!c) return;
				editingChequeId = c.id;
				$('#voucherNo').val(c.voucherNo || '');
				$('#entryDate').val(c.entryDate || '');
				$('input[name="typeCashBank"][value="' + (c.modeCashBank || 'Bank') + '"]').prop('checked', true);
				$('#selectBank').val(c.bankOrCash || '').trigger('change');
				$('#narration').val(c.narration || '');
				$('#branchCode').val(c.branchCode || '1');
				$('#branch').val(c.branchName || '');
				$('#glHeadNo').val(c.glHeadNo || '');
				$('#glHeadName').val(c.glHeadName || '');
				$('#accountNo').val(c.accountNo || '');
				$('#selectAccountHolder').val(c.accountHolder || '');
				$('#balance').val(c.balance !== undefined ? c.balance : '');
				$('#transactionAmount').val(c.transactionAmount || '');
				$('input[name="transactionType"][value="' + (c.transactionType || 'CREDIT').toLowerCase() + '"]').prop('checked', true);
				$('#chequeNo').val(c.chequeNo || '');
				$('#chequeStatus').val(c.status || 'CLEARED');
				$('#btnSave').val('Update Cheque');
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#chequeTableBody').on('click', '.btn-cheque-status', function () {
			var id = $(this).data('id');
			var status = $(this).data('status');
			AccountsUI.postAction('/api/accounts/cheques/status/' + id + '?status=' + encodeURIComponent(status), function (res) {
				AccountsUI.notify((res && res.message) || 'Cheque status updated.', false);
				loadChequeTables();
			});
		});

		$('#chequeTableBody').on('click', '.btn-delete-cheque', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this cheque clearing entry? Synced balances and rows will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/cheques/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Cheque entry deleted.', false);
				if (editingChequeId === id) resetChequeForm();
				loadChequeTables();
			});
		});
	});
})(window, jQuery);
