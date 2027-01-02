var fyDatesManuallyChanged = false;

function setDefaultFinancialDates() {
	const now = new Date();
	const currentYear = now.getMonth() >= 3 ? now.getFullYear() : now.getFullYear() - 1;
	$('#fDate').val(currentYear + '-04-01');
	$('#tDate').val((currentYear + 1) + '-03-31');
}

function validateFinancialYearForm() {
	$('#chkfyname').text('');
	$('#chkdatefrom').text('');
	$('#chkdateto').text('');

	var fyName = $('#fyName').val().trim();
	var dateFrom = $('#fDate').val().trim();
	var dateTo = $('#tDate').val().trim();

	let isValid = true;
	let startYear = null;
	let endYear = null;

	// FY Name validation: YYYY-YYYY with exact 1-year gap (e.g., 2021-2022, 2022-2023)
	if (fyName === '') {
		$('#chkfyname').text('* This field is required');
		isValid = false;
	} else {
		const fyPattern = /^[0-9]{4}-[0-9]{4}$/;
		if (!fyPattern.test(fyName)) {
			$('#chkfyname').text('* Format should be YYYY-YYYY (e.g., 2021-2022)');
			isValid = false;
		} else {
			const parts = fyName.split('-');
			startYear = parseInt(parts[0], 10);
			endYear = parseInt(parts[1], 10);
			if (endYear - startYear !== 1) {
				$('#chkfyname').text('* Financial year must have a 1-year gap (e.g., 2021-2022, 2022-2023)');
				isValid = false;
			}
		}
	}

	if (dateFrom === '') {
		$('#chkdatefrom').text('* Required');
		isValid = false;
	}

	if (dateTo === '') {
		$('#chkdateto').text('* Required');
		isValid = false;
	}

	if (dateFrom !== '' && dateTo !== '') {
		const fromDate = new Date(dateFrom + 'T00:00:00');
		const toDate = new Date(dateTo + 'T00:00:00');
		const fromYear = fromDate.getFullYear();
		const toYear = toDate.getFullYear();
		const diffDays = Math.round((toDate - fromDate) / (1000 * 60 * 60 * 24));

		if (toDate <= fromDate) {
			$('#chkdateto').text('* To Date must be after From Date');
			isValid = false;
		} else if (toYear - fromYear !== 1) {
			$('#chkdateto').text('* From Date and To Date must have a 1-year gap (e.g., 2021-04-01 to 2022-03-31)');
			isValid = false;
		} else if (diffDays > 366) {
			$('#chkdateto').text('* Financial year date range cannot exceed 1 year');
			isValid = false;
		} else if (startYear !== null && endYear !== null && endYear - startYear === 1 && (fromYear !== startYear || toYear !== endYear)) {
			$('#chkdateto').text('* Date years must match Financial Year (' + startYear + '-' + endYear + ')');
			isValid = false;
		}
	}

	return isValid;
}

$(document).ready(function() {

	setDefaultFinancialDates();

	$('#fDate, #tDate').on('change', function() {
		fyDatesManuallyChanged = true;
		if ($('#fyName').val().trim() !== '') {
			validateFinancialYearForm();
		}
	});

	$('#fyName').on('input blur', function() {
		const fyVal = $(this).val().trim();
		const match = /^([0-9]{4})-([0-9]{4})$/.exec(fyVal);
		if (match) {
			const sYear = parseInt(match[1], 10);
			const eYear = parseInt(match[2], 10);
			if (eYear - sYear === 1 && !$('#id').val().trim() && !fyDatesManuallyChanged) {
				$('#fDate').val(sYear + '-04-01');
				$('#tDate').val(eYear + '-03-31');
			}
		}
		if (fyVal !== '' || $('#chkfyname').text() !== '') {
			validateFinancialYearForm();
		}
	});

	$("#addBtn").click(function() {

		if (!validateFinancialYearForm()) return;

		var fyName = $('#fyName').val().trim();
		var dateFrom = $('#fDate').val().trim();
		var dateTo = $('#tDate').val().trim();

		// SAME object for SAVE & UPDATE
		const financialData = {
			fyName: fyName,
			fDate: dateFrom,
			tDate: dateTo
		};

		$.ajax({
			url: "api/customization/saveAndUpdateAllFinancialYear",
			type: "POST",
			contentType: "application/json",
			data: JSON.stringify(financialData),
			success: function(response) {

				if (response.status === "CREATED") {
					alert("Financial Year Saved Successfully");
				}
				else if (response.status === "OK") {
					alert("Financial Year Updated Successfully");
				}
				else {
					alert(response.message || "Operation Failed");
				}

				location.reload();
			},
			error: function(xhr) {
				console.error(xhr.responseText);
				let msg = "Server error occurred";
				if (xhr.responseJSON && xhr.responseJSON.message) {
					msg = xhr.responseJSON.message;
				}
				alert(msg);
			}
		});
	});



	loadFinancialYearTable();
});

