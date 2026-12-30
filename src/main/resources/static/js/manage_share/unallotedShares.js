(function (window, $) {
	'use strict';

	var customersCache = [];
	var banksCache = [];
	var foundersCache = [];
	var savingsCache = [];
	var bootMeta = {};

	function escapeHtml(val) {
		if (val === null || val === undefined) return '';
		return String(val)
			.replace(/&/g, '&amp;')
			.replace(/</g, '&lt;')
			.replace(/>/g, '&gt;')
			.replace(/"/g, '&quot;')
			.replace(/'/g, '&#39;');
	}

	function fmt2(num) {
		var n = parseFloat(num);
		if (isNaN(n)) n = 0;
		return n.toLocaleString('en-IN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
	}

	function notify(msg, isErr) {
		var $box = $('#shareAlertBox');
		$box.stop(true, true)
			.removeClass('alert-success alert-danger')
			.addClass(isErr ? 'alert-danger' : 'alert-success')
			.html('<strong>' + (isErr ? 'Error: ' : 'Success: ') + '</strong>' + escapeHtml(msg))
			.fadeIn(150);
		$('html, body').animate({ scrollTop: 0 }, 200);
		setTimeout(function () { $box.fadeOut(450); }, 5000);
	}

	function extractErr(xhr) {
		if (xhr && xhr.responseJSON && xhr.responseJSON.message) return xhr.responseJSON.message;
		try {
			var p = JSON.parse(xhr.responseText);
			if (p && p.message) return p.message;
		} catch (e) {}
		return 'Operation failed. Please verify inputs.';
	}

	function recalculateAllotment() {
		var face = parseFloat($('#faceValue').val()) || 0;
		var qty = parseFloat($('#noOfShare').val()) || 0;
		var prevBal = parseFloat($('#previousBalance').val()) || 0;
		var prevQty = parseFloat($('#previousShareNo').val()) || 0;

		var allotAmt = face * qty;
		$('#allotmentAmount').val(allotAmt.toFixed(2));
		$('#sharebalance').val((prevBal + allotAmt).toFixed(2));
		$('#totalNoOfShare').val(prevQty + qty);

		if (qty > 0 && bootMeta.nextStartSerial) {
			var start = parseInt(bootMeta.nextStartSerial, 10) || 1;
			var end = start + Math.max(1, Math.floor(qty)) - 1;
			$('#shareSerialNo').val(start + ' - ' + end);
		} else {
			$('#shareSerialNo').val('');
		}
	}

	function selectCustomerByCode(code) {
		if (!code) return;
		var key = String(code).trim().toLowerCase();
		var c = customersCache.find(function (x) {
			return (x.customerId || '').toLowerCase() === key
				|| (x.customerNo || '').toLowerCase() === key
				|| String(x.id) === key;
		});
		if (!c) return;
		$('#memberNo').val(c.customerId);
		$('#clientNo').val(c.customerId);
		$('#memberName').val(c.customerName || '');
		if (c.branchName) $('#branchName').val(c.branchName);
		$('#doj').val(c.registrationDate || bootMeta.today || '');
		$('#previousBalance').val(c.shareAmount || '0.00');
		$('#previousShareNo').val(c.noOfShares || '0');
		$('#previousShareSerialNo').val(c.latestSerialRange || '-');
		if (c.photo) {
			var src = c.photo.indexOf('data:') === 0 ? c.photo : ('uploads/photos/' + c.photo);
			$('#preview').attr('src', src).on('error', function () {
				$(this).attr('src', 'dist/img/avatar5.png');
			});
		} else {
			$('#preview').attr('src', 'dist/img/avatar5.png');
		}
		var sb = savingsCache.find(function (s) {
			return (s.memberCode || '').toLowerCase() === (c.customerId || '').toLowerCase()
				|| (s.memberCode || '').toLowerCase() === (c.customerNo || '').toLowerCase();
		});
		if (sb) $('#sbAccountNo').val(sb.accountNo).trigger('change');
		recalculateAllotment();
	}

	function loadBootstrapAndTable() {
		$.get('/api/shares/bootstrap', function (res) {
			var d = (res && res.data) ? res.data : {};
			bootMeta = d;
			customersCache = d.customers || [];
			banksCache = d.banks || [];
			foundersCache = d.founders || [];
			savingsCache = d.savingsAccounts || [];

			var $br = $('#branchName');
			var $fBr = $('#filterBranch');
			$br.empty().append('<option value="">-- Select Branch --</option>');
			$fBr.empty().append('<option value="ALL">All Branches</option>');
			$.each(d.branches || [], function (_, b) {
				$br.append('<option value="' + escapeHtml(b.branchName) + '">' + escapeHtml(b.branchName) + '</option>');
				$fBr.append('<option value="' + escapeHtml(b.branchName) + '">' + escapeHtml(b.branchName) + '</option>');
			});

			var $src = $('#bankSourceSelect');
			$src.empty();
			$.each(banksCache, function (_, bk) {
				var bkCode = bk.bankId || ('BNK-' + bk.id);
				$src.append('<option value="' + escapeHtml(bkCode) + '" data-kind="BANK" data-name="' + escapeHtml(bk.bankName) + '">' +
					escapeHtml(bk.bankName + ' (' + (bk.accountNo || '-') + ')') + '</option>');
			});
			$src.append('<option value="BANK_CAPITAL" data-kind="BANK_CAPITAL" data-name="Bank Authorized Share Capital">Bank Authorized Share Capital</option>');
			$.each(foundersCache, function (_, f) {
				$src.append('<option value="' + escapeHtml(f.founderNo) + '" data-kind="FOUNDER" data-name="' + escapeHtml(f.fullName) + '">' +
					escapeHtml(f.founderNo + ' - ' + f.fullName) + '</option>');
			});

			var $bank = $('#bankOrCash');
			$bank.empty().append('<option value="Cash">Cash Counter</option>');
			$.each(banksCache, function (_, bk) {
				$bank.append('<option value="' + escapeHtml(bk.bankName) + '">' + escapeHtml(bk.bankName) + '</option>');
			});

			var $mem = $('#memberNo');
			$mem.empty().append('<option value="">-- Select Customer --</option>');
			$.each(customersCache, function (_, c) {
				$mem.append('<option value="' + escapeHtml(c.customerId) + '">' +
					escapeHtml(c.customerId + ' - ' + c.customerName + ' [' + c.noOfShares + ' Shares]') + '</option>');
			});

			var $dl = $('#unallotSbDatalist');
			if (!$dl.length) $dl = $('<datalist id="unallotSbDatalist"></datalist>').appendTo('body');
			$dl.empty();
			$.each(savingsCache, function (_, s) {
				$dl.append('<option value="' + escapeHtml(s.accountNo) + '">' + escapeHtml(s.customerName + ' (Bal: Rs. ' + fmt2(s.balance) + ')') + '</option>');
			});
			$('#sbAccountNo').attr('list', 'unallotSbDatalist');

			$('#faceValue').val(d.defaultFaceValue || '10.00');
			$('#voucherNo').val(d.nextVoucherNo || '');
			$('#certificateNoTo').val(d.nextCertificateNo || '');
			if (!$('#transferDate').val()) $('#transferDate').val(d.today || '');
			if (!$('#doj').val()) $('#doj').val(d.today || '');

			loadUnallotedReport();
		});
	}

	function loadUnallotedReport() {
		var params = {
			onlyZero: $('#filterOnlyZero').val() === 'true'
		};
		var br = $('#filterBranch').val();
		var srch = $.trim($('#filterSearch').val() || '');
		if (br && br !== 'ALL') params.branchName = br;
		if (srch) params.search = srch;

		$.get('/api/shares/unalloted', params, function (res) {
			var d = (res && res.data) ? res.data : {};
			var s = d.summary || {};
			$('#kpiAuthCap').text('Rs. ' + fmt2(s.authorizedCapital || 0) + ' (' + (s.authorizedShares || 0) + ')');
			$('#kpiPaidUp').text('Rs. ' + fmt2(s.totalPaidUpAmount || 0) + ' (' + (s.totalAllottedShares || 0) + ')');
			$('#kpiUnallotted').text('Rs. ' + fmt2(s.unallottedCapital || 0) + ' (' + (s.unallottedShares || 0) + ')');
			$('#kpiZeroShare').text(s.zeroShareCustomers || 0);

			// Also merge latestSerialRange into customersCache
			var list = d.customers || [];
			$.each(list, function (_, item) {
				var cached = customersCache.find(function (c) { return c.customerId === item.customerId; });
				if (cached) cached.latestSerialRange = item.latestSerialRange;
			});

			var $tbody = $('#unallotedTableBody');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="9" class="text-center text-muted">No matching customers found.</td></tr>');
				return;
			}
			$.each(list, function (idx, c) {
				var isZero = parseFloat(c.noOfShares || 0) <= 0;
				var badge = isZero ? '<span class="label label-danger">0 (Unallotted)</span>'
					: '<span class="label label-success">' + escapeHtml(c.noOfShares) + '</span>';
				$tbody.append(
					'<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td><strong>' + escapeHtml(c.customerId) + '</strong></td>' +
					'<td>' + escapeHtml(c.customerName) + '</td>' +
					'<td>' + escapeHtml(c.branchName || '-') + '</td>' +
					'<td>' + escapeHtml(c.registrationDate || '-') + '</td>' +
					'<td>' + badge + '</td>' +
					'<td><strong>' + fmt2(c.shareAmount) + '</strong></td>' +
					'<td>' + escapeHtml(c.latestSerialRange || '-') + '</td>' +
					'<td><button type="button" class="btn btn-xs btn-primary btn-select-allot" data-id="' + escapeHtml(c.customerId) + '"><i class="fa fa-plus-circle"></i> Allot Shares</button></td>' +
					'</tr>'
				);
			});
		});
	}

	function resetForm() {
		$('#memberNo').val('');
		$('#clientNo, #memberName, #noOfShare, #shareSerialNo, #sbAccountNo, #remarks').val('');
		$('#previousShareNo, #totalNoOfShare').val('0');
		$('#previousBalance, #allotmentAmount, #sharebalance').val('0.00');
		$('#previousShareSerialNo').val('-');
		$('#sbBalanceHint').text('');
		$('#preview').attr('src', 'dist/img/avatar5.png');
		$('#shareDetailsSection').show();
		$('#paymentDetailsSection').hide();
		$('#step1').removeClass('completed').addClass('active');
		$('#step2').removeClass('active').addClass('inactive');
		loadBootstrapAndTable();
	}

	function saveAllotment() {
		var custCode = $.trim($('#clientNo').val() || $('#memberNo').val() || '');
		var qty = parseFloat($('#noOfShare').val()) || 0;
		var face = parseFloat($('#faceValue').val()) || 0;

		if (!custCode) {
			notify('Please select a Customer / Member.', true);
			return;
		}
		if (qty <= 0 || face <= 0) {
			notify('Please enter valid No. of Shares and Face Value.', true);
			return;
		}

		var $srcOpt = $('#bankSourceSelect option:selected');
		var payload = {
			voucherNo: $.trim($('#voucherNo').val() || ''),
			transferType: 'BANK_TO_CUSTOMER',
			sourceType: $srcOpt.attr('data-kind') || 'BANK_CAPITAL',
			memberNoFrom: $('#bankSourceSelect').val() || 'BANK_CAPITAL',
			memberNameFrom: $srcOpt.attr('data-name') || 'Bank Authorized Share Capital',
			memberNoTo: custCode,
			branchName: $('#branchName').val() || '',
			membershipDate: $('#doj').val() || '',
			faceValue: String(face.toFixed(2)),
			noOfShare: String(qty),
			shareSerialNo: $.trim($('#shareSerialNo').val() || ''),
			certificateNoTo: $.trim($('#certificateNoTo').val() || ''),
			transferDate: $('#transferDate').val() || bootMeta.today || '',
			paymode: $('#paymode').val() || 'Cash',
			bankOrCash: $('#bankOrCash').val() || 'Cash',
			sbAccountNo: $.trim($('#sbAccountNo').val() || ''),
			remarks: $.trim($('#remarks').val() || 'Unallotted share allotment')
		};

		$('#btnSave').prop('disabled', true);
		$.ajax({
			type: 'POST',
			url: '/api/shares/transfers/save',
			contentType: 'application/json',
			data: JSON.stringify(payload),
			success: function (res) {
				$('#btnSave').prop('disabled', false);
				notify((res && res.message) || 'Shares allotted successfully.', false);
				resetForm();
			},
			error: function (xhr) {
				$('#btnSave').prop('disabled', false);
				notify(extractErr(xhr), true);
			}
		});
	}

	$(document).ready(function () {
		loadBootstrapAndTable();

		$('#memberNo').on('change', function () {
			selectCustomerByCode($(this).val());
		});
		$('#clientNo').on('change blur', function () {
			selectCustomerByCode($(this).val());
		});
		$('.unallot-calc').on('input change', recalculateAllotment);

		$('#bankSourceSelect').on('change', function () {
			var $opt = $(this).find('option:selected');
			if ($opt.attr('data-kind') === 'BANK' && $opt.attr('data-name')) {
				$('#bankOrCash').val($opt.attr('data-name'));
			}
		});

		$('#sbAccountNo').on('change blur input', function () {
			var q = $.trim($(this).val() || '').toLowerCase();
			var sb = savingsCache.find(function (s) { return (s.accountNo || '').toLowerCase() === q; });
			$('#sbBalanceHint').text(sb ? ('Available SB Balance: Rs. ' + fmt2(sb.balance)) : '');
		});

		$('#btnNextStep').on('click', function () {
			if (!$.trim($('#clientNo').val() || $('#memberNo').val() || '')) {
				notify('Please select a Customer first.', true);
				return;
			}
			if ((parseFloat($('#noOfShare').val()) || 0) <= 0) {
				notify('Please enter No. of Shares to allot.', true);
				return;
			}
			$('#shareDetailsSection').hide();
			$('#paymentDetailsSection').show();
			$('#step1').removeClass('active').addClass('completed');
			$('#step2').removeClass('inactive').addClass('active');
		});

		$('#btnPrevStep').on('click', function () {
			$('#paymentDetailsSection').hide();
			$('#shareDetailsSection').show();
			$('#step2').removeClass('active').addClass('inactive');
			$('#step1').removeClass('completed').addClass('active');
		});

		$('#btnSave').on('click', saveAllotment);
		$('#btnResetUnallot').on('click', resetForm);
		$('#btnSearchUnalloted, #filterOnlyZero, #filterBranch').on('click change', loadUnallotedReport);

		$('#unallotedTableBody').on('click', '.btn-select-allot', function () {
			var id = $(this).data('id');
			selectCustomerByCode(id);
			$('#noOfShare').focus();
			$('html, body').animate({ scrollTop: 0 }, 200);
		});
	});
})(window, jQuery);
