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
					let c=consultants[i];
					rows += `<tr>
				                    <td>${i + 1}</td>
				                    <td>${c.financialCode || ''}</td>
				                    <td>${c.financialName || ''}</td>
				                    <td>${c.joiningDate || ''}</td>
				                    <td>${c.dob || ''}</td>
				                    <td>${c.contactNo || ''}</td>
				                    <td>${c.branchName || ''}</td>
				                    <td>${c.address || ''}</td>
				                    <td>${c.district || ''}</td>
				                    <td>${c.state || ''}</td>
				                    <td>${c.pinCode || ''}</td>
				                    <td>${c.profession || ''}</td>
				                    <td>${c.academicBackground || ''}</td>
				                    <td>${c.financialStatus ? "Active" : "Inactive"}</td>

									<td>
									   <button  type="button" class="btn btn-sm btn-primary"
									   onclick="editConsultant(${c.id})"> <i class="fa fa-edit"></i></button>
									</td>

									<td>
									   <button type="button" class='btn btn-danger btn-sm'
									   onclick="deleteConsultant(${c.id})"><i class="fa fa-trash"></i></button>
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

function editConsultant(id) {

	$.ajax({
		url: "/api/financial/getById/" + id,
		type: "GET",
		success: function(data) {

			$("#memberId").val(data.id);

			$("#joiningDate").val(data.joiningDate);
			$("#financialCode").val(data.financialCode);
			$("#financialName").val(data.financialName);
			$("#dob").val(data.dob);
			$("#age").val(data.age);
			$("#contactNo").val(data.contactNo);
			$("#branchName").val(data.branchName);
			$("#address").val(data.address);
			$("#district").val(data.district);
			$("#state").val(data.state);
			$("#pinCode").val(data.pinCode);
			$("#profession").val(data.profession);
			$("#academicBackground").val(data.academicBackground);

			$("#position").val(data.position);
			$("#referenceCode").val(data.referenceCode);
			$("#referenceName").val(data.referenceName);

			$("#feesIfAny").val(data.feesIfAny);
			$("#modeOfPayment").val(data.modeOfPayment);

			$("input[name='financialStatus']").prop("checked", data.financialStatus);
			$("input[name='smsSend']").prop("checked", data.smsSend);

			$("#remarks").val(data.remarks);


			// ✅ OLD PHOTO SHOW
			if (data.photoPath) {
				$("#previewFront").attr("src", contextPath + "/upload/" + data.photoPath);
			}

			// ✅ OLD SIGNATURE SHOW
			if (data.signaturePath) {
				$("#previewBack").attr("src", contextPath + "/upload/" + data.signaturePath);
			}
		}
	});
}

function deleteConsultant(id) {

	if (!confirm("Are you sure to delete?")) return;

	$.ajax({
		url: "/api/financial/delete/" + id,
		type: "DELETE",
		success: function(res) {
			alert(res);
			window.location.reload();
			loadConsultantTable();
		}
	});
}


/*Validation*/
function validateConsultantForm() {

	let isValid = true;

	$(".text-danger").text("");

	// ===== CONSULTANT DETAILS =====

	if ($("#joiningDate").val().trim() === "") {
		$("#vjoiningDate").text("* Joining date required");
		isValid = false;
	}

	if ($("#financialName").val().trim() === "") {
		$("#vfinancialName").text("* Financial name required");
		isValid = false;
	}

	if ($("#dob").val().trim() === "") {
		$("#vdob").text("* DOB required");
		isValid = false;
	}

	let age = $("#age").val().trim();
	if (age !== "" && age < 18) {
		$("#vage").text("* Age must be 18+");
		isValid = false;
	}

	let contact = $("#contactNo").val().trim();
	if (contact === "") {
		$("#vcontactNo").text("* Contact required");
		isValid = false;
	} else if (!/^[6-9][0-9]{9}$/.test(contact)) {
		$("#vcontactNo").text("* Invalid mobile number");
		isValid = false;
	}

	if ($("#branchName").val() === "") {
		$("#vbranchName").text("* Branch required");
		isValid = false;
	}

	if ($("#address").val().trim() === "") {
		$("#vaddress").text("* Address required");
		isValid = false;
	}

	if ($("#district").val().trim() === "") {
		$("#vdistrict").text("* District required");
		isValid = false;
	}

	if ($("#state").val().trim() === "") {
		$("#vstate").text("* State required");
		isValid = false;
	}

	let pin = $("#pinCode").val().trim();
	if (pin === "") {
		$("#vpinCode").text("* Pin required");
		isValid = false;
	} else if (!/^[0-9]{6}$/.test(pin)) {
		$("#vpinCode").text("* Invalid pin code");
		isValid = false;
	}
	if ($("#academicBackground").val().trim() === "") {
		$("#vacademicBackground").text("* Academic background required");
		isValid = false;
	}
	if ($("#profession").val().trim() === "") {
		$("#vprofession").text("* Profession is required");
		isValid = false;
	}

	// ===== PHOTO =====
	if ($("#aadharCard")[0].files.length === 0) {
		$("#vaadharCard").text("* Photo required");
		isValid = false;
	}

	// ===== SIGNATURE =====
	if ($("#signature")[0].files.length === 0) {
		$("#vsingnature").text("* Signature required");
		isValid = false;
	}

	// ===== INTRODUCER =====
	if ($("#position").val() === "") {
		$("#vposition").text("* Position required");
		isValid = false;
	}

	if ($("#referenceCode").val().trim() === "") {
		$("#vreferenceCode").text("* Reference code required");
		isValid = false;
	}

	// ===== PAYMENT =====
	let fees = $("#feesIfAny").val().trim();
	if (fees === "") {
		$("#vfeesIfAny").text("* Fees required");
		isValid = false;
	} else if (isNaN(fees)) {
		$("#vfeesIfAny").text("* Invalid amount");
		isValid = false;
	}

	if ($("#modeOfPayment").val() === "") {
		$("#vmodeOfPayment").text("* Payment mode required");
		isValid = false;
	}

	return isValid;
}



$(document).ready(
	function() {
		loadConsultantTable();
		$('#ContentPlaceHolder1_btnSave').click(
			function(e) {
				if (!validateConsultantForm()) {
					return;
				}
				e.preventDefault();

				var form = $('#fileUploadForm')[0];
				var data = new FormData(form);

				data.append("financialStatus", $(
					"#financialStatus").is(":checked"));
				data.append("smsSend", $("#smsSend").is(
					":checked"));

				$.ajax({
					url: '/api/financial/saveConsultant',
					type: 'POST',
					data: data,
					processData: false,
					contentType: false,
					timeout: 600000,
					success: function(response) {
						alert(response);
						window.location.reload();

					},
					error: function(xhr) {
						alert("Upload Failed");
						console.log(xhr.responseText);
					}
				});
			});

	});

$("#dob").on("change", function() {

	let dob = new Date($(this).val());
	let today = new Date();

	if (dob > today) {
		alert("DOB cannot be future date");
		$(this).val("");
		$("#age").val("");
		return;
	}

	let age = today.getFullYear() - dob.getFullYear();
	let monthDiff = today.getMonth() - dob.getMonth();

	if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < dob.getDate())) {
		age--;
	}

	$("#age").val(age);
});

function loadNewPage() {
	// Perform page redirect
	window.location.href = "addAdvisor";
}



function branchNameList() {
	$.ajax({
		type: "get",
		contentType: "application/json",
		url: 'getAllBranch',
		asynch: false,
		success: function(data) {

			var appenddata1 = "";
			//var jsonData1 = JSON.parse(data1.d);
			for (var i = 0; i < data.length; i++) {
				appenddata1 += "<option value ='" + data[i].name + "'>"
					+ data[i].name + "</option>";
			}
			$("#branchName").append(appenddata1);
		},
		error: function() {
			alert("Device control failed");
		}
	});
}

function goToPaymentDetails() {


	$("#inducerDetailsSection").hide();
	$("#paymentDetailsSection").show();

	$("#step2").removeClass("active").addClass("completed");
	$("#step3").removeClass("inactive").addClass("active");
}
function backToInducerDetails() {
	$("#paymentDetailsSection").hide();
	$("#inducerDetailsSection").show();

	$("#step3").removeClass("active").addClass("inactive");
	$("#step2").removeClass("completed").addClass("active");
}

function goToInducerDetails() {


	$("#advisorDetailsSection").hide();
	$("#inducerDetailsSection").show();

	$("#step1").removeClass("active").addClass("completed");
	$("#step2").removeClass("inactive").addClass("active");
}
function backToAdvisorDetails() {
	$("#inducerDetailsSection").hide();
	$("#advisorDetailsSection").show();

	$("#step2").removeClass("active").addClass("inactive");
	$("#step1").removeClass("completed").addClass("active");
}


function previewImage(input, previewId) {

	if (input.files && input.files[0]) {

		var reader = new FileReader();

		reader.onload = function(e) {
			document.getElementById(previewId).src = e.target.result;
		}

		reader.readAsDataURL(input.files[0]);
	}
}

