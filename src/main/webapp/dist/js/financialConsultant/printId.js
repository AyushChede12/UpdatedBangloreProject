/*table load*/


function loadConsultantTable() {

	$.ajax({
		url: "/api/financial/getAllConsultants",
		type: "GET",
		success: function(response) {

			if (response.status === "OK") {
				let rows = "";
				let consultants = response.data;


				for (let i = 0; i < consultants.length; i++) {
					let c = consultants[i];
					rows += `<tr>
				                    <td>${i + 1}</td>
				                    <td>${c.financialCode || ''}</td>
				                    <td>${c.financialName || ''}</td>
				                    
				                    <td>${c.contactNo || ''}</td>
				                    <td>${c.branchName || ''}</td>
				                    <td>${c.address || ''}</td>
				                    <td>${c.district || ''}</td>
				                    <td>${c.state || ''}</td>
				                    <td>${c.pinCode || ''}</td>
				                    <td>${c.profession || ''}</td>
				                   
				                    <td>${c.financialStatus ? "Active" : "Inactive"}</td>
									<td>
									<button class="iconbutton generateBtn" data-code="${c.financialCode}" title="Generate">
										<i class="fa-solid fa-id-card text-success"></i></button>
									</td>
						


				                </tr>`;
				}

				$("#tableBodyAdvisor").html(rows);
			}
			else {
				alert("Data not found ");
			}


		}
	});
}



$(document).ready(
	function() {
		loadConsultantTable();
	});


function ShowDetails() {

	var code = $("#advisorSearchbyCode").val();

	if (code == "") {
		alert("Please Enter Financial Code");
		return;
	}

	$.ajax({
		url: "/api/financial/getByFinancialCode",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify({
			financialCode: code
		}),

		success: function(response) {

			var data = response.data;
			var row = "";

			if (data != null) {

				row += "<tr>";
				row += "<td>1</td>";
				row += "<td>" + data.financialCode + "</td>";
				row += "<td>" + data.financialName + "</td>";
				row += "<td>" + data.contactNo + "</td>";
				row += "<td>" + data.branchName + "</td>";
				row += "<td>" + data.address + "</td>";
				row += "<td>" + data.district + "</td>";
				row += "<td>" + data.state + "</td>";
				row += "<td>" + data.pinCode + "</td>";
				row += "<td>" + data.profession + "</td>";
				row += "<td>" + (data.financialStatus ? "Active" : "Inactive") + "</td>";
				

			} else {

				row += "<tr>";
				row += "<td colspan='16' style='text-align:center;'>Data Not Found</td>";
				row += "</tr>";
			}

			$("#tableBodyAdvisor").html(row);
		}

	});

}





$("#advisorSearchbyCode").keydown(function(e) {

	if (e.key === "Enter") {
		e.preventDefault();
		ShowDetails();
	}

});





