
/* =========================================
   FINANCIAL CONSULTANT - COMPLETE AJAX CODE
========================================= */

// TABLE LOAD
function loadConsultantTable() {

    $.ajax({

        url: contextPath + "/api/financial/getAllConsultants",
        type: "GET",

        success: function(response) {

            if (response.status === "OK") {

                let rows = "";
                let consultants = response.data;

                for (let i = 0;i < consultants.length;i++) {

                    let c = consultants[i];

                    rows += `
                        <tr>
                            <td>${i + 1}</td>
                            <td>${c.financialCode || ""}</td>
                            <td>${c.financialName || ""}</td>
                            <td>${c.joiningDate || ""}</td>
                            <td>${c.dob || ""}</td>
                            <td>${c.contactNo || ""}</td>
                            <td>${c.branchName || ""}</td>
                            <td>${c.address || ""}</td>
                            <td>${c.district || ""}</td>
                            <td>${c.state || ""}</td>
                            <td>${c.pinCode || ""}</td>
                            <td>${c.profession || ""}</td>
                            <td>${c.academicBackground || ""}</td>
                            <td>${c.financialStatus ? "Active" : "Inactive"}</td>

                            <td>
                                <button type="button"
                                    class="btn btn-sm btn-primary"
                                    onclick="editConsultant(${c.id})">
                                    <i class="fa fa-edit"></i>
                                </button>
                            </td>

                            <td>
                                <button type="button"
                                    class="btn btn-danger btn-sm"
                                    onclick="deleteConsultant(${c.id})">
                                    <i class="fa fa-trash"></i>
                                </button>
                            </td>
                        </tr>
                    `;
                }

                $("#tableBodyAdvisor").html(rows);

            } else {

                $("#tableBodyAdvisor").html(
                    "<tr><td colspan='16'>Data not found</td></tr>"
                );

            }

        },

        error: function(xhr) {

            console.log(xhr.responseText);
            alert("Unable to load consultant table");

        }

    });

}


// =========================================
// VALIDATION
// =========================================

