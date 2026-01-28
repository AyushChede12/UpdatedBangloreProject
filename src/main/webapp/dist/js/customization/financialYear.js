$(document).ready(function() {

	const today = new Date().toISOString().split('T')[0];
	$('#fDate').val(today);
	$('#tDate').val(today);

	$("#addBtn").click(function() {

		$('#chkfyname').text('');
		$('#chkdatefrom').text('');
		$('#chkdateto').text('');

		var id = $("#id").val();   // 👈 IMPORTANT
		var fyName = $('#fyName').val().trim();
		var dateFrom = $('#fDate').val().trim();
		var dateTo = $('#tDate').val().trim();

		let isValid = true;

		// FY validation
		if (fyName === '') {
			$('#chkfyname').text('* This field is required');
			isValid = false;
		} else {
			const fyPattern = /^[0-9]{4}-[0-9]{4}$/;
			if (!fyPattern.test(fyName)) {
				$('#chkfyname').text('* Format should be 2023-2024');
				isValid = false;
			} else {
				let parts = fyName.split("-");
				if (parseInt(parts[1]) - parseInt(parts[0]) !== 1) {
					$('#chkfyname').text('* Financial year must be consecutive');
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

		if (dateFrom && dateTo && new Date(dateFrom) > new Date(dateTo)) {
			$('#chkdateto').text('* Date To must be after Date From');
			isValid = false;
		}

		if (!isValid) return;

		// 👇 SAME object for SAVE & UPDATE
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
				alert("Server error occurred");
			}
		});
	});



	$.ajax({
		type: "GET",
		url: "api/customization/getAllFinancialYearDetails",
		contentType: "application/json",
		success: function(response) {
			console.log("Full Response from API:", response);

			let data = response.data;

			// Sort by first year numerically (DESCENDING)
			data.sort((a, b) => {
				if (!a.fyName || !b.fyName) return 0;

				const aYear = parseInt(a.fyName.split('-')[0]);
				const bYear = parseInt(b.fyName.split('-')[0]);
				return bYear - aYear;
			});

			let tableBody = $(".datatable tbody");
			tableBody.empty();

			data.forEach((item, index) => {
				let row = `<tr>
		                    <td>${index + 1}</td>
		                    <td>${item.fyName}</td>
		                    <td>${item.fDate}</td>
		                    <td>${item.tDate}</td>
		                    <td>
		                        <button type="button" style="background: none;" class="iconbutton" onclick="viewData(${item.id})" title="View">
		                            <i class="fa-solid fa-pen-to-square text-success"></i>
		                        </button>
		                    </td>
							<td>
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
});



$("#updateBtn").click(function() {
	
	
	let financialData = {

		id: $("#id").val().trim(),
		fyName: $("#fyName").val().trim(),
		fDate: $("#fDate").val().trim(),
		tDate: $("#tDate").val().trim()
	}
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
		error: function() {
			alert("Update failed");
		}
	});
});

function viewData(id) {
	$("#addBtn").hide();
	$("#updateBtn").show();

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