$(document).ready(function() {

	$("#saveTalukaBtn").click(function() {

		let isValid = true;

		$('#vstate').text('');
		$('#vdistrict ').text('');
		$('#vtaluka').text('');

		var state = $('#state').val().trim();
		var district = $('#district').val().trim();
		var taluka = $('#taluka').val().trim();

		if (state === "") {
			$('#vstate').text('*state is required');
			$('#state').focus();
			isValid = false;
		}

		if (district === "") {
			$('#vdistrict').text('*District  is required');
			$('#district').focus();
			isValid = false;
		}
		if (taluka === "") {
			$('#vtaluka').text('* taluka is required');
			$('#taluka').focus();
			isValid = false;
		}

		// ❗ Stop if validation fails
		if (!isValid) {
			return;
		}

		let talukaData = {
			state: $("#state").val(),
			district: $("#district").val(),
			taluka: $("#taluka").val()
		};

		console.log("Sending Data:", talukaData);

		$.ajax({
			url: "api/customization/saveAllNewTaluka",
			type: "POST",
			contentType: "application/json",
			data: JSON.stringify(talukaData),
			success: function(response) {
				if (response.status === "CREATED") {
					alert(response.message);
					location.reload();
				} else {
					alert("Something went wrong");
				}
			},
			error: function(xhr) {
				console.error(xhr.responseText);
				alert("Error while saving Taluka");
			}
		});
	});


	$.ajax({
		url: "api/customization/getAllTaluka",
		type: "GET",
		success: function(response) {

			let tbody = $("#tableBody");
			tbody.empty();

			if (response.status === "OK") {

				$.each(response.data, function(index, taluka) {
					let row = `
					   <tr>
					     <td>${index + 1}</td>
					     <td>${(taluka.state || '').toUpperCase()}</td>
					     <td>${(taluka.district || '').toUpperCase()}</td>
					     <td>${(taluka.taluka || '').toUpperCase()}</td>
					     <td>
					         <button type="button" class="btn btn-sm btn-primary"
					               onclick="editData(${taluka.id})">
					               <i class="fa fa-edit"></i>
					         </button>
					     </td>
					     <td>
					     	<button type="button" class="btn btn-sm btn-danger"
					             onclick="deleteBranch(${taluka.id})">
					             <i class="fa fa-trash"></i>
					        </button>
					      </td>
					     </tr>
					  `;
					tbody.append(row);

				});

			} else {
				tbody.append(`
				      <tr>
				        <td colspan="10" class="text-center text-danger">
				                 No branch records found
				         </td>
				      </tr>
				`);
			}
		},
		error: function(xhr) {
			console.error(xhr);
			alert("Failed to load branch data");
		}
	});



});