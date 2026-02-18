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
					               onclick="editTaluka(${taluka.id})">
					               <i class="fa fa-edit"></i>
					         </button>
					     </td>
					     <td>
					     	<button type="button" class="btn btn-sm btn-danger"
					             onclick="deleteTaluka(${taluka.id})">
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
				                 No Taluka records found
				         </td>
				      </tr>
				`);
			}
		},
		error: function(xhr) {
			console.error(xhr);
			alert("Failed to load Taluka data");
		}
	});
});


function editTaluka(id) {
	$("#saveTalukaBtn").hide();
	$("#updateData").show();

	$.ajax({
		url: "api/customization/getNewTalukaById",
		type: "POST",
		data: { id: id },
		success: function(response) {
			if (response.status == "OK") {
				$("#id").val(response.data.id);
				$("#state").val(response.data.state);
				$("#district").val(response.data.district);
				$("#taluka").val(response.data.taluka);
			} else {
				alert("Taluka Not Found: " + response.message)
			}
		},
		error: function(xhr) {
			alert("Request failed: " + xhr.responseText);
		}
	});
}


function updateTaluka() {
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
		id: $("#id").val(),
		state: $("#state").val(),
		district: $("#district").val(),
		taluka: $("#taluka").val()
	};
	console.log("Updating Data:", talukaData);
	$.ajax({
		url: "api/customization/updateNewTaluka",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(talukaData),
		success: function(response) {
			if (response.status === "OK") {
				alert(response.message);
				location.reload();
			} else {
				alert("Update failed");
			}
		},
		error: function(xhr) {
			console.error(xhr.responseText);
			alert("Error while updating Taluka");
		}
	});
}


function deleteTaluka(id) {
	if (confirm("Are you sure you want to delete this taluka?")) {
		$.ajax({
			url: "api/customization/deleteTaluka",
			type: "POST",
			data: { id: id },
			success: function(response) {
				if (response.status == "OK") {
					alert(response.message);
					location.reload();
				} else {
					alert("delete Failed: " + response.message);
				}
			},
			error: function(error) {
				alert("Failed to delete taluka.");
				console.error("Error:", error);
			}
		});
	}
}
