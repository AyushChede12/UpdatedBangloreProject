(function (window, $) {
	'use strict';

	var lastRows = [];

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
		setTimeout(function () { $box.fadeOut(450); }, 5000);
	}

	function loadBranches() {
		$.get('/api/shares/bootstrap', function (res) {
			var list = (res && res.data && res.data.branches) ? res.data.branches : [];
			var $br = $('#branchName');
			$br.empty().append('<option value="ALL">All Branches</option>');
			$.each(list, function (_, b) {
				$br.append('<option value="' + escapeHtml(b.branchName) + '">' + escapeHtml(b.branchName) + '</option>');
			});
		});
	}

	function loadDnoTable() {
		var params = {};
		var br = $('#branchName').val();
		if (br && br !== 'ALL') params.branchName = br;
		if ($('#fDate').val()) params.fromDate = $('#fDate').val();
		if ($('#tDate').val()) params.toDate = $('#tDate').val();
		if ($.trim($('#memberName').val())) params.memberName = $.trim($('#memberName').val());
		if ($.trim($('#memberNo').val())) params.memberNo = $.trim($('#memberNo').val());
		if ($.trim($('#clientNo').val())) params.clientNo = $.trim($('#clientNo').val());

		$.get('/api/shares/dno-report', params, function (res) {
			var d = (res && res.data) ? res.data : {};
			var rows = d.rows || [];
			lastRows = rows;

			$('#kpiDnoCount').text(d.totalRecords || 0);
			$('#kpiDnoAssigned').text(d.totalDnoAssignedShares || 0);
			$('#kpiDnoMissing').text(d.missingDnoCount || 0);
			$('#kpiNextDno').text(d.nextStartDno || 1);

			var $tbody = $('#table1');
			$tbody.empty();
			if (!rows.length) {
				$tbody.append('<tr><td colspan="12" class="text-center text-muted">No DNO records found.</td></tr>');
				return;
			}
			$.each(rows, function (idx, r) {
				var stBadge = r.hasDno
					? '<span class="label label-success">ASSIGNED</span>'
					: '<span class="label label-warning">PENDING DNO</span>';
				$tbody.append(
					'<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td>' + escapeHtml(r.memberName) + '</td>' +
					'<td>' + escapeHtml(r.branchName || '-') + '</td>' +
					'<td>' + escapeHtml(r.doj || '-') + '</td>' +
					'<td><strong>' + escapeHtml(r.dnoRange) + '</strong></td>' +
					'<td>' + escapeHtml(r.certificateNo || '-') + '</td>' +
					'<td><strong>' + escapeHtml(r.noOfShare) + '</strong></td>' +
					'<td>' + fmt2(r.faceValue || 10) + '</td>' +
					'<td class="text-success"><strong>' + fmt2(r.shareBalance) + '</strong></td>' +
					'<td>' + escapeHtml(r.paymode || '-') + '</td>' +
					'<td>' + escapeHtml(r.clientNo || r.memberNo || '-') + '</td>' +
					'<td>' + stBadge + '</td>' +
					'</tr>'
				);
			});
		});
	}

	window.getMemberShareDataInTable = loadDnoTable;

	function generateMissingDnos() {
		var br = $('#branchName').val();
		var url = '/api/shares/generate-dno' + (br && br !== 'ALL' ? ('?branchName=' + encodeURIComponent(br)) : '');
		$('#btnGenerateMissingDno').prop('disabled', true);
		$.post(url, function (res) {
			$('#btnGenerateMissingDno').prop('disabled', false);
			notify((res && res.message) || 'DNO generation completed.', false);
			loadDnoTable();
		}).fail(function () {
			$('#btnGenerateMissingDno').prop('disabled', false);
			notify('Failed to generate DNOs.', true);
		});
	}

	function exportDnoCsv() {
		if (!lastRows.length) {
			notify('No DNO records to export.', true);
			return;
		}
		var headers = ['S/N', 'Member Name', 'Branch', 'DOJ', 'DNO Range', 'Certificate No', 'Shares', 'Face Value', 'Balance', 'Paymode', 'Client/Member No', 'Status'];
		var lines = [headers.join(',')];
		$.each(lastRows, function (idx, r) {
			var vals = [idx + 1, r.memberName, r.branchName, r.doj, r.dnoRange, r.certificateNo, r.noOfShare, r.faceValue, r.shareBalance, r.paymode, r.clientNo || r.memberNo, r.hasDno ? 'ASSIGNED' : 'PENDING'];
			lines.push(vals.map(function (v) {
				return '"' + String(v === null || v === undefined ? '' : v).replace(/"/g, '""') + '"';
			}).join(','));
		});
		var blob = new Blob([lines.join('\n')], { type: 'text/csv;charset=utf-8;' });
		var link = document.createElement('a');
		link.href = URL.createObjectURL(blob);
		link.download = 'Share_DNO_Register_' + new Date().toISOString().slice(0, 10) + '.csv';
		document.body.appendChild(link);
		link.click();
		document.body.removeChild(link);
		notify('DNO Register exported to CSV.', false);
	}

	$(document).ready(function () {
		loadBranches();
		loadDnoTable();

		$('#btnSearchDno, #branchName').on('click change', loadDnoTable);
		$('#btnResetDno').on('click', function () {
			$('#branchName').val('ALL');
			$('#fDate, #tDate, #memberName, #memberNo, #clientNo').val('');
			loadDnoTable();
		});
		$('#btnGenerateMissingDno').on('click', generateMissingDnos);
		$('#btnExportDnoCsv').on('click', exportDnoCsv);
	});
})(window, jQuery);
