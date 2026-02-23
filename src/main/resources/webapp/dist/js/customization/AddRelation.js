//Save Relation
function addRelation() {

	let isValid = true;

	$('#vrelation').text('');

	var relationName = $('#relationName').val().trim();

	if (relationName === "") {
		$('#vrelation').text('*relation is required');
		$('#relationName').focus();
		isValid = false;
	}

	if (!isValid) {
		return;
	}

	let relationData = {
		relationName: $("#relationName").val(),
	};

	console.log("Sending Data:", relationData);

	$.ajax({
		url: "api/customization/addRelation",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(relationData),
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
			alert("Error while saving Relation");
		}
	});
}


//Show All Relation in table
$.ajax({
	url: "api/customization/getAllRelation",
	type: "GET",
	success: function(response) {

		let tbody = $("#RelationTable");
		tbody.empty();

		if (response.status === "OK") {

			$.each(response.data, function(index, relation) {
				let row = `
					   <tr>
					     <td>${index + 1}</td>
					     <td>${(relation.relationName || '').toUpperCase()}</td>
					     <td>
					         <button type="button" class="btn btn-sm btn-primary"
					               onclick="editRelation(${relation.id})">
					               <i class="fa fa-edit"></i>
					         </button>
					     </td>
					     <td>
					     	<button type="button" class="btn btn-sm btn-danger"
					             onclick="deleteRelation(${relation.id})">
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
				                 No Relation records found
				         </td>
				      </tr>
				`);
		}
	},
	error: function(xhr) {
		console.error(xhr);
		alert("Failed to load Relation data");
	}
});



//Edit Relation
function editRelation(id) {
	$("#saveRelation").hide();
	$("#updateRelations").show();

	$.ajax({
		url: "api/customization/getByIdRelation",
		type: "POST",
		data: { id: id },
		success: function(response) {
			if (response.status == "OK") {
				$("#id").val(response.data.id);
				$("#relationName").val(response.data.relationName);
			} else {
				alert("Relation Not Found: " + response.message)
			}
		},
		error: function(xhr) {
			alert("Request failed: " + xhr.responseText);
		}
	});
}


//Update Relation
function updateRelation() {

	let isValid = true;

	$('#vrelation').text('');

	var relationName = $('#relationName').val().trim();

	if (relationName === "") {
		$('#vrelation').text('*relation is required');
		$('#relationName').focus();
		isValid = false;
	}

	if (!isValid) {
		return;
	}

	let relationData = {
		id: $("#id").val(),
		relationName: $("#relationName").val()
	};
	console.log("Updating Data:", relationData);
	$.ajax({
		url: "api/customization/updateRelation",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(relationData),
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
			alert("Error while updating Relation");
		}
	});
}


//DeleteRelation
function deleteRelation(id) {
	if (confirm("Are you sure you want to delete this relation?")) {
		$.ajax({
			url: "api/customization/deleteRelation",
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
				alert("Failed to delete Relation.");
				console.error("Error:", error);
			}
		});
	}
}




