(function (window, $) {
	'use strict';

	var certsCache = [];
	var companyInfo = {};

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

	function loadDropdowns() {
		$.get('/api/shares/bootstrap', function (res) {
			var d = (res && res.data) ? res.data : {};
			var $br = $('#certBranch');
			$br.empty().append('<option value="ALL">All Branches</option>');
			$.each(d.branches || [], function (_, b) {
				$br.append('<option value="' + escapeHtml(b.branchName) + '">' + escapeHtml(b.branchName) + '</option>');
			});

			var $cust = $('#certCustomer');
			$cust.empty().append('<option value="ALL">All Customers</option>');
			$.each(d.customers || [], function (_, c) {
				$cust.append('<option value="' + escapeHtml(c.customerId) + '">' +
					escapeHtml(c.customerId + ' - ' + c.customerName) + '</option>');
			});
		});
	}

	function loadCertificates() {
		var params = {};
		var br = $('#certBranch').val();
		var cust = $('#certCustomer').val();
		var cno = $.trim($('#certNoFilter').val() || '');
		var srch = $.trim($('#certSearch').val() || '');
		var fDt = $('#certFromDate').val();
		var tDt = $('#certToDate').val();
		if (br && br !== 'ALL') params.branchName = br;
		if (cust && cust !== 'ALL') params.customerId = cust;
		if (cno) params.certificateNo = cno;
		if (srch) params.search = srch;
		if (fDt) params.fromDate = fDt;
		if (tDt) params.toDate = tDt;

		$.get('/api/shares/certificates', params, function (res) {
			var d = (res && res.data) ? res.data : {};
			companyInfo = d.company || {};
			certsCache = d.certificates || [];

			$('#sumTotalCerts').text(d.totalCertificates || 0);
			$('#sumCertShares').text(d.totalShares || 0);
			$('#sumCertAmount').text('Rs. ' + fmt2(d.totalAmount || 0));

			var $tbody = $('#certTableBody');
			$tbody.empty();
			if (!certsCache.length) {
				$tbody.append('<tr><td colspan="12" class="text-center text-muted">No share certificates found for the selected criteria.</td></tr>');
				return;
			}
			$.each(certsCache, function (idx, r) {
				$tbody.append(
					'<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td><strong class="text-primary">' + escapeHtml(r.certificateNo) + '</strong></td>' +
					'<td>' + escapeHtml(r.voucherNo || '-') + '</td>' +
					'<td><strong>' + escapeHtml(r.customerId) + '</strong> - ' + escapeHtml(r.customerName) + '</td>' +
					'<td>' + escapeHtml(r.branchName || '-') + '</td>' +
					'<td>' + escapeHtml(r.issueDate || '-') + '</td>' +
					'<td>' + escapeHtml(r.fromSource || '-') + '</td>' +
					'<td><strong>' + escapeHtml(r.noOfShares) + '</strong></td>' +
					'<td class="text-success"><strong>' + fmt2(r.shareAmount) + '</strong></td>' +
					'<td>' + escapeHtml(r.dnoRange || 'Pending') + '</td>' +
					'<td>' + escapeHtml(r.paymode || '-') + '</td>' +
					'<td><button type="button" class="btn btn-xs btn-success btn-view-cert" data-idx="' + idx + '"><i class="fa fa-print"></i> View / Print</button></td>' +
					'</tr>'
				);
			});
		});
	}

	function openCertificateModal(row) {
		if (!row) return;
		$('#pCompanyName').text(companyInfo.companyName || 'EQFI NIDHI LIMITED');
		var sub = [];
		if (companyInfo.companyAddress) sub.push(companyInfo.companyAddress);
		if (companyInfo.companyCin) sub.push('CIN: ' + companyInfo.companyCin);
		$('#pCompanySub').text(sub.join(' | '));

		$('#pCertNo').text(row.certificateNo || '-');
		$('#pVoucherNo').text(row.voucherNo || '-');
		$('#pCustId').text(row.customerId || '-');
		$('#pCustName').text(row.customerName || '-');
		$('#pBranch').text(row.branchName || '-');
		$('#pIssueDate').text(row.issueDate || '-');
		$('#pShares').text(row.noOfShares || '0');
		$('#pFaceVal').text(fmt2(row.faceValue || 10));
		$('#pAmount').text('Rs. ' + fmt2(row.shareAmount || 0));
		$('#pDnoRange').text(row.dnoRange || 'Pending DNO');
		$('#pFromSource').text(row.fromSource || '-');

		if (row.photo) {
			var src = row.photo.indexOf('data:') === 0 ? row.photo : ('uploads/photos/' + row.photo);
			$('#pPhoto').attr('src', src).on('error', function () {
				$(this).attr('src', 'dist/img/avatar5.png');
			});
		} else {
			$('#pPhoto').attr('src', 'dist/img/avatar5.png');
		}
		$('#certPrintModal').modal('show');
	}

	function printCertificateWindow() {
		var content = $('#certPrintableArea').html();
		var win = window.open('', '_blank', 'width=900,height=650');
		if (!win) {
			window.print();
			return;
		}
		win.document.write('<html><head><title>Share Certificate</title>' +
			'<link rel="stylesheet" href="bower_components/bootstrap/dist/css/bootstrap.min.css">' +
			'</head><body style="padding:20px;">' + content + '</body></html>');
		win.document.close();
		win.focus();
		setTimeout(function () { win.print(); }, 350);
	}

	$(document).ready(function () {
		loadDropdowns();
		loadCertificates();

		$('#btnSearchCert, #certBranch, #certCustomer').on('click change', function (e) {
			if ($(this).is('#btnSearchCert')) e.preventDefault();
			loadCertificates();
		});

		$('#btnResetCert').on('click', function () {
			$('#certBranch, #certCustomer').val('ALL');
			$('#certNoFilter, #certSearch, #certFromDate, #certToDate').val('');
			loadCertificates();
		});

		$('#certTableBody').on('click', '.btn-view-cert', function () {
			var idx = parseInt($(this).data('idx'), 10);
			openCertificateModal(certsCache[idx]);
		});

		$('#btnPrintCertNow').on('click', printCertificateWindow);
	});
})(window, jQuery);
