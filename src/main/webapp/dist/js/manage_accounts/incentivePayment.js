(function (window, $) {
	'use strict';

	var editingId = null;

	function recalculateIncentive() {
		var selfB = parseFloat($('#selfbusiness').val()) || 0;
		var teamB = parseFloat($('#teambusiness').val()) || 0;
		$('#totalbusiness').val((selfB + teamB).toFixed(2));

		var gross = parseFloat($('#totalincentive').val()) || 0;
		var allow = parseFloat($('#allowance').val()) || 0;
		var tds = parseFloat($('#tds').val()) || 0;
		var svc = parseFloat($('#servicecharge').val()) || 0;
		var net = Math.max(0, gross + allow - tds - svc);
		$('#netpayable').val(net.toFixed(2));
	}

	function resetForm() {
		editingId = null;
		$('#btnPayIncentive').text('Pay Incentive');
		$('#teamMemberSelect').val('');
		$('#code, #name, #position, #totalincentive, #accountNo, #remarks').val('');
		$('#selfbusiness, #teambusiness, #tds, #servicecharge, #allowance').val('0');
		$('#totalbusiness, #netpayable').val('0.00');
		refreshNumbers();
	}

	function refreshNumbers() {
		if (editingId) return;
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#voucherNo').val(nums.incentiveVoucherNo || '');
			if (!$('#paydate').val()) $('#paydate').val(nums.today || '');
		});
	}

	function applyTeamMemberToForm(m) {
		if (!m) return;
		$('#code').val(m.code || m.empCode || '');
		$('#name').val(m.name || m.empName || '');
		$('#position').val(m.position || m.designation || '');
		if (m.branch) $('#paybranch').val(m.branch);
		if (m.bankAccount) $('#accountNo').val(m.bankAccount);
	}

	function loadTeamMembersFromManageTeam() {
		$.get('/api/accounts/team-members', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $dl = $('#teamMembersDatalist');
			if (!$dl.length) $dl = $('<datalist id="teamMembersDatalist"></datalist>').appendTo('body');
			$dl.empty();

			var $sel = $('#teamMemberSelect');
			$sel.empty().append('<option value="">-- Pick Team Member (' + list.length + ') --</option>');

			$.each(list, function (_, m) {
				var c = m.code || m.empCode || '';
				var n = m.name || m.empName || '';
				var pos = m.position || m.designation || '';
				$dl.append('<option value="' + AccountsUI.escapeHtml(c) + '">' + AccountsUI.escapeHtml(n) + (pos ? ' (' + AccountsUI.escapeHtml(pos) + ')' : '') + '</option>');
				$sel.append(
					'<option value="' + AccountsUI.escapeHtml(c) + '" ' +
					'data-name="' + AccountsUI.escapeHtml(n) + '" ' +
					'data-pos="' + AccountsUI.escapeHtml(pos) + '" ' +
					'data-branch="' + AccountsUI.escapeHtml(m.branch || '') + '" ' +
					'data-acc="' + AccountsUI.escapeHtml(m.bankAccount || '') + '">' +
					AccountsUI.escapeHtml(c + ' - ' + n + (pos ? ' [' + pos + ']' : '')) +
					'</option>'
				);
			});
			$('#code').attr('list', 'teamMembersDatalist');
		});
	}

	function loadTable(useFilter) {
		var params = {};
		if (useFilter) {
			if ($('#searchMonth').val() && $('#searchMonth').val() !== 'ALL') params.monthname = $('#searchMonth').val();
			if ($('#searchCode').val()) params.code = $.trim($('#searchCode').val());
		}
		$.get('/api/accounts/incentives', params, function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#incentiveTableBody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="10" class="text-center text-muted">No incentive payouts recorded yet.</td></tr>');
				return;
			}
			$.each(list, function (idx, r) {
				var ded = (r.tds || 0) + (r.servicecharge || 0);
				$tbody.append(
					'<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td><strong>' + AccountsUI.escapeHtml(r.voucherNo) + '</strong></td>' +
					'<td>' + AccountsUI.escapeHtml(r.monthname) + '<br><small>' + AccountsUI.escapeHtml(r.paydate) + '</small></td>' +
					'<td>' + AccountsUI.escapeHtml(r.code || '-') + ' - ' + AccountsUI.escapeHtml(r.name) + '</td>' +
					'<td>' + AccountsUI.formatAmount(r.totalbusiness) + '</td>' +
					'<td>' + AccountsUI.formatAmount(r.totalincentive) + '</td>' +
					'<td class="text-danger">' + AccountsUI.formatAmount(ded) + '</td>' +
					'<td class="text-success"><strong>' + AccountsUI.formatAmount(r.netpayable) + '</strong></td>' +
					'<td>' + AccountsUI.escapeHtml(r.paymentby) + ' | ' + AccountsUI.escapeHtml(r.paybranch) + '</td>' +
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-inc" data-id="' + r.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-del-inc" data-id="' + r.id + '"><i class="fa fa-trash"></i> Delete</button>' +
					'</td>' +
					'</tr>'
				);
			});
		});
	}

	$(document).ready(function () {
		AccountsUI.loadBranches($('#paybranch'), null, false);
		AccountsUI.loadBanks($('#bankOrCash'), true);
		AccountsUI.populateSavingsHolders(null, $('#accountNo'));
		loadTeamMembersFromManageTeam();
		refreshNumbers();
		loadTable(false);

		$('.inc-calc').on('input change', recalculateIncentive);

		$('#teamMemberSelect').on('change', function () {
			var $opt = $(this).find('option:selected');
			var c = $(this).val();
			if (!c) return;
			applyTeamMemberToForm({
				code: c,
				name: $opt.attr('data-name') || '',
				position: $opt.attr('data-pos') || '',
				branch: $opt.attr('data-branch') || '',
				bankAccount: $opt.attr('data-acc') || ''
			});
		});

		$('#code').on('change blur', function () {
			var code = $.trim($(this).val());
			if (!code) return;
			$.get('/api/accounts/lookup-team-member', { code: code }, function (res) {
				if (res && res.data) applyTeamMemberToForm(res.data);
			});
		});

		$('#btnSearchIncentive').on('click', function () { loadTable(true); });
		$('#btnResetIncentive').on('click', resetForm);

		$('#btnPayIncentive').on('click', function () {
			recalculateIncentive();
			var name = $.trim($('#name').val() || '');
			var net = parseFloat($('#netpayable').val()) || 0;
			if (!name) { AccountsUI.notify('Please select/enter Team Member Name.', true); return; }
			if (net <= 0) { AccountsUI.notify('Net Payable must be greater than 0.', true); return; }

			var payload = {
				voucherNo: $('#voucherNo').val() || '',
				monthname: $('#monthname').val() || 'January',
				code: $.trim($('#code').val() || ''),
				name: name,
				position: $.trim($('#position').val() || ''),
				selfbusiness: parseFloat($('#selfbusiness').val()) || 0,
				teambusiness: parseFloat($('#teambusiness').val()) || 0,
				totalbusiness: parseFloat($('#totalbusiness').val()) || 0,
				totalincentive: parseFloat($('#totalincentive').val()) || 0,
				tds: parseFloat($('#tds').val()) || 0,
				servicecharge: parseFloat($('#servicecharge').val()) || 0,
				allowance: parseFloat($('#allowance').val()) || 0,
				netpayable: net,
				paybranch: $('#paybranch').val() || '',
				paydate: $('#paydate').val() || '',
				paymentby: $('#paymentby').val() || 'Cash',
				bankOrCash: $('#bankOrCash').val() || 'Cash',
				accountNo: $.trim($('#accountNo').val() || ''),
				remarks: $.trim($('#remarks').val() || '')
			};
			var url = editingId ? '/api/accounts/incentives/update/' + editingId : '/api/accounts/incentives/save';
			AccountsUI.postJson(url, payload, function (res) {
				AccountsUI.notify((res && res.message) || 'Incentive payment saved.', false);
				resetForm();
				loadTable(false);
			});
		});

		$('#incentiveTableBody').on('click', '.btn-edit-inc', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/incentives/' + id, function (res) {
				var r = res && res.data;
				if (!r) return;
				editingId = r.id;
				$('#voucherNo').val(r.voucherNo || '');
				$('#monthname').val(r.monthname || 'January');
				$('#code').val(r.code || '');
				$('#name').val(r.name || '');
				$('#position').val(r.position || '');
				$('#selfbusiness').val(r.selfbusiness || 0);
				$('#teambusiness').val(r.teambusiness || 0);
				$('#totalbusiness').val(r.totalbusiness || 0);
				$('#totalincentive').val(r.totalincentive || 0);
				$('#tds').val(r.tds || 0);
				$('#servicecharge').val(r.servicecharge || 0);
				$('#allowance').val(r.allowance || 0);
				$('#netpayable').val(r.netpayable || 0);
				$('#paybranch').val(r.paybranch || '');
				$('#paydate').val(r.paydate || '');
				$('#paymentby').val(r.paymentby || 'Cash');
				$('#bankOrCash').val(r.bankOrCash || 'Cash');
				$('#accountNo').val(r.accountNo || '');
				$('#remarks').val(r.remarks || '');
				$('#btnPayIncentive').text('Update Incentive');
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#incentiveTableBody').on('click', '.btn-del-inc', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this incentive payment? Synced balances and rows will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/incentives/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Deleted.', false);
				if (editingId === id) resetForm();
				loadTable(false);
			});
		});
	});
})(window, jQuery);