function parseFyPartYear(fyName, index) {
	if (!fyName) return Number.MIN_SAFE_INTEGER;
	const parts = String(fyName).trim().split('-');
	if (parts.length <= index) return Number.MIN_SAFE_INTEGER;
	const parsed = parseInt(parts[index].trim(), 10);
	return isNaN(parsed) ? Number.MIN_SAFE_INTEGER : parsed;
}

function loadFinancialYearTable() {
	$.ajax({
		type: "GET",
		url: "api/customization/getAllFinancialYearDetails",
		contentType: "application/json",
		cache: false,
		success: function(response) {
			let data = Array.isArray(response && response.data) ? response.data.slice() : [];

			// Sort descending by FY start year, then end year, then ID (e.g., 2023-2024, 2022-2023, 2021-2022)
			data.sort((a, b) => {
				const aStart = parseFyPartYear(a && a.fyName, 0);
				const bStart = parseFyPartYear(b && b.fyName, 0);
				if (bStart !== aStart) return bStart - aStart;

				const aEnd = parseFyPartYear(a && a.fyName, 1);
				const bEnd = parseFyPartYear(b && b.fyName, 1);
				if (bEnd !== aEnd) return bEnd - aEnd;

				return (b && b.id ? b.id : 0) - (a && a.id ? a.id : 0);
			});

			let tableBody = $(".datatable tbody");
			tableBody.empty();

			data.forEach((item, index) => {
				let row = `<tr>
		                    <td>${index + 1}</td>
		                    <td>${item.fyName || ''}</td>
		                    <td>${item.fDate || ''}</td>
		                    <td>${item.tDate || ''}</td>
		                    <td>
		                        <button type="button" style="background: none;" class="iconbutton" onclick="viewData(${item.id})" title="View">
		                            <i class="fa-solid fa-pen-to-square text-success"></i>
		                        </button>
								<button type="button" class="iconbutton" onclick="deleteData(${item.id})" title="Delete">
									<i class="fa-solid fa-trash text-light"></i>
								</button>
		                    </td>
		                </tr>`;
				tableBody.append(row);
			});
		},
		error: function() {
			alert("Error while calling the API.");
		}
	});
}



$("#updateBtn").click(function() {

	if (!validateFinancialYearForm()) return;

	let rawId = $("#id").val().trim();
	let financialData = {
		id: rawId ? Number(rawId) : null,
		fyName: $("#fyName").val().trim(),
		fDate: $("#fDate").val().trim(),
		tDate: $("#tDate").val().trim()
	};
	$.ajax({
		url: "api/customization/saveAndUpdateAllFinancialYear",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(financialData),
		success: function(response) {
			if (response.status === "OK") {
				alert("Financial Year Updated Successfully");
				location.reload();
			} else {
				alert(response.message);
			}
		},
		error: function(xhr) {
			let msg = "Update failed";
			if (xhr.responseJSON && xhr.responseJSON.message) {
				msg = xhr.responseJSON.message;
			}
			alert(msg);
		}
	});
});

function viewData(id) {
	$("#addBtn").hide();
	$("#updateBtn").show();
	$('#chkfyname').text('');
	$('#chkdatefrom').text('');
	$('#chkdateto').text('');
	fyDatesManuallyChanged = true;

	$.ajax({
		url: "api/customization/getFinancialYearById",
		type: "GET",
		data: { id: id },
		success: function(response) {
			if (response.status == "FOUND") {
				const branch = response.data;
				$("#id").val(branch.id);
				$("#fyName").val(branch.fyName);
				$("#fDate").val(branch.fDate);
				$("#tDate").val(branch.tDate);
			} else {
				alert("Financial Year not found: " + response.message);
			}
		},
		error: function(xhr) {
			alert("Request failed: " + xhr.responseText);
		}
	});
}

function deleteData(id) {
	if (confirm("Are you sure you want to delete this financial year?")) {
		$.ajax({
			url: "api/customization/deleteFinancialYearById",
			type: "POST",
			data: { id: id },
			success: function(response) {
				if (response.status == "OK") {
					alert(response.message);
					location.reload();
				} else {
					alert("Delete failed: " + response.message);
				}
			},
			error: function(xhr, status, error) {
				alert("Failed to delete financial Year.");
				console.error("Error:", error);
			}
		});
	}

}