function formatMoney(val) {
	const num = parseFloat(val);
	if (isNaN(num)) return "0.00";
	return num.toLocaleString("en-IN", { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

function escapeHtml(text) {
	if (text === null || text === undefined) return "";
	return String(text)
		.replace(/&/g, "&amp;")
		.replace(/</g, "&lt;")
		.replace(/>/g, "&gt;")
		.replace(/"/g, "&quot;")
		.replace(/'/g, "&#39;");
}

function validateBankForm() {
	let isValid = true;

	$('#vbankName').text('');
	$('#vaccountNo').text('');
	$('#vifscCode').text('');
	$('#vmobileNo').text('');
	$('#vaddress').text('');
	$('#vopeningDate').text('');
	$('#vopeningBalance').text('');
	$('#vcurrentBalance').text('');

	let bankName = $("#bankName").val().trim();
	let accountNo = $("#accountNo").val().trim();
	let ifscCode = $("#ifscCode").val().trim().toUpperCase();
	let mobileNo = $("#mobileNo").val().trim();
	let address = $("#address").val().trim();
	let openingDate = $("#openingDate").val().trim();
	let openingBalance = $("#openingBalance").val().trim();
	let currentBalance = $("#currentBalance").val().trim();

	if (bankName === "") {
		$('#vbankName').text('* Bank name is required');
		isValid = false;
	}

	if (accountNo === "") {
		$('#vaccountNo').text('* Account number is required');
		isValid = false;
	} else if (!/^[0-9]{9,18}$/.test(accountNo)) {
		$('#vaccountNo').text('* Account no must be 9-18 digits');
		isValid = false;
	}

	if (ifscCode !== "" && !/^[A-Z]{4}0[A-Z0-9]{6}$/.test(ifscCode)) {
		$('#vifscCode').text('* Invalid IFSC (e.g. HDFC0001234)');
		isValid = false;
	}

	if (mobileNo === "") {
		$('#vmobileNo').text('* Mobile number is required');
		isValid = false;
	} else if (!/^[6-9][0-9]{9}$/.test(mobileNo)) {
		$('#vmobileNo').text('* Enter valid 10 digit mobile no');
		isValid = false;
	}

	if (address === "") {
		$('#vaddress').text('* Address is required');
		isValid = false;
	} else if (address.length < 3) {
		$('#vaddress').text('* Address too short');
		isValid = false;
	}

	if (openingDate === "") {
		$("#vopeningDate").text("* Opening date is required");
		isValid = false;
	}

	if (openingBalance === "") {
		$('#vopeningBalance').text('* Opening balance is required');
		isValid = false;
	} else if (isNaN(openingBalance) || Number(openingBalance) < 0) {
		$('#vopeningBalance').text('* Enter valid opening balance');
		isValid = false;
	}

	if (currentBalance !== "" && (isNaN(currentBalance) || Number(currentBalance) < 0)) {
		$('#vcurrentBalance').text('* Enter valid current balance');
		isValid = false;
	}

	return isValid;
}

function buildBankPayload(isUpdate) {
	let openingBalance = $("#openingBalance").val().trim() || "0";
	let currentBalance = $("#currentBalance").val().trim();
	if (currentBalance === "") {
		currentBalance = openingBalance;
	}
	let payload = {
		bankId: $("#bankId").val().trim() || null,
		bankName: $("#bankName").val().trim().toUpperCase(),
		accountNo: $("#accountNo").val().trim(),
		ifscCode: $("#ifscCode").val().trim().toUpperCase(),
		branchName: $("#branchName").val().trim().toUpperCase(),
		mobileNo: $("#mobileNo").val().trim(),
		address: $("#address").val().trim().toUpperCase(),
		openingDate: $("#openingDate").val(),
		openingBalance: openingBalance,
		currentBalance: currentBalance
	};
	if (isUpdate && $("#id").val().trim() !== "") {
		payload.id = Number($("#id").val().trim());
	}
	return payload;
}

function loadAllBanks() {
	$.ajax({
		url: "api/customization/getAllBankAccount",
		type: "GET",
		cache: false,
		success: function(response) {
			let tbody = $("#bankTableBody");
			tbody.empty();

			let list = (response && response.data) ? response.data : [];
			let totalOpening = 0;
			let totalCurrent = 0;

			if ((response.status === "FOUND" || response.status === "OK") && list.length > 0) {
				$.each(list, function(index, bank) {
					let openAmt = parseFloat(bank.openingBalance || 0) || 0;
					let curAmt = parseFloat((bank.currentBalance !== null && bank.currentBalance !== undefined && bank.currentBalance !== "") ? bank.currentBalance : bank.openingBalance || 0) || 0;
					totalOpening += openAmt;
					totalCurrent += curAmt;

					let row = `
						<tr>
							<td class="text-center">${index + 1}</td>
							<td>${escapeHtml(bank.bankId || '')}</td>
							<td>${escapeHtml(bank.bankName || '')}</td>
							<td>${escapeHtml(bank.accountNo || '')}</td>
							<td>${escapeHtml(bank.ifscCode || '-')}</td>
							<td>${escapeHtml(bank.branchName || '-')}</td>
							<td>${escapeHtml(bank.mobileNo || '')}</td>
							<td>${escapeHtml(bank.address || '')}</td>
							<td>${escapeHtml(bank.openingDate || '')}</td>
							<td class="text-right">${formatMoney(openAmt)}</td>
							<td class="text-right" style="font-weight:700; color:#0f4e59;">${formatMoney(curAmt)}</td>
							<td class="text-center">
								<button type="button" class="btn btn-sm btn-primary" onclick="editBank(${bank.id})">
									<i class="fa fa-edit"></i>
								</button>
							</td>
							<td class="text-center">
								<button type="button" class="btn btn-sm btn-danger" onclick="deleteBank(${bank.id})">
									<i class="fa fa-trash"></i>
								</button>
							</td>
						</tr>`;
					tbody.append(row);
				});
			} else {
				tbody.append(`
					<tr>
						<td colspan="13" class="text-center text-danger">
							No bank accounts found
						</td>
					</tr>
				`);
			}

			$("#totalBankCount").text(list.length);
			$("#totalOpeningBalance").text("Rs. " + formatMoney(totalOpening));
			$("#totalCurrentBalance").text("Rs. " + formatMoney(totalCurrent));
			$("#footerTotalOpening").text(formatMoney(totalOpening));
			$("#footerTotalCurrent").text(formatMoney(totalCurrent));
		},
		error: function(xhr) {
			console.error(xhr.responseText);
			alert("Error while fetching bank list");
		}
	});
}

$(document).ready(function() {
	const today = new Date().toISOString().split('T')[0];
	$('#openingDate').val(today);

	// Auto-sync Current Balance with Opening Balance in Add mode
	$("#openingBalance").on("input", function() {
		if (!$("#id").val().trim()) {
			$("#currentBalance").val($(this).val());
		}
	});

	loadAllBanks();

	$("#saveBank").click(function() {
		if (!validateBankForm()) {
			return;
		}

		let btn = $(this);
		if (btn.prop("disabled")) return;
		btn.prop("disabled", true);

		let bankData = buildBankPayload(false);

		$.ajax({
			url: "api/customization/saveAndUpdateAllBankModule",
			type: "POST",
			contentType: "application/json",
			data: JSON.stringify(bankData),
			success: function(response) {
				if (response.status === "CREATED") {
					let generatedId = (response.data && response.data.bankId) ? response.data.bankId : bankData.bankId;
					alert(response.message + "\nYour Bank ID Generated - " + generatedId);
					location.reload();
				} else {
					alert(response.message || "Bank Data Save failed");
				}
			},
			error: function(xhr) {
				console.error(xhr.responseText);
				let msg = "Error while saving bank";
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

function editBank(id) {
	$("#updateB").show();
	$("#cancelEditB").show();
	$("#saveBank").hide();

	$.ajax({
		url: "api/customization/getBankAccountById",
		type: "GET",
		cache: false,
		data: { id: id },
		success: function(response) {
			if (response.status == "OK" && response.data) {
				const bank = response.data;
				$("#id").val(bank.id);
				$("#bankId").val(bank.bankId || '');
				$("#bankName").val(bank.bankName || '');
				$("#accountNo").val(bank.accountNo || '');
				$("#ifscCode").val(bank.ifscCode || '');
				$("#branchName").val(bank.branchName || '');
				$("#mobileNo").val(bank.mobileNo || '');
				$("#address").val(bank.address || '');
				$("#openingDate").val(bank.openingDate || '');
				$("#openingBalance").val(bank.openingBalance || '0.00');
				$("#currentBalance").val(bank.currentBalance || bank.openingBalance || '0.00');
				window.scrollTo({ top: 0, behavior: 'smooth' });
			}
		},
		error: function() {
			alert("Unable to load bank details for editing");
		}
	});
}

function cancelEditBank() {
	$("#id").val('');
	$("#bankId").val($("#defaultNextBankId").val());
	$("#bankName, #accountNo, #ifscCode, #branchName, #mobileNo, #address, #openingBalance, #currentBalance").val('');
	const today = new Date().toISOString().split('T')[0];
	$("#openingDate").val(today);
	$('#vbankName, #vaccountNo, #vifscCode, #vmobileNo, #vaddress, #vopeningDate, #vopeningBalance, #vcurrentBalance').text('');
	$("#updateB").hide();
	$("#cancelEditB").hide();
	$("#saveBank").show();
}

function updateBank() {
	if (!validateBankForm()) {
		return;
	}

	let btn = $("#updateB");
	if (btn.prop("disabled")) return;
	btn.prop("disabled", true);

	let bankData = buildBankPayload(true);

	$.ajax({
		url: "api/customization/saveAndUpdateAllBankModule",
		type: "POST",
		contentType: "application/json",
		data: JSON.stringify(bankData),
		success: function(response) {
			if (response.status === "OK") {
				alert(response.message);
				location.reload();
			} else {
				alert(response.message || "Bank Data Update failed");
			}
		},
		error: function(xhr) {
			console.error(xhr.responseText);
			let msg = "Error while updating bank";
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

function deleteBank(id) {
	if (confirm("Are you sure you want to delete this Bank Account?")) {
		$.ajax({
			url: "api/customization/deleteBankAccountById",
			type: "POST",
			data: { id: id },
			success: function(response) {
				if (response.status == "OK") {
					alert(response.message);
					location.reload();
				} else {
					alert("Bank Data Delete failed");
				}
			},
			error: function(xhr) {
				console.error(xhr.responseText);
				alert("Failed to delete Bank Account.");
			}
		});
	}
}

function showBank() {
	$("#hideshowtable").show();
	$("#hideB").show();
	$("#showB").hide();
}

function hideBank() {
	$("#hideshowtable").hide();
	$("#hideB").hide();
	$("#showB").show();
}
