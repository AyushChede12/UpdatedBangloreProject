(function (window, $) {
	'use strict';

	var editingId = null;

	function recalculateMisInterest() {
		var amt = parseFloat($('#policyamount').val()) || 0;
		var rate = parseFloat($('#interestRate').val()) || 0;
		var monthly = (amt > 0 && rate > 0) ? (amt * rate / 1200) : 0;
		$('#intrestamount').val(monthly.toFixed(2));
		if (!$('#payamount').val() || parseFloat($('#payamount').val()) === 0) {
			$('#payamount').val(monthly.toFixed(2));
		}
	}

	function resetForm() {
		editingId = null;
		$('#PaySave').text('Pay MIS Interest');
		$('#policyno, #applicantname, #membercode, #policyamount, #payamount, #accountNo, #remarks').val('');
		$('#interestRate').val('10');
		$('#intrestamount').val('0.00');
		refreshNumbers();
	}

	function refreshNumbers() {
		if (editingId) return;
		AccountsUI.fetchNextNumbers(function (nums) {
			$('#voucherNo').val(nums.misVoucherNo || '');
			if (!$('#policydate').val()) $('#policydate').val(nums.today || '');
			if (!$('#paydate').val()) $('#paydate').val(nums.today || '');
		});
	}

	function loadMisPoliciesDatalist() {
		$.get('/api/accounts/mis-policies', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $dl = $('#misPoliciesDatalist');
			if (!$dl.length) $dl = $('<datalist id="misPoliciesDatalist"></datalist>').appendTo('body');
			$dl.empty();
			$.each(list, function (_, p) {
				$dl.append('<option value="' + AccountsUI.escapeHtml(p.policyno) + '">' + AccountsUI.escapeHtml(p.applicantname) + ' (Amt: ' + AccountsUI.formatAmount(p.policyamount) + ')</option>');
			});
			$('#policyno').attr('list', 'misPoliciesDatalist');
		});
	}

	function applyPolicyToForm(p) {
		if (!p) return;
		$('#policyno').val(p.policyno || '');
		$('#applicantname').val(p.applicantname || '');
		if (p.policydate) $('#policydate').val(p.policydate);
		if (p.policyamount !== undefined) $('#policyamount').val(p.policyamount);
		if (p.interestRate > 0) $('#interestRate').val(p.interestRate);
		if (p.intrestamount > 0) {
			$('#intrestamount').val(parseFloat(p.intrestamount).toFixed(2));
			$('#payamount').val(parseFloat(p.intrestamount).toFixed(2));
		} else {
			recalculateMisInterest();
		}
		if (p.schemename) $('#schemename').val(p.schemename);
		if (p.policybranch) {
			$('#policybranch').val(p.policybranch);
			if (!$('#paybranch').val()) $('#paybranch').val(p.policybranch);
		}
		if (p.membercode) $('#membercode').val(p.membercode);
	}

	function loadTable() {
		$.get('/api/accounts/mis-interests', function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#misTableBody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="9" class="text-center text-muted">No MIS interest payouts recorded yet.</td></tr>');
				return;
			}
			$.each(list, function (idx, r) {
				$tbody.append(
					'<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td><strong>' + AccountsUI.escapeHtml(r.voucherNo) + '</strong></td>' +
					'<td>' + AccountsUI.escapeHtml(r.policyno) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.applicantname) + (r.membercode ? '<br><small>' + AccountsUI.escapeHtml(r.membercode) + '</small>' : '') + '</td>' +
					'<td>' + AccountsUI.formatAmount(r.policyamount) + ' @ ' + (r.interestRate || 0) + '%</td>' +
					'<td class="text-success"><strong>' + AccountsUI.formatAmount(r.payamount) + '</strong></td>' +
					'<td>' + AccountsUI.escapeHtml(r.paydate) + '</td>' +
					'<td>' + AccountsUI.escapeHtml(r.paymentby) + ' | ' + AccountsUI.escapeHtml(r.paybranch || r.policybranch) + '</td>' +
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-mis" data-id="' + r.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-del-mis" data-id="' + r.id + '"><i class="fa fa-trash"></i> Delete</button>' +
					'</td>' +
					'</tr>'
				);
			});
		});
	}

	$(document).ready(function () {
		AccountsUI.loadBranches($('#policybranch'), null, false);
		AccountsUI.loadBranches($('#paybranch'), null, false);
		AccountsUI.loadBanks($('#bankOrCash'), true);
		AccountsUI.populateSavingsHolders(null, $('#accountNo'), function (acc) {
			if (!$('#applicantname').val()) $('#applicantname').val(acc.customerName || '');
			if (!$('#membercode').val()) $('#membercode').val(acc.memberCode || '');
			if (!$('#policybranch').val() && acc.branchName) $('#policybranch').val(acc.branchName);
			if (!$('#paybranch').val() && acc.branchName) $('#paybranch').val(acc.branchName);
		});
		loadMisPoliciesDatalist();
		refreshNumbers();
		loadTable();

		$('#policyno').on('change blur', function () {
			var pNo = $.trim($(this).val());
			if (!pNo) return;
			$.get('/api/accounts/lookup-mis-policy', { policyno: pNo }, function (res) {
				if (res && res.data) applyPolicyToForm(res.data);
			});
		});

		$('.mis-calc').on('input change', recalculateMisInterest);
		$('#btnResetMis').on('click', resetForm);

		$('#PaySave').on('click', function () {
			var policyNo = $.trim($('#policyno').val() || '');
			var appName = $.trim($('#applicantname').val() || '');
			var payAmt = parseFloat($('#payamount').val()) || 0;
			if (!policyNo || !appName) {
				AccountsUI.notify('Policy No. and Applicant Name are required.', true);
				return;
			}
			if (payAmt <= 0) {
				AccountsUI.notify('Pay Amount must be greater than 0.', true);
				return;
			}

			var payload = {
				voucherNo: $('#voucherNo').val() || '',
				policyno: policyNo,
				applicantname: appName,
				membercode: $.trim($('#membercode').val() || ''),
				policydate: $('#policydate').val() || '',
				policyamount: parseFloat($('#policyamount').val()) || 0,
				interestRate: parseFloat($('#interestRate').val()) || 0,
				intrestamount: parseFloat($('#intrestamount').val()) || payAmt,
				schemename: $.trim($('#schemename').val() || 'MIS Monthly Income'),
				policybranch: $('#policybranch').val() || '',
				payamount: payAmt,
				paybranch: $('#paybranch').val() || $('#policybranch').val() || '',
				paydate: $('#paydate').val() || '',
				paymentby: $('#paymentby').val() || 'Cash',
				bankOrCash: $('#bankOrCash').val() || 'Cash',
				accountNo: $.trim($('#accountNo').val() || ''),
				remarks: $.trim($('#remarks').val() || '')
			};

			var url = editingId ? '/api/accounts/mis-interests/update/' + editingId : '/api/accounts/mis-interests/save';
			AccountsUI.postJson(url, payload, function (res) {
				AccountsUI.notify((res && res.message) || 'MIS interest payout saved.', false);
				resetForm();
				loadTable();
			});
		});

		$('#misTableBody').on('click', '.btn-edit-mis', function () {
			var id = $(this).data('id');
			$.get('/api/accounts/mis-interests/' + id, function (res) {
				var r = res && res.data;
				if (!r) return;
				editingId = r.id;
				$('#voucherNo').val(r.voucherNo || '');
				$('#policyno').val(r.policyno || '');
				$('#applicantname').val(r.applicantname || '');
				$('#membercode').val(r.membercode || '');
				$('#policydate').val(r.policydate || '');
				$('#policyamount').val(r.policyamount || 0);
				$('#interestRate').val(r.interestRate || 0);
				$('#intrestamount').val(r.intrestamount || 0);
				$('#schemename').val(r.schemename || '');
				$('#policybranch').val(r.policybranch || '');
				$('#payamount').val(r.payamount || 0);
				$('#paybranch').val(r.paybranch || '');
				$('#paydate').val(r.paydate || '');
				$('#paymentby').val(r.paymentby || 'Cash');
				$('#bankOrCash').val(r.bankOrCash || 'Cash');
				$('#accountNo').val(r.accountNo || '');
				$('#remarks').val(r.remarks || '');
				$('#PaySave').text('Update MIS Payment');
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#misTableBody').on('click', '.btn-del-mis', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this MIS interest payment? Synced balances and rows will be reversed.')) return;
			AccountsUI.postAction('/api/accounts/mis-interests/delete/' + id, function (res) {
				AccountsUI.notify((res && res.message) || 'Deleted.', false);
				if (editingId === id) resetForm();
				loadTable();
			});
		});
	});
})(window, jQuery);
