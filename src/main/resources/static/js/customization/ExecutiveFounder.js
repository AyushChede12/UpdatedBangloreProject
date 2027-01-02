var efBasePath = (typeof window.executiveContextPath !== "undefined" && window.executiveContextPath !== null)
	? window.executiveContextPath
	: "";

var EF_ALLOWED_IMAGE_EXTS = ["jpg", "jpeg", "png", "webp"];
var EF_ALLOWED_IMAGE_MIMES = ["image/jpeg", "image/jpg", "image/png", "image/webp"];
var EF_MAX_IMAGE_BYTES = 2 * 1024 * 1024; // 2 MB

function efEscapeHtml(val) {
	if (val === null || val === undefined) return "";
	return String(val)
		.replace(/&/g, "&amp;")
		.replace(/</g, "&lt;")
		.replace(/>/g, "&gt;")
		.replace(/"/g, "&quot;")
		.replace(/'/g, "&#39;");
}

function getDefaultUploadImageUrl() {
	return efBasePath + "/images/upload/upload.png";
}

function getSavedExecutiveImageUrl(type, fileName) {
	if (!fileName || String(fileName).trim() === "") {
		return getDefaultUploadImageUrl();
	}
	return efBasePath + "/api/customization/executiveFounderImage?type="
		+ encodeURIComponent(type)
		+ "&fileName=" + encodeURIComponent(fileName)
		+ "&t=" + new Date().getTime();
}

function setFieldError(errorId, message) {
	$("#" + errorId).text(message || "");
}

function clearAllExecutiveErrors() {
	$(".ef-err").text("");
}

function parseIsoDateLocal(dateStr) {
	if (!dateStr || !/^\d{4}-\d{2}-\d{2}$/.test(dateStr)) return null;
	var parts = dateStr.split("-");
	var y = parseInt(parts[0], 10);
	var m = parseInt(parts[1], 10) - 1;
	var d = parseInt(parts[2], 10);
	var dt = new Date(y, m, d);
	if (dt.getFullYear() !== y || dt.getMonth() !== m || dt.getDate() !== d) {
		return null;
	}
	return dt;
}

function getTodayDateLocal() {
	var now = new Date();
	return new Date(now.getFullYear(), now.getMonth(), now.getDate());
}

function calculateAgeYears(dobDate, refDate) {
	var age = refDate.getFullYear() - dobDate.getFullYear();
	var m = refDate.getMonth() - dobDate.getMonth();
	if (m < 0 || (m === 0 && refDate.getDate() < dobDate.getDate())) {
		age--;
	}
	return age;
}

function calculateShares() {
	var faceRaw = ($("#faceValue").val() || "").trim();
	var shareAmtRaw = ($("#shareAmount").val() || "").trim();
	var faceVal = parseFloat(faceRaw);
	var shareAmt = parseFloat(shareAmtRaw);

	if (!faceRaw || !shareAmtRaw || isNaN(faceVal) || isNaN(shareAmt) || faceVal <= 0 || shareAmt <= 0) {
		$("#noOfShare").val("");
		return;
	}

	var shares = shareAmt / faceVal;
	if (Math.abs(shares - Math.round(shares)) < 1e-9) {
		$("#noOfShare").val(String(Math.round(shares)));
	} else {
		$("#noOfShare").val(shares.toFixed(2));
	}
}

function calculate() {
	calculateShares();
}

function validateSelectedImageFile(file) {
	if (!file) {
		return { valid: false, message: "* Image file is required" };
	}

	var fileName = file.name || "";
	var dotIdx = fileName.lastIndexOf(".");
	var ext = dotIdx >= 0 ? fileName.substring(dotIdx + 1).toLowerCase() : "";
	if (EF_ALLOWED_IMAGE_EXTS.indexOf(ext) === -1) {
		return {
			valid: false,
			message: "* Only JPG, JPEG, PNG, or WEBP image files are allowed"
		};
	}

	var mime = (file.type || "").toLowerCase();
	if (mime && EF_ALLOWED_IMAGE_MIMES.indexOf(mime) === -1) {
		return {
			valid: false,
			message: "* Invalid image MIME type. Select JPG, PNG, or WEBP"
		};
	}

	if (file.size <= 0) {
		return { valid: false, message: "* Selected image file is empty" };
	}

	if (file.size > EF_MAX_IMAGE_BYTES) {
		return { valid: false, message: "* Image size must not exceed 2 MB" };
	}

	return { valid: true, message: "" };
}

function previewImage(input, previewId, errorId) {
	var resolvedErrorId = errorId || (previewId === "photo" ? "vphoto" : "vsignature");
	var statusId = previewId === "photo" ? "photoFileStatus" : "signatureFileStatus";
	var existingHiddenId = previewId === "photo" ? "existingPhotoName" : "existingSignatureName";
	var imageType = previewId === "photo" ? "photo" : "signature";

	setFieldError(resolvedErrorId, "");
	$("#" + statusId).text("");

	if (!input || !input.files || !input.files[0]) {
		return;
	}

	var file = input.files[0];
	var check = validateSelectedImageFile(file);
	if (!check.valid) {
		setFieldError(resolvedErrorId, check.message);
		input.value = "";
		var existingName = ($("#" + existingHiddenId).val() || "").trim();
		$("#" + previewId).attr("src", getSavedExecutiveImageUrl(imageType, existingName));
		alert(check.message.replace(/^\*\s*/, ""));
		return;
	}

	var sizeKb = Math.max(1, Math.round(file.size / 1024));
	$("#" + statusId).text("Selected: " + file.name + " (" + sizeKb + " KB)");

	var reader = new FileReader();
	reader.onload = function(e) {
		$("#" + previewId).attr("src", e.target.result);
	};
	reader.readAsDataURL(file);
}

function validateStep1() {
	var isValid = true;
	var firstInvalidSelector = null;

	function fail(selector, errorId, msg) {
		setFieldError(errorId, msg);
		if (isValid && selector) {
			firstInvalidSelector = selector;
		}
		isValid = false;
	}

	var step1Errors = [
		"vtype", "vbranchName", "vprefix", "vfullName", "vdob", "vfounderNo",
		"vappointmentDate", "vrelativeName", "vaddress", "vstate", "vdistrict",
		"vpin", "vaadharNo", "vpanNo", "vmobileNo", "vemailId", "vfaceValue",
		"vshareAmount", "vnoOfShare", "vphoto", "vsignature"
	];
	$.each(step1Errors, function(_, eid) {
		setFieldError(eid, "");
	});

	var typeVal = ($("#type").val() || "").trim();
	var branchName = ($("#branchName").val() || "").trim();
	var prefix = ($("#prefix").val() || "").trim();
	var fullName = ($("#fullName").val() || "").trim();
	var dobStr = ($("#dob").val() || "").trim();
	var founderNo = ($("#founderNo").val() || "").trim().toUpperCase();
	var appDateStr = ($("#appointmentDate").val() || "").trim();
	var relativeName = ($("#relativeName").val() || "").trim();
	var address = ($("#address").val() || "").trim();
	var state = ($("#state").val() || "").trim();
	var district = ($("#district").val() || "").trim();
	var pin = ($("#pin").val() || "").trim();
	var aadharNo = ($("#aadharNo").val() || "").trim();
	var panNo = ($("#panNo").val() || "").trim().toUpperCase();
	var mobileNo = ($("#mobileNo").val() || "").trim();
	var emailId = ($("#emailId").val() || "").trim();
	var faceValueStr = ($("#faceValue").val() || "").trim();
	var shareAmountStr = ($("#shareAmount").val() || "").trim();

	$("#panNo").val(panNo);
	$("#founderNo").val(founderNo);

	if (typeVal === "") {
		fail("#type", "vtype", "* Please select Type (Founder / CoFounder)");
	}
	if (branchName === "") {
		fail("#branchName", "vbranchName", "* Please select Branch Name");
	}
	if (prefix === "") {
		fail("#prefix", "vprefix", "* Please select Prefix");
	}

	var nameRegex = /^[A-Za-z][A-Za-z.\s]{1,99}$/;
	if (fullName === "") {
		fail("#fullName", "vfullName", "* Full Name is required");
	} else if (!nameRegex.test(fullName)) {
		fail("#fullName", "vfullName", "* Enter valid Full Name (letters and spaces only)");
	}

	var today = getTodayDateLocal();
	var dobDate = parseIsoDateLocal(dobStr);
	if (dobStr === "") {
		fail("#dob", "vdob", "* Date of Birth is required");
	} else if (!dobDate) {
		fail("#dob", "vdob", "* Enter a valid Date of Birth");
	} else if (dobDate >= today) {
		fail("#dob", "vdob", "* Date of Birth cannot be today or a future date");
	} else {
		var age = calculateAgeYears(dobDate, today);
		if (age < 18 || age > 120) {
			fail("#dob", "vdob", "* Executive/Founder must be between 18 and 120 years old");
		}
	}

	if (founderNo === "") {
		fail("#founderNo", "vfounderNo", "* Founder / DIN / Promoter No is required");
	} else if (!/^[A-Za-z0-9\/-]{3,20}$/.test(founderNo)) {
		fail("#founderNo", "vfounderNo", "* Enter valid Founder/DIN No (3-20 alphanumeric, - or /)");
	}

	var appDate = parseIsoDateLocal(appDateStr);
	if (appDateStr === "") {
		fail("#appointmentDate", "vappointmentDate", "* Appointment Date is required");
	} else if (!appDate) {
		fail("#appointmentDate", "vappointmentDate", "* Enter a valid Appointment Date");
	} else if (appDate > today) {
		fail("#appointmentDate", "vappointmentDate", "* Appointment Date cannot be in the future");
	} else if (dobDate && appDate <= dobDate) {
		fail("#appointmentDate", "vappointmentDate", "* Appointment Date must be after Date of Birth");
	} else if (dobDate && calculateAgeYears(dobDate, appDate) < 18) {
		fail("#appointmentDate", "vappointmentDate", "* Age at Appointment Date must be at least 18 years");
	}

	if (relativeName === "") {
		fail("#relativeName", "vrelativeName", "* Relative Name is required");
	} else if (!nameRegex.test(relativeName)) {
		fail("#relativeName", "vrelativeName", "* Enter valid Relative Name (letters and spaces only)");
	}

	if (address === "") {
		fail("#address", "vaddress", "* Address is required");
	} else if (address.length < 5) {
		fail("#address", "vaddress", "* Address must be at least 5 characters");
	}

	var regionRegex = /^[A-Za-z\s]{2,50}$/;
	if (state === "") {
		fail("#state", "vstate", "* State is required");
	} else if (!regionRegex.test(state)) {
		fail("#state", "vstate", "* Enter valid State name (letters only)");
	}

	if (district === "") {
		fail("#district", "vdistrict", "* District is required");
	} else if (!regionRegex.test(district)) {
		fail("#district", "vdistrict", "* Enter valid District name (letters only)");
	}

	if (pin === "") {
		fail("#pin", "vpin", "* PIN Code is required");
	} else if (!/^[1-9][0-9]{5}$/.test(pin)) {
		fail("#pin", "vpin", "* Enter valid 6-digit PIN Code");
	}

	if (aadharNo === "") {
		fail("#aadharNo", "vaadharNo", "* Aadhar No is required");
	} else if (!/^[2-9][0-9]{11}$/.test(aadharNo) || /^(\d)\1{11}$/.test(aadharNo)) {
		fail("#aadharNo", "vaadharNo", "* Enter valid 12-digit Aadhar No (starts with 2-9)");
	}

	if (panNo === "") {
		fail("#panNo", "vpanNo", "* PAN No is required");
	} else if (!/^[A-Z]{5}[0-9]{4}[A-Z]{1}$/.test(panNo)) {
		fail("#panNo", "vpanNo", "* Enter valid PAN No (e.g. ABCDE1234F)");
	}

	if (mobileNo === "") {
		fail("#mobileNo", "vmobileNo", "* Mobile No is required");
	} else if (!/^[6-9][0-9]{9}$/.test(mobileNo)) {
		fail("#mobileNo", "vmobileNo", "* Enter valid 10-digit Mobile No");
	}

	var emailRegex = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
	if (emailId === "") {
		fail("#emailId", "vemailId", "* Email ID is required");
	} else if (!emailRegex.test(emailId)) {
		fail("#emailId", "vemailId", "* Enter valid Email ID (e.g. name@domain.com)");
	}

	var faceValNum = parseFloat(faceValueStr);
	if (faceValueStr === "") {
		fail("#faceValue", "vfaceValue", "* Face Value is required");
	} else if (!/^\d+(\.\d{1,2})?$/.test(faceValueStr) || isNaN(faceValNum) || faceValNum <= 0) {
		fail("#faceValue", "vfaceValue", "* Enter valid positive Face Value");
	}

	var shareAmtNum = parseFloat(shareAmountStr);
	if (shareAmountStr === "") {
		fail("#shareAmount", "vshareAmount", "* Share Amount is required");
	} else if (!/^\d+(\.\d{1,2})?$/.test(shareAmountStr) || isNaN(shareAmtNum) || shareAmtNum <= 0) {
		fail("#shareAmount", "vshareAmount", "* Enter valid positive Share Amount");
	} else if (!isNaN(faceValNum) && faceValNum > 0 && shareAmtNum < faceValNum) {
		fail("#shareAmount", "vshareAmount", "* Share Amount cannot be less than Face Value");
	}

	calculateShares();
	var noOfShareNum = parseFloat(($("#noOfShare").val() || "").trim());
	if (isNaN(noOfShareNum) || noOfShareNum < 1) {
		fail("#shareAmount", "vnoOfShare", "* Number of Shares must be at least 1");
	}

	var existingPhoto = ($("#existingPhotoName").val() || "").trim();
	var photoInput = $("#photoImg")[0];
	var photoFile = (photoInput && photoInput.files && photoInput.files[0]) ? photoInput.files[0] : null;
	if (!photoFile && existingPhoto === "") {
		fail("#photo", "vphoto", "* Photo image is required");
	} else if (photoFile) {
		var pCheck = validateSelectedImageFile(photoFile);
		if (!pCheck.valid) {
			fail("#photo", "vphoto", pCheck.message);
		}
	}

	var existingSign = ($("#existingSignatureName").val() || "").trim();
	var signInput = $("#signatureImg")[0];
	var signFile = (signInput && signInput.files && signInput.files[0]) ? signInput.files[0] : null;
	if (!signFile && existingSign === "") {
		fail("#signature", "vsignature", "* Signature image is required");
	} else if (signFile) {
		var sCheck = validateSelectedImageFile(signFile);
		if (!sCheck.valid) {
			fail("#signature", "vsignature", sCheck.message);
		}
	}

	if (!isValid && firstInvalidSelector) {
		var $target = $(firstInvalidSelector);
		if ($target.is(":input")) {
			$target.focus();
		} else if ($target.length && $target[0].scrollIntoView) {
			$target[0].scrollIntoView({ behavior: "smooth", block: "center" });
		}
	}

	return isValid;
}

function validateStep2() {
	var isValid = true;
	var firstInvalidSelector = null;

	function fail(selector, errorId, msg) {
		setFieldError(errorId, msg);
		if (isValid && selector) {
			firstInvalidSelector = selector;
		}
		isValid = false;
	}

	var step2Errors = ["vpaymentMode", "vchequeNO", "vchequeDate", "vdeposite", "vreferenceNo"];
	$.each(step2Errors, function(_, eid) {
		setFieldError(eid, "");
	});

	var payMode = ($("#paymentMode").val() || "").trim();
	var chequeNo = ($("#chequeNO").val() || "").trim();
	var chequeDateStr = ($("#chequeDate").val() || "").trim();
	var deposite = ($("#deposite").val() || "").trim();
	var referenceNo = ($("#referenceNo").val() || "").trim();

	if (payMode === "") {
		fail("#paymentMode", "vpaymentMode", "* Please select Payment Mode");
	} else if (payMode === "Cheque") {
		if (chequeNo === "") {
			fail("#chequeNO", "vchequeNO", "* Cheque No is required");
		} else if (!/^[0-9]{6,10}$/.test(chequeNo)) {
			fail("#chequeNO", "vchequeNO", "* Cheque No must be 6 to 10 digits");
		}

		if (chequeDateStr === "") {
			fail("#chequeDate", "vchequeDate", "* Cheque Date is required");
		} else if (!parseIsoDateLocal(chequeDateStr)) {
			fail("#chequeDate", "vchequeDate", "* Enter a valid Cheque Date");
		}

		if (deposite === "") {
			fail("#deposite", "vdeposite", "* Deposit A/C is required");
		} else if (deposite.length < 3) {
			fail("#deposite", "vdeposite", "* Enter valid Deposit A/C");
		}
	} else if (payMode === "Online" || payMode === "NEFT") {
		if (deposite === "") {
			fail("#deposite", "vdeposite", "* Deposit A/C is required");
		} else if (deposite.length < 3) {
			fail("#deposite", "vdeposite", "* Enter valid Deposit A/C");
		}

		if (referenceNo === "") {
			fail("#referenceNo", "vreferenceNo", "* Reference No is required");
		} else if (!/^[A-Za-z0-9\/-]{4,35}$/.test(referenceNo)) {
			fail("#referenceNo", "vreferenceNo", "* Reference No must be 4-35 alphanumeric characters");
		}
	}

	if (!isValid && firstInvalidSelector) {
		$(firstInvalidSelector).focus();
	}

	return isValid;
}

function showStep1Section() {
	$("#paymentDetailsSection").hide();
	$("#executiveForm").show();
	$("#step2").removeClass("active").addClass("inactive");
	$("#step1").removeClass("completed").addClass("active");
}

function showStep2Section() {
	$("#executiveForm").hide();
	$("#paymentDetailsSection").show();
	$("#step1").removeClass("active").addClass("completed");
	$("#step2").removeClass("inactive").addClass("active");
}

function goToPaymentDetails() {
	if (!validateStep1()) {
		return;
	}
	showStep2Section();
}

function backToShareDetails() {
	showStep1Section();
}

function callthedepostnumber(paymode) {
	$("#chequeNoDiv").hide();
	$("#chequeDateDiv").hide();
	$("#depositDiv").hide();
	$("#referenceDiv").hide();

	setFieldError("vchequeNO", "");
	setFieldError("vchequeDate", "");
	setFieldError("vdeposite", "");
	setFieldError("vreferenceNo", "");

	if (paymode === "Cheque") {
		$("#chequeNoDiv").show();
		$("#chequeDateDiv").show();
		$("#depositDiv").show();
	} else if (paymode === "Online" || paymode === "NEFT") {
		$("#depositDiv").show();
		$("#referenceDiv").show();
	}
}

function loadBranchOptions(selectedBranch) {
	$.ajax({
		url: efBasePath + "/api/customization/getAllBranchMaster",
		type: "GET",
		dataType: "json",
		success: function(response) {
			var branches = (response && response.data) ? response.data : [];
			var currentVal = selectedBranch || $("#branchName").val() || "";
			$("#branchName").empty();
			$("#branchName").append('<option value="">-- SELECT BRANCH NAME --</option>');

			$.each(branches, function(_, branch) {
				if (branch && branch.branchName) {
					$("#branchName").append(
						'<option value="' + efEscapeHtml(branch.branchName) + '">'
						+ efEscapeHtml(branch.branchName)
						+ '</option>'
					);
				}
			});

			if (currentVal) {
				$("#branchName").val(currentVal);
			}
		},
		error: function() {
			setFieldError("vbranchName", "* Failed to load Branch Names");
		}
	});
}

function buildFormData() {
	var formData = new FormData();
	var idVal = ($("#id").val() || "").trim();
	if (idVal !== "") {
		formData.append("id", idVal);
	}

	formData.append("type", ($("#type").val() || "").trim());
	formData.append("branchName", ($("#branchName").val() || "").trim());
	formData.append("prefix", ($("#prefix").val() || "").trim());
	formData.append("fullName", ($("#fullName").val() || "").trim().toUpperCase());
	formData.append("dob", ($("#dob").val() || "").trim());
	formData.append("founderNo", ($("#founderNo").val() || "").trim().toUpperCase());
	formData.append("appointmentDate", ($("#appointmentDate").val() || "").trim());
	formData.append("relativeName", ($("#relativeName").val() || "").trim().toUpperCase());
	formData.append("address", ($("#address").val() || "").trim().toUpperCase());
	formData.append("state", ($("#state").val() || "").trim().toUpperCase());
	formData.append("district", ($("#district").val() || "").trim().toUpperCase());
	formData.append("pin", ($("#pin").val() || "").trim());
	formData.append("aadharNo", ($("#aadharNo").val() || "").trim());
	formData.append("panNo", ($("#panNo").val() || "").trim().toUpperCase());
	formData.append("mobileNo", ($("#mobileNo").val() || "").trim());
	formData.append("emailId", ($("#emailId").val() || "").trim().toLowerCase());
	formData.append("faceValue", ($("#faceValue").val() || "").trim());
	formData.append("shareAmount", ($("#shareAmount").val() || "").trim());
	formData.append("noOfShare", ($("#noOfShare").val() || "").trim());

	var payMode = ($("#paymentMode").val() || "").trim();
	formData.append("paymentMode", payMode);
	if (payMode === "Cheque") {
		formData.append("chequeNo", ($("#chequeNO").val() || "").trim());
		formData.append("chequeDate", ($("#chequeDate").val() || "").trim());
		formData.append("deposite", ($("#deposite").val() || "").trim());
		formData.append("referenceNo", "");
	} else if (payMode === "Online" || payMode === "NEFT") {
		formData.append("chequeNo", "");
		formData.append("chequeDate", "");
		formData.append("deposite", ($("#deposite").val() || "").trim());
		formData.append("referenceNo", ($("#referenceNo").val() || "").trim());
	} else {
		formData.append("chequeNo", "");
		formData.append("chequeDate", "");
		formData.append("deposite", "");
		formData.append("referenceNo", "");
	}

	var photoFile = $("#photoImg")[0].files[0];
	var signFile = $("#signatureImg")[0].files[0];
	if (photoFile) formData.append("photo", photoFile);
	if (signFile) formData.append("signature", signFile);

	return formData;
}

function resetExecutiveFounderForm() {
	$("#myForm")[0].reset();
	$("#id").val("");
	$("#existingPhotoName").val("");
	$("#existingSignatureName").val("");
	$("#photo").attr("src", getDefaultUploadImageUrl());
	$("#signature").attr("src", getDefaultUploadImageUrl());
	$("#photoFileStatus").text("");
	$("#signatureFileStatus").text("");
	$("#paymentMode").val("Cash");
	callthedepostnumber("Cash");
	clearAllExecutiveErrors();
	$("#cancelEdit").hide();
	showStep1Section();
}

function extractAjaxErrorMessage(xhr, fallbackMsg) {
	if (xhr && xhr.responseJSON && xhr.responseJSON.message) {
		return xhr.responseJSON.message;
	}
	if (xhr && xhr.responseText) {
		try {
			var parsed = JSON.parse(xhr.responseText);
			if (parsed && parsed.message) return parsed.message;
		} catch (e) {}
	}
	return fallbackMsg;
}

function saveExecutiveFounder() {
	var id = ($("#id").val() || "").trim();
	if (id !== "") {
		alert("Record is in Edit mode. Click Update to save changes or Cancel Edit.");
		return;
	}

	if (!validateStep1()) {
		showStep1Section();
		return;
	}
	if (!validateStep2()) {
		return;
	}

	$.ajax({
		url: efBasePath + "/api/customization/addExecutiveFounderData",
		type: "POST",
		data: buildFormData(),
		processData: false,
		contentType: false,
		success: function(res) {
			alert((res && res.message) ? res.message : "Executive Founder Saved Successfully");
			resetExecutiveFounderForm();
			loadAllExecutiveFounders();
		},
		error: function(xhr) {
			alert(extractAjaxErrorMessage(xhr, "Failed to save Executive Founder"));
		}
	});
}

function updateExecutiveFounder() {
	var id = ($("#id").val() || "").trim();
	if (id === "") {
		alert("Please select a record from the table to update");
		return;
	}

	if (!validateStep1()) {
		showStep1Section();
		return;
	}
	if (!validateStep2()) {
		return;
	}

	$.ajax({
		url: efBasePath + "/api/customization/addExecutiveFounderData",
		type: "POST",
		data: buildFormData(),
		processData: false,
		contentType: false,
		success: function(res) {
			alert((res && res.message) ? res.message : "Executive Founder Updated Successfully");
			resetExecutiveFounderForm();
			loadAllExecutiveFounders();
		},
		error: function(xhr) {
			alert(extractAjaxErrorMessage(xhr, "Failed to update Executive Founder"));
		}
	});
}

function loadAllExecutiveFounders() {
	$.ajax({
		url: efBasePath + "/api/customization/getAllExecutiveFounder",
		type: "GET",
		dataType: "json",
		success: function(res) {
			var list = (res && Array.isArray(res.data)) ? res.data : [];
			var tbody = $("#categoryTable");
			tbody.empty();

			if (list.length === 0) {
				tbody.append('<tr><td colspan="10" class="text-center">No Executive/Founder records found.</td></tr>');
				return;
			}

			$.each(list, function(_, row) {
				var tr = '<tr>'
					+ '<td>' + efEscapeHtml(row.id) + '</td>'
					+ '<td>' + efEscapeHtml(row.type) + '</td>'
					+ '<td>' + efEscapeHtml(row.fullName) + '</td>'
					+ '<td>' + efEscapeHtml(row.founderNo) + '</td>'
					+ '<td>' + efEscapeHtml(row.appointmentDate) + '</td>'
					+ '<td>' + efEscapeHtml(row.shareAmount) + '</td>'
					+ '<td>' + efEscapeHtml(row.noOfShare) + '</td>'
					+ '<td>' + efEscapeHtml(row.paymentMode) + '</td>'
					+ '<td><button type="button" class="btn btn-primary btn-xs" onclick="editExecutiveFounder(' + Number(row.id) + ')"><i class="fa fa-edit"></i> Edit</button></td>'
					+ '<td><button type="button" class="btn btn-danger btn-xs" onclick="deleteExecutiveFounder(' + Number(row.id) + ')"><i class="fa fa-trash"></i> Delete</button></td>'
					+ '</tr>';
				tbody.append(tr);
			});
		},
		error: function() {
			$("#categoryTable").html('<tr><td colspan="10" class="text-center text-danger">Failed to load Executive/Founder records.</td></tr>');
		}
	});
}

function editExecutiveFounder(id) {
	$.ajax({
		url: efBasePath + "/api/customization/getByIdExecutiveFounder?id=" + encodeURIComponent(id),
		type: "POST",
		dataType: "json",
		success: function(res) {
			if (!res || !res.data) {
				alert("Executive/Founder record not found");
				return;
			}
			var d = res.data;
			clearAllExecutiveErrors();
			$("#id").val(d.id || "");
			$("#type").val(d.type || "");
			if (d.branchName) {
				if ($("#branchName option[value='" + d.branchName.replace(/'/g, "\\'") + "']").length === 0) {
					$("#branchName").append('<option value="' + efEscapeHtml(d.branchName) + '">' + efEscapeHtml(d.branchName) + '</option>');
				}
				$("#branchName").val(d.branchName);
			} else {
				$("#branchName").val("");
			}
			$("#prefix").val(d.prefix || "Mr.");
			$("#fullName").val(d.fullName || "");
			$("#dob").val(d.dob || "");
			$("#founderNo").val(d.founderNo || "");
			$("#appointmentDate").val(d.appointmentDate || "");
			$("#relativeName").val(d.relativeName || "");
			$("#address").val(d.address || "");
			$("#state").val(d.state || "");
			$("#district").val(d.district || "");
			$("#pin").val(d.pin || "");
			$("#aadharNo").val(d.aadharNo || "");
			$("#panNo").val(d.panNo || "");
			$("#mobileNo").val(d.mobileNo || "");
			$("#emailId").val(d.emailId || "");
			$("#faceValue").val(d.faceValue || "");
			$("#shareAmount").val(d.shareAmount || "");
			$("#noOfShare").val(d.noOfShare || "");

			$("#photoImg").val("");
			$("#signatureImg").val("");
			$("#existingPhotoName").val(d.photo || "");
			$("#existingSignatureName").val(d.signature || "");
			$("#photo").attr("src", getSavedExecutiveImageUrl("photo", d.photo));
			$("#signature").attr("src", getSavedExecutiveImageUrl("signature", d.signature));
			$("#photoFileStatus").text(d.photo ? ("Existing: " + d.photo) : "");
			$("#signatureFileStatus").text(d.signature ? ("Existing: " + d.signature) : "");

			var payMode = d.paymentMode || "Cash";
			$("#paymentMode").val(payMode);
			callthedepostnumber(payMode);
			$("#chequeNO").val(d.chequeNo || "");
			$("#chequeDate").val(d.chequeDate || "");
			$("#deposite").val(d.deposite || "");
			$("#referenceNo").val(d.referenceNo || "");

			$("#cancelEdit").show();
			showStep1Section();
		},
		error: function(xhr) {
			alert(extractAjaxErrorMessage(xhr, "Failed to load Executive Founder record"));
		}
	});
}

function deleteExecutiveFounder(id) {
	if (!confirm("Are you sure you want to delete this Executive/Founder record?")) {
		return;
	}

	$.ajax({
		url: efBasePath + "/api/customization/deleteExecutiveFounderById?id=" + encodeURIComponent(id),
		type: "POST",
		dataType: "json",
		success: function(res) {
			alert((res && res.message) ? res.message : "Executive Founder deleted successfully");
			if (String($("#id").val()) === String(id)) {
				resetExecutiveFounderForm();
			}
			loadAllExecutiveFounders();
		},
		error: function(xhr) {
			alert(extractAjaxErrorMessage(xhr, "Failed to delete Executive Founder"));
		}
	});
}

function bindExecutiveInputHelpers() {
	$("#pin").off("input.ef").on("input.ef", function() {
		this.value = this.value.replace(/\D/g, "").slice(0, 6);
		setFieldError("vpin", "");
	});

	$("#aadharNo").off("input.ef").on("input.ef", function() {
		this.value = this.value.replace(/\D/g, "").slice(0, 12);
		setFieldError("vaadharNo", "");
	});

	$("#mobileNo").off("input.ef").on("input.ef", function() {
		this.value = this.value.replace(/\D/g, "").slice(0, 10);
		setFieldError("vmobileNo", "");
	});

	$("#panNo").off("input.ef").on("input.ef", function() {
		this.value = this.value.replace(/[^a-zA-Z0-9]/g, "").toUpperCase().slice(0, 10);
		setFieldError("vpanNo", "");
	});

	$("#chequeNO").off("input.ef").on("input.ef", function() {
		this.value = this.value.replace(/\D/g, "").slice(0, 10);
		setFieldError("vchequeNO", "");
	});

	$("#faceValue, #shareAmount").off("input.ef").on("input.ef", function() {
		var val = this.value.replace(/[^0-9.]/g, "");
		var dotParts = val.split(".");
		if (dotParts.length > 2) {
			val = dotParts[0] + "." + dotParts.slice(1).join("");
		}
		this.value = val;
		calculateShares();
		setFieldError("vfaceValue", "");
		setFieldError("vshareAmount", "");
		setFieldError("vnoOfShare", "");
	});

	$("#type").off("change.ef").on("change.ef", function() { setFieldError("vtype", ""); });
	$("#branchName").off("change.ef").on("change.ef", function() { setFieldError("vbranchName", ""); });
	$("#prefix").off("change.ef").on("change.ef", function() { setFieldError("vprefix", ""); });
	$("#fullName").off("input.ef").on("input.ef", function() { setFieldError("vfullName", ""); });
	$("#dob").off("change.ef").on("change.ef", function() { setFieldError("vdob", ""); });
	$("#founderNo").off("input.ef").on("input.ef", function() { setFieldError("vfounderNo", ""); });
	$("#appointmentDate").off("change.ef").on("change.ef", function() { setFieldError("vappointmentDate", ""); });
	$("#relativeName").off("input.ef").on("input.ef", function() { setFieldError("vrelativeName", ""); });
	$("#address").off("input.ef").on("input.ef", function() { setFieldError("vaddress", ""); });
	$("#state").off("input.ef").on("input.ef", function() { setFieldError("vstate", ""); });
	$("#district").off("input.ef").on("input.ef", function() { setFieldError("vdistrict", ""); });
	$("#emailId").off("input.ef").on("input.ef", function() { setFieldError("vemailId", ""); });
	$("#paymentMode").off("change.ef").on("change.ef", function() { setFieldError("vpaymentMode", ""); });
	$("#chequeDate").off("change.ef").on("change.ef", function() { setFieldError("vchequeDate", ""); });
	$("#deposite").off("input.ef").on("input.ef", function() { setFieldError("vdeposite", ""); });
	$("#referenceNo").off("input.ef").on("input.ef", function() { setFieldError("vreferenceNo", ""); });
}

var efInitialized = false;
function loadExecutiveFounderInit() {
	if (efInitialized) return;
	efInitialized = true;

	$("#branchTable").hide();
	$("#hide").off("click.ef").on("click.ef", function() {
		$("#branchTable").hide();
		$("#show").show();
		$("#hide").hide();
	});
	$("#show").off("click.ef").on("click.ef", function() {
		loadAllExecutiveFounders();
		$("#branchTable").show();
		$("#hide").show();
		$("#show").hide();
	});

	bindExecutiveInputHelpers();
	loadBranchOptions();
	loadAllExecutiveFounders();
	callthedepostnumber($("#paymentMode").val() || "Cash");
}

$(document).ready(function() {
	loadExecutiveFounderInit();
});
