function addCategory() {

	let isValid = true;

	$('#vcategory').text('');
	$('#vcast').text('');

	var categoryName = $('#categoryName').val().trim();
	var castName = $('#castName').val().trim();

	if (categoryName === "") {
		$('#vcategory').text('*category is required');
		$('#categoryName').focus();
		isValid = false;
	}
	if (castName === "") {
		$('#vcast').text('*cast is required');
		$('#castName').focus();
		isValid = false;
	}

	if (!isValid) {
		return;
	}

	let categoryData = {
		categoryName: $("#categoryName").val(),
		castName: $("#castName").val(),
	};

	console.log("Sending Data:", categoryData);

	$.ajax({
		url: "api/customization/addCategory",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(categoryData),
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
			alert("Error while saving category");
		}
	});
}


$.ajax({
	url: "api/customization/getAllCategory",
	type: "GET",
	success: function(response) {

		let tbody = $("#categoryTable");
		tbody.empty();

		if (response.status === "OK") {

			$.each(response.data, function(index, category) {
				let row = `
					   <tr>
					     <td>${index + 1}</td>
					     <td>${(category.categoryName || '').toUpperCase()}</td>
					     <td>${(category.castName || '').toUpperCase()}</td>
					     <td>
					         <button type="button" class="btn btn-sm btn-primary"
					               onclick="editCategory(${category.id})">
					               <i class="fa fa-edit"></i>
					         </button>
					     </td>
					     <td>
					     	<button type="button" class="btn btn-sm btn-danger"
					             onclick="deleteCategory(${category.id})">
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
				                 No category records found
				         </td>
				      </tr>
				`);
		}
	},
	error: function(xhr) {
		console.error(xhr);
		alert("Failed to load category data");
	}
});

//Edit Relation
function editCategory(id) {
	$("#saveCategory").hide();
	$("#updatecate").show();

	$.ajax({
		url: "api/customization/getByIdCategory",
		type: "POST",
		data: { id: id },
		success: function(response) {
			if (response.status == "OK") {
				$("#id").val(response.data.id);
				$("#categoryName").val(response.data.categoryName);
				$("#castName").val(response.data.castName);
			} else {
				alert("Category Not Found: " + response.message)
			}
		},
		error: function(xhr) {
			alert("Request failed: " + xhr.responseText);
		}
	});
}

function updateCategory() {

	let isValid = true;

	$('#vcategory').text('');
	$('#vcast').text('');

	var categoryName = $('#categoryName').val().trim();
	var castName = $('#castName').val().trim();

	if (categoryName === "") {
		$('#vcategory').text('*category is required');
		$('#categoryName').focus();
		isValid = false;
	}
	if (castName === "") {
		$('#vcast').text('*cast is required');
		$('#castName').focus();
		isValid = false;
	}

	if (!isValid) {
		return;
	}
	let categoryData = {
		id: $("#id").val(),
		categoryName: $("#categoryName").val(),
		castName: $("#castName").val()
	};
	console.log("Updating Data:", categoryData);
	$.ajax({
		url: "api/customization/updateCategory",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(categoryData),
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
			alert("Error while updating Category");
		}
	});
}

//DeleteCategory
function deleteCategory(id) {
	if (confirm("Are you sure you want to delete this Category?")) {
		$.ajax({
			url: "api/customization/deleteCategory",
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
				alert("Failed to delete Category.");
				console.error("Error:", error);
			}
		});
	}
}