function validateConsultantForm() {

    let isValid = true;

    $(".text-danger").text("");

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

    if (age === "" || Number(age) < 18) {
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

    if (!/^[0-9]{6}$/.test(pin)) {
        $("#vpinCode").text("* Invalid pin code");
        isValid = false;
    }

    if ($("#academicBackground").val().trim() === "") {
        $("#vacademicBackground").text("* Academic background required");
        isValid = false;
    }

    if ($("#profession").val().trim() === "") {
        $("#vprofession").text("* Profession required");
        isValid = false;
    }

    if ($("#aadharCard")[0].files.length === 0) {
        $("#vaadharCard").text("* Photo required");
        isValid = false;
    }

    if ($("#signature")[0].files.length === 0) {
        $("#vsingnature").text("* Signature required");
        isValid = false;
    }

    if ($("#position").val() === "") {
        $("#vposition").text("* Position required");
        isValid = false;
    }

    if ($("#referenceCode").val().trim() === "") {
        $("#vreferenceCode").text("* Reference code required");
        isValid = false;
    }

    let fees = $("#feesIfAny").val().trim();

    if (fees === "" || isNaN(fees)) {
        $("#vfeesIfAny").text("* Valid fees required");
        isValid = false;
    }

    if ($("#modeOfPayment").val() === "") {
        $("#vmodeOfPayment").text("* Payment mode required");
        isValid = false;
    }

    return isValid;
}


// =========================================
// SAVE CONSULTANT
// =========================================


function saveConsultant() {

    if (!validateConsultantForm()) {
        return;
    }

    let data = new FormData();

    // CONSULTANT DETAILS
    data.append("joiningDate", $("#joiningDate").val());
    data.append("financialCode", $("#financialCode").val());
    data.append("financialName", $("#financialName").val());
    data.append("dob", $("#dob").val());
    data.append("age", $("#age").val());
    data.append("contactNo", $("#contactNo").val());
    data.append("branchName", $("#branchName").val());
    data.append("address", $("#address").val());
    data.append("district", $("#district").val());
    data.append("state", $("#state").val());
    data.append("pinCode", $("#pinCode").val());
    data.append("profession", $("#profession").val());
    data.append("academicBackground", $("#academicBackground").val());

    // INTRODUCER DETAILS
    data.append("position", $("#position").val());
    data.append("referenceCode", $("#referenceCode").val());
    data.append("referenceName", $("#referenceName").val());

    // PAYMENT DETAILS
    data.append("feesIfAny", $("#feesIfAny").val());
    data.append("modeOfPayment", $("#modeOfPayment").val());

	// FINANCIAL STATUS
	let financialStatus = $("#financialStatus").prop("checked");
	data.append("financialStatus", financialStatus ? "true" : "false");

	// SMS SEND
	let smsSend = $("#smsSend").prop("checked");
	data.append("smsSend", smsSend ? "true" : "false");

	// CONSOLE CHECK
	console.log("Financial Status:", data.get("financialStatus"));
	console.log("SMS Send:", data.get("smsSend"));
    // REMARKS
    data.append("remarks", $("#remarks").val());

    // FILES
    let photo = $("#aadharCard")[0].files[0];
    let signature = $("#signature")[0].files[0];

    if (photo) {
        data.append("aadharCard", photo);
    }

    if (signature) {
        data.append("signature", signature);
    }

    // DEBUG CONSOLE
    console.log("Financial Status:", financialStatus);
    console.log("SMS Send:", smsSend);
    console.log("FormData Financial Status:", data.get("financialStatus"));
	alert("ddd");

    // AJAX SAVE
    $.ajax({

        url: contextPath + "/api/financial/saveConsultant",
        type: "POST",
        data: data,
        processData: false,
        contentType: false,
        timeout: 600000,

        success: function(response) {
            alert(response);
            window.location.reload();
        },

        error: function(xhr) {
            alert("Save Failed");
            console.log("Error:", xhr.responseText);
        }

    });
}



// =========================================
// GET SINGLE CONSULTANT USING DATABASE ID
// =========================================

function loadConsultantById(id) {

    console.log("Calling API with ID:", id);

    $.ajax({

        url: contextPath + "/api/financial/getById/" + id,
        type: "GET",

        success: function(response) {

            console.log("API Response:", response);

            let data = response.data || response;

            if (!data || !data.id) {
                alert("Consultant not found");
                return;
            }

            // INDIVIDUAL FIELD VALUES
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
            $("#remarks").val(data.remarks);

            // STATUS RADIO / CHECKBOX
            $("input[name='financialStatus']").prop(
                "checked",
                false
            );

            $("input[name='financialStatus'][value='" +
                data.financialStatus + "']").prop("checked", true);

            $("input[name='smsSend']").prop(
                "checked",
                false
            );

            $("input[name='smsSend'][value='" +
                data.smsSend + "']").prop("checked", true);

            // EXISTING PHOTO
            if (data.photoPath) {

                $("#previewFront").attr(
                    "src",
                    contextPath + "/upload/" + data.photoPath
                );

            }

            // EXISTING SIGNATURE
            if (data.signaturePath) {

                $("#previewBack").attr(
                    "src",
                    contextPath + "/upload/" + data.signaturePath
                );

            }

        },

        error: function(xhr) {

            alert("Failed to load consultant data");
            console.log(xhr.responseText);

        }

    });

}


// =========================================
// UPDATE CONSULTANT
// =========================================


function updateConsultant() {

    let id = $("#memberId").val();

    if (!id) {
        alert("Consultant ID not found");
        return;
    }

    // UPDATE VALIDATION
    if (
        $("#financialName").val().trim() === "" ||
        $("#joiningDate").val() === "" ||
        $("#contactNo").val().trim() === ""
    ) {
        alert("Please fill the required fields");
        return;
    }

    let data = new FormData();

    // DATABASE ID
    data.append("id", id);

    // CONSULTANT DETAILS
    data.append("joiningDate", $("#joiningDate").val());
    data.append("financialCode", $("#financialCode").val());
    data.append("financialName", $("#financialName").val());
    data.append("dob", $("#dob").val());
    data.append("age", $("#age").val());
    data.append("contactNo", $("#contactNo").val());
    data.append("branchName", $("#branchName").val());
    data.append("address", $("#address").val());
    data.append("district", $("#district").val());
    data.append("state", $("#state").val());
    data.append("pinCode", $("#pinCode").val());
    data.append("profession", $("#profession").val());
    data.append("academicBackground", $("#academicBackground").val());

    // INTRODUCER DETAILS
    data.append("position", $("#position").val());
    data.append("referenceCode", $("#referenceCode").val());
    data.append("referenceName", $("#referenceName").val());

    // PAYMENT DETAILS
    data.append("feesIfAny", $("#feesIfAny").val());
    data.append("modeOfPayment", $("#modeOfPayment").val());

	// FINANCIAL STATUS
	let financialStatus = $("#financialStatus").is(":checked");

	data.append("financialStatus", financialStatus);

	// SMS SEND
	let smsSend = $("#smsSend").is(":checked");

	data.append("smsSend", smsSend);

	// CONSOLE CHECK
	console.log("Financial Status:", financialStatus);
	console.log("SMS Send:", smsSend);
	console.log("FormData Financial Status:", data.get("financialStatus"));
	console.log("FormData SMS Send:", data.get("smsSend"));
    data.append("remarks", $("#remarks").val());

    // ONLY APPEND NEW FILES
    let photo = $("#aadharCard")[0].files[0];
    let signature = $("#signature")[0].files[0];

    if (photo) {
        data.append("aadharCard", photo);
    }

    if (signature) {
        data.append("signature", signature);
    }

    // AJAX UPDATE
    $.ajax({
        url: contextPath + "/api/financial/updateConsultant/" + id,
        type: "POST",
        data: data,
        processData: false,
        contentType: false,
        timeout: 600000,

        success: function(response) {
            alert(response);
            window.location.reload();
        },

        error: function(xhr) {
            alert("Update Failed");
            console.log(xhr.responseText);
        }
    });
}



// =========================================
// DELETE CONSULTANT
// =========================================

function deleteConsultant(id) {

    if (!confirm("Are you sure you want to delete?")) {
        return;
    }

    $.ajax({

        url: contextPath + "/api/financial/delete/" + id,
        type: "DELETE",

        success: function(response) {

            alert(response);
            loadConsultantTable();

        },

        error: function(xhr) {

            alert("Delete Failed");
            console.log(xhr.responseText);

        }

    });

}


// =========================================
// EDIT CONSULTANT PAGE
// =========================================

function editConsultant(id) {

    window.location.href = contextPath + "/addNewConsultant?id=" + id;

}


// =========================================
// SHOW CONSULTANT DETAILS BY CODE
// =========================================

function ShowDetails() {

    let code = $("#advisorSearchbyCode").val();

    if (!code) {
        alert("Please Enter Financial Code");
        return;
    }

    $.ajax({

        url: contextPath + "/api/financial/getByFinancialCode",
        type: "POST",
        contentType: "application/json",

        data: JSON.stringify({
            financialCode: code
        }),

        success: function(response) {

            let data = response.data;
            let row = "";

            if (data) {

                row = `
                    <tr>
                        <td>1</td>
                        <td>${data.financialCode || ""}</td>
                        <td>${data.financialName || ""}</td>
                        <td>${data.joiningDate || ""}</td>
                        <td>${data.dob || ""}</td>
                        <td>${data.contactNo || ""}</td>
                        <td>${data.branchName || ""}</td>
                        <td>${data.address || ""}</td>
                        <td>${data.district || ""}</td>
                        <td>${data.state || ""}</td>
                        <td>${data.pinCode || ""}</td>
                        <td>${data.profession || ""}</td>
                        <td>${data.academicBackground || ""}</td>
                        <td>${data.financialStatus ? "Active" : "Inactive"}</td>
                        <td>
                            <button type="button"
                                class="btn btn-primary btn-sm"
                                onclick="editConsultant(${data.id})">
                                Edit
                            </button>
                        </td>
                        <td>
                            <button type="button"
                                class="btn btn-danger btn-sm"
                                onclick="deleteConsultant(${data.id})">
                                Delete
                            </button>
                        </td>
                    </tr>
                `;

            } else {

                row = "<tr><td colspan='16'>Data Not Found</td></tr>";

            }

            $("#tableBodyAdvisor").html(row);

        },

        error: function(xhr) {

            console.log(xhr.responseText);
            alert("Unable to find consultant");

        }

    });

}


// =========================================
// BRANCH NAME LIST
// =========================================

function branchNameList() {

    $.ajax({

        type: "GET",
        url: contextPath + "/getAllBranch",

        success: function(data) {

            let options = "";

            for (let i = 0;i < data.length;i++) {

                options += "<option value='" +
                    data[i].name + "'>" +
                    data[i].name + "</option>";

            }

            $("#branchName").append(options);

        },

        error: function(xhr) {

            console.log(xhr.responseText);
            alert("Branch loading failed");

        }

    });

}


// =========================================
// IMAGE PREVIEW
// =========================================

function previewImage(input, previewId) {

    if (input.files && input.files[0]) {

        let reader = new FileReader();

        reader.onload = function(e) {

            $("#" + previewId).attr("src", e.target.result);

        };

        reader.readAsDataURL(input.files[0]);

    }

}


// =========================================
// PAGE NAVIGATION
// =========================================

function loadNewPage() {
    window.location.href = contextPath + "/addAdvisor";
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


// =========================================
// DOCUMENT READY
// =========================================

$(document).ready(function() {

    // LOAD TABLE
    loadConsultantTable();

    // SAVE BUTTON
    $("#ContentPlaceHolder1_btnSave").click(function(e) {

        e.preventDefault();
        saveConsultant();

    });

    // UPDATE BUTTON
    $("#updateBtn").click(function(e) {

        e.preventDefault();
        updateConsultant();

    });

    // GET ID FROM URL
    let urlParams = new URLSearchParams(window.location.search);
    let id = urlParams.get("id");

    if (id) {

        $("#memberId").val(id);
        loadConsultantById(id);

    }

    // DOB TO AGE
    $("#dob").on("change", function() {

        let dobValue = $(this).val();

        if (!dobValue) {
            $("#age").val("");
            return;
        }

        let dob = new Date(dobValue + "T00:00:00");
        let today = new Date();

        if (dob > today) {

            alert("DOB cannot be future date");
            $(this).val("");
            $("#age").val("");
            return;

        }

        let age = today.getFullYear() - dob.getFullYear();
        let monthDiff = today.getMonth() - dob.getMonth();

        if (monthDiff < 0 ||
            (monthDiff === 0 && today.getDate() < dob.getDate())) {

            age--;

        }

        $("#age").val(age);

    });

    // SEARCH BY CODE - ENTER KEY
    $("#advisorSearchbyCode").keydown(function(e) {

        if (e.key === "Enter") {

            e.preventDefault();
            ShowDetails();

        }

    });

});
