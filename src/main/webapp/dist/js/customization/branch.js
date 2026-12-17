

/* Save Data */

$(document).ready(function() {


	$.ajax({
		url: "api/customization/getAllBankAccount",   // 👈 your API URL
		type: "GET",
		dataType: "json",
		success: function(response) {

			// If your response is like: response.data = []
			let bankList = response.data;

			$("#bankId").empty();
			$("#bankId").append('<option value="">-- Select Bank ID --</option>');

			$.each(bankList, function(index, bank) {
				$("#bankId").append(
					'<option value="' + bank.bankId + '">' + bank.bankId + '</option>'
				);
			});
		},
		error: function() {
			alert("Failed to load Bank IDs");
		}
	});



	const today = new Date().toISOString().split('T')[0];
	$('#branchOpeningDate').val(today);

	$("#branchTable").hide();
	$("#updateBtn").hide();

	/* Validation */

	$("#saveBtn").click(function() {



		let isValid = true;

		$('#vbankId').text('');
		$('#vbranchcode').text('');
		$('#vbranchName').text('');
		$('#vaddress').text('');
		$('#vactype').text('');
		$('#vacopendate').text('');
		$('#vstatus').text('');
		$('#vpin').text('');
		$('#vstate').text('');
		$('#vcontactperson').text('');
		$('#vcontactno').text('');
		$('#vifsccode').text('');
		$('#vbalance').text('');


		// Fetch input values
		var bankId = $('#bankId').val().trim();
		var code = $('#code').val().trim();
		var branchName = $('#branchName').val().trim();
		var address = $('#address').val().trim();
		var branchAccountType = $('#branchAccountType').val();
		var branchOpeningDate = $('#branchOpeningDate').val().trim();
		var status = $('#status').val();
		var pin = $('#pin').val().trim();
		var state = $('#state').val();
		var contactPerson = $('#contactPerson').val().trim();
		var contactNo = $('#contactNo').val().trim();
		var ifscCode = $('#ifscCode').val().trim();
		var balance = $('#balance').val().trim();



		if (bankId === "") {
			$('#vbankId').text('*please select bank Id');
			$('#bankId').focus();
			isValid = false;
		} 
		if (code === "") {
			$('#vbranchcode').text('* Branch code is required');
			$('#code').focus();
			isValid = false;
		} else if (!/^[A-Za-z0-9]{1,10}$/.test(code)) {
			$('#vbranchcode').text('* Invalid branch code');
			$('#code').focus();
			isValid = false;
		}

		if (branchName === "") {
			$('#vbranchName').text('* Branch name is required');
			$('#branchName').focus();
			isValid = false;
		}

		if (address === "") {
			$('#vaddress').text('* Address is required');
			$('#address').focus();
			isValid = false;
		}
		if (branchAccountType === "") {
			$('#vactype').text('* Please select account type');
			$('#branchAccountType').focus();
			isValid = false;
		}
		if (branchOpeningDate === "") {
			$('#vacopendate').text('* Please select opening date');
			$('#branchOpeningDate').focus();
			isValid = false;
		}
		if (status === "") {
			$('#vstatus').text('* Please select status');
			$('#status').focus();
			isValid = false;
		}
		if (pin === "") {
			$('#vpin').text('* Pin code is required');
			$('#pin').focus();
			isValid = false;
		} else if (!/^[0-9]{6}$/.test(pin)) {
			$('#vpin').text('* Enter valid 6-digit PIN');
			$('#pin').focus();
			isValid = false;
		}

		if (state === "") {
			$('#vstate').text('* Please select state');
			$('#state').focus();
			isValid = false;
		}
		if (contactPerson === "") {
			$('#vcontactperson').text('* Contact person is required');
			$('#contactPerson').focus();
			isValid = false;
		}
		if (contactNo === "") {
			$('#vcontactno').text('* Contact no Is requierd');
			$('#contactNo').focus();
			isValid = false;
		} else if (!/^[6-9][0-9]{9}$/.test(contactNo)) {
			$('#vcontactno').text('* Enter valid mobile number');
			$('#contactNo').focus();
			isValid = false;
		}
		/*if (ifscCode === "") {
			$('#vifsccode').text('* please enter IFSC code');
			$('#ifscCode').focus();
			isValid = false;
		} else if (!/^[A-Z]{4}0[A-Z0-9]{6}$/.test(ifscCode)) {
			$('#vifsccode').text('* Invalid IFSC code');
			$('#ifscCode').focus();
			isValid = false;
		}*/
		// 💰 Opening Balance
		if (balance === "") {
			$('#vbalance').text('* Opening balance is required');
			isValid = false;
		} else if (isNaN(balance) || Number(balance) < 0) {
			$('#vbalance').text('* Enter valid opening balance');
			isValid = false;
		}


		// ❗ Stop if validation fails
		if (!isValid) {
			return;
		}

		// 🔹 Create JSON object manually (NO FORM SUBMIT)
		let branchData = {
			bankId: $("#bankId").val(),
			bankName: $("#bankName").val().trim(),
			bankAccoununtNo: $("#accountNo").val().trim(),
			branchCode: $("#code").val().trim(),
			branchName: $("#branchName").val().trim(),
			address: $("#address").val().trim(),
			branchAccountType: $("#branchAccountType").val(),
			branchOpeningDate: $("#branchOpeningDate").val(),
			status: $("#status").val(),
			pin: $("#pin").val(),
			state: $("#state").val(),
			contactPerson: $("#contactPerson").val(),
			contactNo: $("#contactNo").val(),
			ifscCode: $("#ifscCode").val(),
			balance: $("#balance").val() || 0
		};
		console.log("Sending Data:", branchData);
		// 🔹 AJAX CALL
		$.ajax({
			url: "api/customization/saveAllBranchMaster",
			type: "POST",
			contentType: "application/json",
			data: JSON.stringify(branchData),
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
				alert("Please Check all the Fields properly");
			}
		});
	});

	
	$.ajax({
		url: "api/customization/getAllBranchMaster",
		type: "GET",
		success: function(response) {

			console.log("Branch API Response 👉", response);

			let tbody = $("#branchTableBody");
			tbody.empty();

			if (response.status === "OK") {

				$.each(response.data, function(index, branch) {

					let row = `
	                       <tr>
	                           <td>${index + 1}</td>
	                           <td>${(branch.branchCode || '').toUpperCase()}</td>
	                           <td>${(branch.branchName || '').toUpperCase()}</td>
	                           <td>${(branch.address || '').toUpperCase()}</td>
	                           <td>${(branch.branchAccountType || '').toUpperCase()}</td>
	                           <td>${branch.branchOpeningDate || ''}</td>
	                           <td>${(branch.status || '').toUpperCase()}</td>
	                           <td>${(branch.pin || '').toUpperCase()}</td>
	                           <td>${(branch.state || '').toUpperCase()}</td>
	                           <td>${(branch.contactPerson || '').toUpperCase()}</td>
	                           <td>${branch.contactNo || ''}</td>
							   <td>${(branch.ifscCode || '').toUpperCase()}</td>
							   <td>${branch.balance || ''}</td>
	                           <td>
	                               <button type="button" class="btn btn-sm btn-primary"
	                                   onclick="editData(${branch.id})">
	                                   <i class="fa fa-edit"></i>
	                               </button>
	                           </td>
	                           <td>
	                               <button type="button" class="btn btn-sm btn-danger"
	                                   onclick="deleteBranch(${branch.id})">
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


$("#bankId").change(function() {
	let bankId = $("#bankId").val();
	loadBankData(bankId);
});
$("#bankId").change(function() {
	let bankId = $("#bankId").val();

	if (bankId) {
		loadBankData(bankId);
	}
});



//Bank Name And AccountNo Fetch
function loadBankData(bankId) {

	let bankData = {
		bankId: bankId
	};

	$.ajax({
		url: "api/customization/getBankAccountByBankId",
		type: "POST",
		contentType: "application/json",   // ✅ IMPORTANT
		data: JSON.stringify(bankData),    // ✅ JSON BODY
		success: function(response) {

			if (response.status === "OK") {
				let bank = response.data;

				$("#bankName").val(bank.bankName);
				$("#accountNo").val(bank.accountNo);
			} else {
				alert("Bank data not found");
			}
		},
		error: function(xhr) {
			console.log(xhr.responseText);
			alert("Server error");
		}
	});
}



/*Edit Data*/

function editData(id) {
	$("#updateBtn").show();
	$("#saveBtn").hide();
	$("#hideBtn").hide();
	$("#showBtn").hide();
	$.ajax({
		url: "api/customization/getBranchModuleById",
		type: "GET",
		data: { id: id },
		success: function(response) {
			if (response.status == "FOUND") {
				const branch = response.data;
				$("#branchId").val(branch.id);
				$("#bankId").val(branch.bankId);
				$("#bankName").val(branch.bankName);
				$("#accountNo").val(branch.bankAccoununtNo);
				$("#code").val(branch.branchCode);
				$("#branchName").val(branch.branchName);
				$("#address").val(branch.address);
				$("#branchAccountType").val(branch.branchAccountType);
				$("#branchOpeningDate").val(branch.branchOpeningDate);
				$("#status").val(branch.status);
				$("#pin").val(branch.pin);
				$("#state").val(branch.state);
				$("#contactPerson").val(branch.contactPerson);
				$("#contactNo").val(branch.contactNo);
				$("#ifscCode").val(branch.ifscCode);
				$("#balance").val(branch.balance);
			} else {
				alert("Branch not found: " + response.message);
			}
		},
		error: function(xhr) {
			alert("Request failed: " + xhr.responseText);
		}
	});
}


/* Update Data*/

function updateBranch() {

	let isValid = true;

	$('#vbranchcode').text('');
	$('#vbranchName').text('');
	$('#vaddress').text('');
	$('#vactype').text('');
	$('#vacopendate').text('');
	$('#vstatus').text('');
	$('#vpin').text('');
	$('#vstate').text('');
	$('#vcontactperson').text('');
	$('#vcontactno').text('');
	$('#vifsccode').text('');
	$('#vbalance').text('');


	// Fetch input values
	var code = $('#code').val().trim();
	var branchName = $('#branchName').val().trim();
	var address = $('#address').val().trim();
	var branchAccountType = $('#branchAccountType').val();
	var branchOpeningDate = $('#branchOpeningDate').val().trim();
	var status = $('#status').val();
	var pin = $('#pin').val().trim();
	var state = $('#state').val();
	var contactPerson = $('#contactPerson').val().trim();
	var contactNo = $('#contactNo').val().trim();
	var ifscCode = $('#ifscCode').val().trim();
	var balance = $('#balance').val().trim();



	if (code === "") {
		$('#vbranchcode').text('* Branch code is required');
		$('#code').focus();
		isValid = false;
	} else if (!/^[A-Za-z0-9]{1,10}$/.test(code)) {
		$('#vbranchcode').text('* Invalid branch code');
		$('#code').focus();
		isValid = false;
	}

	if (branchName === "") {
		$('#vbranchName').text('* Branch name is required');
		$('#branchName').focus();
		isValid = false;
	}

	if (address === "") {
		$('#vaddress').text('* Address is required');
		$('#address').focus();
		isValid = false;
	}
	if (branchAccountType === "") {
		$('#vactype').text('* Please select account type');
		$('#branchAccountType').focus();
		isValid = false;
	}
	if (branchOpeningDate === "") {
		$('#vacopendate').text('* Please select opening date');
		$('#branchOpeningDate').focus();
		isValid = false;
	}
	if (status === "") {
		$('#vstatus').text('* Please select status');
		$('#status').focus();
		isValid = false;
	}
	if (pin === "") {
		$('#vpin').text('* Pin code is required');
		$('#pin').focus();
		isValid = false;
	} else if (!/^[0-9]{6}$/.test(pin)) {
		$('#vpin').text('* Enter valid 6-digit PIN');
		$('#pin').focus();
		isValid = false;
	}

	if (state === "") {
		$('#vstate').text('* Please select state');
		$('#state').focus();
		isValid = false;
	}
	if (contactPerson === "") {
		$('#vcontactperson').text('* Contact person is required');
		$('#contactPerson').focus();
		isValid = false;
	}
	if (contactNo === "") {
		$('#vcontactno').text('* Contact no Is requierd');
		$('#contactNo').focus();
		isValid = false;
	} else if (!/^[6-9][0-9]{9}$/.test(contactNo)) {
		$('#vcontactno').text('* Enter valid mobile number');
		$('#contactNo').focus();
		isValid = false;
	}
	if (ifscCode === "") {
		$('#vifsccode').text('* please enter IFSC code');
		$('#ifscCode').focus();
		isValid = false;
	} else if (!/^[A-Z]{4}0[A-Z0-9]{6}$/.test(ifscCode)) {
		$('#vifsccode').text('* Invalid IFSC code');
		$('#ifscCode').focus();
		isValid = false;
	}
	// 💰 Opening Balance
	if (balance === "") {
		$('#vbalance').text('* Opening balance is required');
		isValid = false;
	} else if (isNaN(balance) || Number(balance) < 0) {
		$('#vbalance').text('* Enter valid opening balance');
		isValid = false;
	}


	// ❗ Stop if validation fails
	if (!isValid) {
		return;
	}

	// 🔹 Fetch values from form
	let branchData = {
		id: $("#branchId").val(),
		branchCode: $("#code").val().trim(),
		branchName: $("#branchName").val().trim(),
		address: $("#address").val().trim(),
		branchAccountType: $("#branchAccountType").val(),
		branchOpeningDate: $("#branchOpeningDate").val(),
		status: $("#status").val(),
		pin: $("#pin").val(),
		state: $("#state").val(),
		contactPerson: $("#contactPerson").val(),
		contactNo: $("#contactNo").val(),
		ifscCode: $("#ifscCode").val(),
		balance: $("#balance").val() || 0
	};

	console.log("Updating Branch Data:", branchData); // 🔹 debug

	// 🔹 AJAX call
	$.ajax({
		url: "api/customization/updateBranchMaster",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(branchData),
		success: function(response) {
			console.log(response); // 🔹 debug
			if (response.status === "OK") {
				alert(response.message);
				location.reload();
			} else {
				alert("Update failed");
			}
		},
		error: function(xhr) {
			console.error(xhr.responseText); // 🔹 check server error
			alert("Error while updating branch");
		}
	});
}

/* Delete Data */

function deleteBranch(id) {
	if (confirm("Are you sure you want to delete this branch?")) {
		$.ajax({
			url: "api/customization/deleteBranchModuleById",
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
				alert("Failed to delete branch.");
				console.error("Error:", error);
			}
		});
	}
}

function showBtnFunc() {
	$("#branchTable").show();
	$("#hideBtn").show();
	$("#showBtn").hide();
}

function hideBtnFunc() {
	$("#branchTable").hide();
	$("#hideBtn").hide();
	$("#showBtn").show();

}
