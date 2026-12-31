(function (window, $) {
	'use strict';

	var editingId = null;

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
		var $box = $('#loanAlertBox');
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
		return 'Operation failed. Please check Loan Scheme fields.';
	}

	function showStep(stepNum) {
		$('#loanSection, #deductionSection, #fineSection').hide();
		$('#step1, #step2, #step3').removeClass('active completed inactive').addClass('inactive');

		if (stepNum === 1) {
			$('#loanSection').show();
			$('#step1').removeClass('inactive').addClass('active');
		} else if (stepNum === 2) {
			$('#deductionSection').show();
			$('#step1').removeClass('inactive').addClass('completed');
			$('#step2').removeClass('inactive').addClass('active');
		} else if (stepNum === 3) {
			$('#fineSection').show();
			$('#step1, #step2').removeClass('inactive').addClass('completed');
			$('#step3').removeClass('inactive').addClass('active');
		}
	}

	function recalculateDeductions() {
		var p = parseFloat($('#processingFee').val()) || 0;
		var l = parseFloat($('#legalAmt').val()) || 0;
		var g = parseFloat($('#gst').val()) || 0;
		var i = parseFloat($('#insuranceAmt').val()) || 0;
		var v = parseFloat($('#valuerFees').val()) || 0;
		$('#totalDeductionPct').val((p + l + g + i + v).toFixed(2) + '%');
	}

	function clearErrors() {
		$('#loanPlanForm span[id$="Msg"]').hide().text('');
	}

	function showFieldError(spanId, msg) {
		$('#' + spanId).text(msg).show();
	}

	function validateStep1() {
		clearErrors();
		var ok = true;
		if (!$.trim($('#loanName').val())) { showFieldError('loanNameMsg', 'Loan Name is required.'); ok = false; }
		var minAge = parseFloat($('#minAge').val());
		var maxAge = parseFloat($('#maxAge').val());
		if (isNaN(minAge) || minAge <= 0) { showFieldError('minAgeMsg', 'Enter valid Min Age.'); ok = false; }
		if (isNaN(maxAge) || maxAge < minAge) { showFieldError('maxAgeMsg', 'Max Age >= Min Age.'); ok = false; }
		var minAmt = parseFloat($('#minAmount').val());
		var maxAmt = parseFloat($('#maxAmount').val());
		if (isNaN(minAmt) || minAmt <= 0) { showFieldError('minAmountMsg', 'Enter valid Min Amount.'); ok = false; }
		if (isNaN(maxAmt) || maxAmt < minAmt) { showFieldError('maxAmountMsg', 'Max Amount >= Min Amount.'); ok = false; }
		var minT = parseFloat($('#minTerm').val());
		var maxT = parseFloat($('#maxTerm').val());
		if (isNaN(minT) || minT <= 0) { showFieldError('minTermMsg', 'Enter valid Min Term.'); ok = false; }
		if (isNaN(maxT) || maxT < minT) { showFieldError('maxTermMsg', 'Max Term >= Min Term.'); ok = false; }
		var roi = parseFloat($('#roi').val());
		if (isNaN(roi) || roi < 0) { showFieldError('roiMsg', 'Enter valid ROI (%).'); ok = false; }
		return ok;
	}

	function resetForm() {
		editingId = null;
		clearErrors();
		$('#loanName, #minAmount, #maxAmount, #minTerm, #maxTerm, #roi').val('');
		$('#loanType').prop('selectedIndex', 0);
		$('#emiCollection').val('Mly.');
		$('#roiType').val('Flat Interest');
		$('#emiType').val('Regular');
		$('#minAge').val('18');
		$('#maxAge').val('65');
		$('#securityType').val('PLEDGE');
		$('#planStatus').prop('checked', true).trigger('change');
		$('#processingFee, #legalAmt, #gst, #insuranceAmt, #valuerFees, #penalty').val('0');
		$('#gracePeriodDays').val('5');
		$('#penaltyType').val('Percentage');
		recalculateDeductions();
		$('#ContentPlaceHolder1_btnSave').text('Save Loan Scheme');
		$('#btnCancelEdit').hide();
		showStep(1);
	}

	function loadSchemes() {
		var search = $.trim($('#schemeSearchInput').val() || '');
		$.get('/api/loan/schemes', search ? { search: search } : {}, function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#ContentPlaceHolder1_gdvDataLoan');
			$tbody.empty();
			if (!list.length) {
				$tbody.append('<tr><td colspan="10" class="text-center text-muted">No loan schemes found. Fill the form above to add one.</td></tr>');
				return;
			}
			$.each(list, function (idx, s) {
				var st = (s.planStatus || 'Active');
				var badge = st.toLowerCase() === 'active' ? 'label-success' : 'label-default';
				var dedTotal = (parseFloat(s.processingFee || 0) + parseFloat(s.legalAmt || 0) +
					parseFloat(s.gst || 0) + parseFloat(s.insuranceAmt || 0) + parseFloat(s.valuerFees || 0)).toFixed(2);
				$tbody.append(
					'<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td><strong>' + escapeHtml(s.loanName) + '</strong><br><small class="text-muted">' + escapeHtml(s.securityType || '') + '</small></td>' +
					'<td>' + escapeHtml(s.loanType) + '</td>' +
					'<td>' + escapeHtml(s.emiCollection) + ' | ' + escapeHtml(s.emiType) + '</td>' +
					'<td><strong>' + escapeHtml(s.roi || 0) + '%</strong><br><small>' + escapeHtml(s.roiType) + '</small></td>' +
					'<td>' + fmt2(s.minAmount) + ' &ndash; ' + fmt2(s.maxAmount) + '</td>' +
					'<td>' + escapeHtml(s.minTerm) + ' &ndash; ' + escapeHtml(s.maxTerm) + ' inst.<br><small>Age ' + escapeHtml(s.minAge) + '&ndash;' + escapeHtml(s.maxAge) + '</small></td>' +
					'<td>Fees: ' + dedTotal + '%<br><small>Penalty: ' + escapeHtml(s.penalty || 0) + ' (' + escapeHtml(s.penaltyType || '') + ', ' + escapeHtml(s.gracePeriodDays || 0) + 'd)</small></td>' +
					'<td><span class="label ' + badge + '">' + escapeHtml(st) + '</span></td>' +
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-scheme" data-id="' + s.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-del-scheme" data-id="' + s.id + '"><i class="fa fa-trash"></i></button>' +
					'</td>' +
					'</tr>'
				);
			});
		});
	}

	function saveScheme() {
		if (!validateStep1()) {
			showStep(1);
			notify('Please correct the required Loan Plan fields in Step 1.', true);
			return;
		}
		var payload = {
			type: 'Loan',
			loanName: $.trim($('#loanName').val()),
			loanType: $('#loanType').val(),
			emiCollection: $('#emiCollection').val(),
			roiType: $('#roiType').val(),
			emiType: $('#emiType').val(),
			minAge: $('#minAge').val(),
			maxAge: $('#maxAge').val(),
			minAmount: $('#minAmount').val(),
			maxAmount: $('#maxAmount').val(),
			minTerm: $('#minTerm').val(),
			maxTerm: $('#maxTerm').val(),
			roi: $('#roi').val(),
			securityType: $('#securityType').val(),
			planStatus: $('#planStatus').is(':checked') ? 'Active' : 'Inactive',
			processingFee: $('#processingFee').val() || '0',
			legalAmt: $('#legalAmt').val() || '0',
			gst: $('#gst').val() || '0',
			insuranceAmt: $('#insuranceAmt').val() || '0',
			valuerFees: $('#valuerFees').val() || '0',
			gracePeriodDays: $('#gracePeriodDays').val() || '0',
			penaltyType: $('#penaltyType').val() || 'Percentage',
			penalty: $('#penalty').val() || '0'
		};

		var url = editingId ? ('/api/loan/schemes/update/' + editingId) : '/api/loan/schemes/save';
		$('#ContentPlaceHolder1_btnSave').prop('disabled', true);
		$.ajax({
			type: 'POST',
			url: url,
			contentType: 'application/json',
			data: JSON.stringify(payload),
			success: function (res) {
				$('#ContentPlaceHolder1_btnSave').prop('disabled', false);
				notify((res && res.message) || 'Loan scheme saved.', false);
				resetForm();
				loadSchemes();
			},
			error: function (xhr) {
				$('#ContentPlaceHolder1_btnSave').prop('disabled', false);
				notify(extractErr(xhr), true);
			}
		});
	}

	$(document).ready(function () {
		showStep(1);
		recalculateDeductions();
		loadSchemes();

		$('#planStatus').on('change', function () {
			var on = $(this).is(':checked');
			$('#planStatusLabel').text(on ? 'Active' : 'Inactive')
				.css('color', on ? '#008385' : '#999');
		});

		$('.ded-calc').on('input change', recalculateDeductions);

		$('#btnToStep2').on('click', function () {
			if (validateStep1()) showStep(2);
		});
		$('#btnBackStep1').on('click', function () { showStep(1); });
		$('#btnToStep3').on('click', function () { showStep(3); });
		$('#btnBackStep2').on('click', function () { showStep(2); });

		$('#step1').on('click', function () { showStep(1); });
		$('#step2').on('click', function () { if (validateStep1()) showStep(2); });
		$('#step3').on('click', function () { if (validateStep1()) showStep(3); });

		$('#ContentPlaceHolder1_btnSave').on('click', saveScheme);
		$('#btnResetScheme, #btnCancelEdit').on('click', resetForm);
		$('#btnSearchScheme').on('click', loadSchemes);
		$('#schemeSearchInput').on('keypress', function (e) {
			if (e.which === 13) { e.preventDefault(); loadSchemes(); }
		});

		$('#ContentPlaceHolder1_gdvDataLoan').on('click', '.btn-edit-scheme', function () {
			var id = $(this).data('id');
			$.get('/api/loan/schemes/' + id, function (res) {
				var s = res && res.data;
				if (!s) return;
				editingId = s.id;
				$('#loanName').val(s.loanName || '');
				$('#loanType').val(s.loanType || 'Property Loan');
				$('#emiCollection').val(s.emiCollection || 'Mly.');
				$('#roiType').val(s.roiType || 'Flat Interest');
				$('#emiType').val(s.emiType || 'Regular');
				$('#minAge').val(s.minAge || '18');
				$('#maxAge').val(s.maxAge || '65');
				$('#minAmount').val(s.minAmount || '');
				$('#maxAmount').val(s.maxAmount || '');
				$('#minTerm').val(s.minTerm || '');
				$('#maxTerm').val(s.maxTerm || '');
				$('#roi').val(s.roi || '');
				$('#securityType').val(s.securityType || 'PLEDGE');
				$('#planStatus').prop('checked', (s.planStatus || 'Active').toLowerCase() === 'active').trigger('change');
				$('#processingFee').val(s.processingFee || '0');
				$('#legalAmt').val(s.legalAmt || '0');
				$('#gst').val(s.gst || '0');
				$('#insuranceAmt').val(s.insuranceAmt || '0');
				$('#valuerFees').val(s.valuerFees || '0');
				$('#gracePeriodDays').val(s.gracePeriodDays || '0');
				$('#penaltyType').val(s.penaltyType || 'Percentage');
				$('#penalty').val(s.penalty || '0');
				recalculateDeductions();
				$('#ContentPlaceHolder1_btnSave').text('Update Loan Scheme');
				$('#btnCancelEdit').show();
				showStep(1);
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#ContentPlaceHolder1_gdvDataLoan').on('click', '.btn-del-scheme', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Delete this Loan Scheme?')) return;
			$.post('/api/loan/schemes/delete/' + id, function (res) {
				notify((res && res.message) || 'Loan scheme deleted.', false);
				if (editingId === id) resetForm();
				loadSchemes();
			}).fail(function (xhr) {
				notify(extractErr(xhr), true);
			});
		});
	});
})(window, jQuery);
