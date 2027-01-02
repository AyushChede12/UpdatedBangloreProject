

var bankMapById = {};

function escapeHtml(text) {
	if (text === null || text === undefined) return "";
	return String(text)
		.replace(/&/g, "&amp;")
		.replace(/</g, "&lt;")
		.replace(/>/g, "&gt;")
		.replace(/"/g, "&quot;")
		.replace(/'/g, "&#39;");
}

function formatMoney(val) {
	const num = parseFloat(val);
	if (isNaN(num)) return "0.00";
	return num.toLocaleString("en-IN", { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

function validateBranchForm() {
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

	var bankId = ($('#bankId').val() || '').trim();
	var code = ($('#code').val() || '').trim();
	var branchName = ($('#branchName').val() || '').trim();
	var address = ($('#address').val() || '').trim();
	var branchAccountType = $('#branchAccountType').val();
	var branchOpeningDate = ($('#branchOpeningDate').val() || '').trim();
	var status = $('#status').val();
	var pin = ($('#pin').val() || '').trim();
	var state = $('#state').val();
	var contactPerson = ($('#contactPerson').val() || '').trim();
	var contactNo = ($('#contactNo').val() || '').trim();
	var ifscCode = ($('#ifscCode').val() || '').trim().toUpperCase();
	var balance = ($('#balance').val() || '').trim();

	if (bankId === "") {
		$('#vbankId').text('* Please select Bank ID');
		$('#bankId').focus();
		isValid = false;
	}
	if (code === "") {
		$('#vbranchcode').text('* Branch code is required');
		if (isValid) $('#code').focus();
		isValid = false;
	} else if (!/^[A-Za-z0-9]{1,10}$/.test(code)) {
		$('#vbranchcode').text('* Branch code must be 1-10 alphanumeric characters');
		if (isValid) $('#code').focus();
		isValid = false;
	}

	if (branchName === "") {
		$('#vbranchName').text('* Branch name is required');
		if (isValid) $('#branchName').focus();
		isValid = false;
	}

	if (address === "") {
		$('#vaddress').text('* Address is required');
		if (isValid) $('#address').focus();
		isValid = false;
	}
	if (!branchAccountType) {
		$('#vactype').text('* Please select account type');
		if (isValid) $('#branchAccountType').focus();
		isValid = false;
	}
	if (branchOpeningDate === "") {
		$('#vacopendate').text('* Please select opening date');
		if (isValid) $('#branchOpeningDate').focus();
		isValid = false;
	}
	if (!status) {
		$('#vstatus').text('* Please select status');
		if (isValid) $('#status').focus();
		isValid = false;
	}
	if (pin === "") {
		$('#vpin').text('* Pin code is required');
		if (isValid) $('#pin').focus();
		isValid = false;
	} else if (!/^[0-9]{6}$/.test(pin)) {
		$('#vpin').text('* Enter valid 6-digit PIN');
		if (isValid) $('#pin').focus();
		isValid = false;
	}

	if (!state) {
		$('#vstate').text('* Please select state');
		if (isValid) $('#state').focus();
		isValid = false;
	}
	if (contactPerson === "") {
		$('#vcontactperson').text('* Contact person is required');
		if (isValid) $('#contactPerson').focus();
		isValid = false;
	}
	if (contactNo === "") {
		$('#vcontactno').text('* Contact no is required');
		if (isValid) $('#contactNo').focus();
		isValid = false;
	} else if (!/^[6-9][0-9]{9}$/.test(contactNo)) {
		$('#vcontactno').text('* Enter valid 10-digit mobile number');
		if (isValid) $('#contactNo').focus();
		isValid = false;
	}
	if (ifscCode !== "" && !/^[A-Z]{4}0[A-Z0-9]{6}$/.test(ifscCode)) {
		$('#vifsccode').text('* Invalid IFSC code (e.g. HDFC0001234)');
		if (isValid) $('#ifscCode').focus();
		isValid = false;
	}
	if (balance === "") {
		$('#vbalance').text('* Balance is required');
		if (isValid) $('#balance').focus();
		isValid = false;
	} else if (isNaN(balance) || Number(balance) < 0) {
		$('#vbalance').text('* Enter valid non-negative balance');
		if (isValid) $('#balance').focus();
		isValid = false;
	}

	return isValid;
}

function buildBranchPayload(isUpdate) {
	let payload = {
		bankId: ($("#bankId").val() || "").trim(),
		bankName: ($("#bankName").val() || "").trim(),
		bankAccoununtNo: ($("#accountNo").val() || "").trim(),
		branchCode: ($("#code").val() || "").trim().toUpperCase(),
		branchName: ($("#branchName").val() || "").trim().toUpperCase(),
		address: ($("#address").val() || "").trim().toUpperCase(),
		branchAccountType: $("#branchAccountType").val(),
		branchOpeningDate: $("#branchOpeningDate").val(),
		status: $("#status").val(),
		pin: ($("#pin").val() || "").trim(),
		state: $("#state").val(),
		contactPerson: ($("#contactPerson").val() || "").trim().toUpperCase(),
		contactNo: ($("#contactNo").val() || "").trim(),
		ifscCode: ($("#ifscCode").val() || "").trim().toUpperCase(),
		balance: ($("#balance").val() || "0").trim()
	};
	if (isUpdate && $("#branchId").val().trim() !== "") {
		payload.id = Number($("#branchId").val().trim());
	}
	return payload;
}

function loadBankDropdown() {
	$.ajax({
		url: "api/customization/getAllBankAccount",
		type: "GET",
		cache: false,
		dataType: "json",
		success: function(response) {
			let bankList = (response && response.data) ? response.data : [];
			bankMapById = {};

			$("#bankId").empty();
			$("#bankId").append('<option value="">-- Select Bank ID --</option>');

			$.each(bankList, function(index, bank) {
				if (bank && bank.bankId) {
					bankMapById[bank.bankId] = bank;
					let curBal = bank.currentBalance || bank.openingBalance || "0.00";
					$("#bankId").append(
						'<option value="' + escapeHtml(bank.bankId) + '">' +
						escapeHtml(bank.bankId + " - " + (bank.bankName || "") + " (A/C: " + (bank.accountNo || "") + " | Bal: Rs. " + formatMoney(curBal) + ")") +
						'</option>'
					);
				}
			});
		},
		error: function() {
			alert("Failed to load Bank IDs");
		}
	});
}

function loadAllBranches() {
	$.ajax({
		url: "api/customization/getAllBranchMaster",
		type: "GET",
		cache: false,
		success: function(response) {
			let tbody = $("#branchTableBody");
			tbody.empty();

			let list = (response && response.data) ? response.data : [];
			if (response.status === "OK" && list.length > 0) {
				$.each(list, function(index, branch) {
					let linkedBal = branch.bankCurrentBalance || "0.00";
					let row = `
						<tr>
							<td class="text-center">${index + 1}</td>
							<td>${escapeHtml((branch.bankId || '').toUpperCase())}</td>
							<td>${escapeHtml((branch.bankName || '').toUpperCase())}</td>
							<td>${escapeHtml(branch.bankAccoununtNo || '')}</td>
							<td class="text-right" style="font-weight:700; color:#0f4e59;">${formatMoney(linkedBal)}</td>
							<td>${escapeHtml((branch.branchCode || '').toUpperCase())}</td>
							<td>${escapeHtml((branch.branchName || '').toUpperCase())}</td>
							<td>${escapeHtml((branch.address || '').toUpperCase())}</td>
							<td>${escapeHtml((branch.branchAccountType || '').toUpperCase())}</td>
							<td>${escapeHtml(branch.branchOpeningDate || '')}</td>
							<td>${escapeHtml((branch.status || '').toUpperCase())}</td>
							<td>${escapeHtml((branch.pin || '').toUpperCase())}</td>
							<td>${escapeHtml((branch.state || '').toUpperCase())}</td>
							<td>${escapeHtml((branch.contactPerson || '').toUpperCase())}</td>
							<td>${escapeHtml(branch.contactNo || '')}</td>
							<td>${escapeHtml((branch.ifscCode || '').toUpperCase())}</td>
							<td class="text-right">${formatMoney(branch.balance || 0)}</td>
							<td class="text-center">
								<button type="button" class="btn btn-sm btn-primary" onclick="editData(${branch.id})">
									<i class="fa fa-edit"></i>
								</button>
							</td>
							<td class="text-center">
								<button type="button" class="btn btn-sm btn-danger" onclick="deleteBranch(${branch.id})">
									<i class="fa fa-trash"></i>
								</button>
							</td>
						</tr>`;
					tbody.append(row);
				});
			} else {
				tbody.append(`
					<tr>
						<td colspan="19" class="text-center text-danger">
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
}

$(document).ready(function() {
	const today = new Date().toISOString().split('T')[0];
	$('#branchOpeningDate').val(today);

	loadBankDropdown();
	loadAllBranches();

	$("#bankId").off("change").on("change", function() {
		let bankId = ($(this).val() || "").trim();
		if (!bankId) {
			$("#bankName").val('');
			$("#accountNo").val('');
			$("#bankCurrentBalance").val('');
			return;
		}
		loadBankData(bankId, false);
	});

	$("#saveBtn").click(function() {
		if (!validateBranchForm()) {
			return;
		}

		let btn = $(this);
		if (btn.prop("disabled")) return;
		btn.prop("disabled", true);

		let branchData = buildBranchPayload(false);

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
					alert(response.message || "Something went wrong");
				}
			},
			error: function(xhr) {
				console.error(xhr.responseText);
				let msg = "Please check all fields properly";
				if (xhr.responseJSON && xhr.responseJSON.message) {
					msg = xhr.responseJSON.message;
				}
				alert(msg);
			},
			complete: function() {
				btn.prop("disabled", false);
			}
		});
	});
});

function loadBankData(bankId, preserveIfsc) {
	let bankData = { bankId: bankId };

	$.ajax({
		url: "api/customization/getBankAccountByBankId",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(bankData),
		success: function(response) {
			if (response.status === "OK" && response.data) {
				let bank = response.data;
				let curBal = bank.currentBalance || bank.openingBalance || "0.00";
				$("#bankName").val(bank.bankName || '');
				$("#accountNo").val(bank.accountNo || '');
				$("#bankCurrentBalance").val("Rs. " + formatMoney(curBal));
				if (!preserveIfsc && bank.ifscCode) {
					$("#ifscCode").val(bank.ifscCode);
				}
			} else {
				$("#bankName").val('');
				$("#accountNo").val('');
				$("#bankCurrentBalance").val('');
				alert("Bank data not found");
			}
		},
		error: function(xhr) {
			console.log(xhr.responseText);
			alert("Unable to fetch bank details");
		}
	});
}

function editData(id) {
	$("#updateBtn").show();
	$("#cancelBtn").show();
	$("#saveBtn").hide();

	$.ajax({
		url: "api/customization/getBranchModuleById",
		type: "GET",
		cache: false,
		data: { id: id },
		success: function(response) {
			if (response.status == "FOUND" && response.data) {
				const branch = response.data;
				$("#branchId").val(branch.id);
				$("#bankId").val(branch.bankId || '');
				$("#bankName").val(branch.bankName || '');
				$("#accountNo").val(branch.bankAccoununtNo || '');
				$("#bankCurrentBalance").val(branch.bankCurrentBalance ? ("Rs. " + formatMoney(branch.bankCurrentBalance)) : "");
				$("#code").val(branch.branchCode || '');
				$("#branchName").val(branch.branchName || '');
				$("#address").val(branch.address || '');
				$("#branchAccountType").val(branch.branchAccountType || '');
				$("#branchOpeningDate").val(branch.branchOpeningDate || '');
				$("#status").val(branch.status || '');
				$("#pin").val(branch.pin || '');
				$("#state").val(branch.state || '');
				$("#contactPerson").val(branch.contactPerson || '');
				$("#contactNo").val(branch.contactNo || '');
				$("#ifscCode").val(branch.ifscCode || '');
				$("#balance").val(branch.balance || '0');
				if (branch.bankId) {
					loadBankData(branch.bankId, true);
				}
				window.scrollTo({ top: 0, behavior: 'smooth' });
			} else {
				alert("Branch not found: " + response.message);
			}
		},
		error: function(xhr) {
			alert("Request failed: " + xhr.responseText);
		}
	});
}

function cancelEditBranch() {
	$("#branchId").val('');
	$("#bankId").val('');
	$("#bankName, #accountNo, #bankCurrentBalance, #code, #branchName, #address, #pin, #contactPerson, #contactNo, #ifscCode, #balance").val('');
	$("#branchAccountType, #status, #state").val('');
	const today = new Date().toISOString().split('T')[0];
	$("#branchOpeningDate").val(today);
	$('#vbankId, #vbranchcode, #vbranchName, #vaddress, #vactype, #vacopendate, #vstatus, #vpin, #vstate, #vcontactperson, #vcontactno, #vifsccode, #vbalance').text('');
	$("#updateBtn").hide();
	$("#cancelBtn").hide();
	$("#saveBtn").show();
}

function updateBranch() {
	if (!validateBranchForm()) {
		return;
	}

	let btn = $("#updateBtn");
	if (btn.prop("disabled")) return;
	btn.prop("disabled", true);

	let branchData = buildBranchPayload(true);

	$.ajax({
		url: "api/customization/updateBranchMaster",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(branchData),
		success: function(response) {
			if (response.status === "OK") {
				alert(response.message);
				location.reload();
			} else {
				alert(response.message || "Update failed");
			}
		},
		error: function(xhr) {
			console.error(xhr.responseText);
			let msg = "Error while updating branch";
			if (xhr.responseJSON && xhr.responseJSON.message) {
				msg = xhr.responseJSON.message;
			}
			alert(msg);
		},
		complete: function() {
			btn.prop("disabled", false);
		}
	});
}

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
