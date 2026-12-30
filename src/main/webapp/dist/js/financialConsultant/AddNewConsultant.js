/* =========================================
   FINANCIAL CONSULTANT - COMPLETE AJAX CODE
   (Add / Edit / View Downline)
========================================= */

// Context path fallback (View Downline page may not define it)
var contextPath = (typeof window.contextPath !== "undefined" && window.contextPath !== null)
    ? window.contextPath
    : "";


// =========================================
// TABLE LOAD (View Downline)
// =========================================
function loadConsultantTable() {

    $.ajax({
        url: contextPath + "/api/financial/getAllConsultants",
        type: "GET",

        success: function(response) {

            if (response && response.status === "OK") {

                let consultants = response.data || [];

                if (consultants.length === 0) {
                    $("#tableBodyAdvisor").html(
                        "<tr><td colspan='16' style='text-align:center;'>Data Not Found</td></tr>"
                    );
                    return;
                }

                let rows = "";

                for (let i = 0; i < consultants.length; i++) {

                    let c = consultants[i];

                    rows += `<tr>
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
                            <button type="button" class="btn btn-sm btn-primary"
                                onclick="editConsultant(${c.id})">
                                <i class="fa fa-edit"></i>
                            </button>
                        </td>

                        <td>
                            <button type="button" class="btn btn-danger btn-sm"
                                onclick="deleteConsultant(${c.id})">
                                <i class="fa fa-trash"></i>
                            </button>
                        </td>
                    </tr>`;
                }

                $("#tableBodyAdvisor").html(rows);

            } else {

                $("#tableBodyAdvisor").html(
                    "<tr><td colspan='16' style='text-align:center;'>Data Not Found</td></tr>"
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
    if (age !== "" && Number(age) < 18) {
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

    // Photo & Signature required only in ADD mode
    // (Edit mode me purani photo/signature already DB me hoti hai)
    if (!$("#memberId").val()) {

        if ($("#aadharCard")[0].files.length === 0) {
            $("#vaadharCard").text("* Photo required");
            isValid = false;
        }

        if ($("#signature")[0].files.length === 0) {
            $("#vsingnature").text("* Signature required");
            isValid = false;
        }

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


// =========================================
// BUILD FORM DATA (ADD + UPDATE)
// =========================================
function buildConsultantFormData() {

    let data = new FormData();

    // Edit mode me hidden memberId (name="id") bhi bhejo
    let id = $("#memberId").val();
    if (id) {
        data.append("id", id);
    }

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

    // STATUS (checkbox)
    data.append("financialStatus", $("#financialStatus").is(":checked") ? "true" : "false");
    data.append("smsSend", $("#smsSend").is(":checked") ? "true" : "false");

    // REMARKS
    data.append("remarks", $("#remarks").val());

    // FILES (only if new file chosen)
    let photo = $("#aadharCard")[0].files[0];
    if (photo) {
        data.append("aadharCard", photo);
    }

    let signature = $("#signature")[0].files[0];
    if (signature) {
        data.append("signature", signature);
    }

    return data;
}


// =========================================
// SAVE / UPDATE CONSULTANT
// Backend /saveConsultant: id ho to update, warna add
// =========================================
function saveConsultant() {

    if (!validateConsultantForm()) {
        return;
    }

    let isEdit = !!$("#memberId").val();
    let data = buildConsultantFormData();
    let btn = $("#ContentPlaceHolder1_btnSave");

    if (btn.prop("disabled")) {
        return;
    }

    btn.prop("disabled", true);

    $.ajax({
        url: contextPath + "/api/financial/saveConsultant",
        type: "POST",
        data: data,
        processData: false,
        contentType: false,
        timeout: 600000,

        success: function(response) {

            let msg = (response && response.message) ? response.message : response;

            alert(msg || (isEdit ? "Updated Successfully" : "Saved Successfully"));
            window.location.reload();

        },

        error: function(xhr) {

            alert("Save Failed");
            console.log(xhr.responseText);

        },

        complete: function() {

            btn.prop("disabled", false);

        }

    });

}


// =========================================
// LOAD SINGLE CONSULTANT (EDIT MODE)
// =========================================
function loadConsultantById(id) {

    console.log("Calling API with ID =", id);

    $.ajax({
        url: contextPath + "/api/financial/getById/" + id,
        type: "GET",

        success: function(response) {

            console.log("API Response =", response);

            // Backend direct entity ya { data: ... } dono bhej sakta hai
            let data = (response && response.data) ? response.data : response;

            if (!data || !data.id) {
                alert("Consultant not found");
                return;
            }

            $("#memberId").val(data.id);

            $("#joiningDate").val(data.joiningDate || "");
            $("#financialCode").val(data.financialCode || "");
            $("#financialName").val(data.financialName || "");
            $("#dob").val(data.dob || "");
            $("#age").val(data.age || "");
            $("#contactNo").val(data.contactNo || "");
            $("#branchName").val(data.branchName || "");
            $("#address").val(data.address || "");
            $("#district").val(data.district || "");
            $("#state").val(data.state || "");
            $("#pinCode").val(data.pinCode || "");
            $("#profession").val(data.profession || "");
            $("#academicBackground").val(data.academicBackground || "");

            $("#position").val(data.position || "");
            $("#referenceCode").val(data.referenceCode || "");
            $("#referenceName").val(data.referenceName || "");

            $("#feesIfAny").val(data.feesIfAny !== null && data.feesIfAny !== undefined ? data.feesIfAny : "");
            $("#modeOfPayment").val(data.modeOfPayment || "");

            $("#financialStatus").prop("checked", !!data.financialStatus);
            $("#smsSend").prop("checked", !!data.smsSend);

            $("#remarks").val(data.remarks || "");

            // PHOTO
            if (data.photoPath) {
                $("#previewFront").attr("src", contextPath + "/upload/" + data.photoPath);
            }

            // SIGNATURE
            if (data.signaturePath) {
                $("#previewBack").attr("src", contextPath + "/upload/" + data.signaturePath);
            }

        },

        error: function(xhr) {

            alert("Failed to load consultant data");
            console.log(xhr.responseText);

        }

    });

}


// =========================================
// SHOW CONSULTANT DETAILS BY FINANCIAL CODE (SEARCH)
// =========================================
function ShowDetails() {

    let code = ($("#advisorSearchbyCode").val() || "").trim();

    if (code === "") {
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

            let data = (response && response.data) ? response.data : null;
            let row = "";

            if (data != null) {

                row += "<tr>";
                row += "<td>1</td>";
                row += "<td>" + (data.financialCode || "") + "</td>";
                row += "<td>" + (data.financialName || "") + "</td>";
                row += "<td>" + (data.joiningDate || "") + "</td>";
                row += "<td>" + (data.dob || "") + "</td>";
                row += "<td>" + (data.contactNo || "") + "</td>";
                row += "<td>" + (data.branchName || "") + "</td>";
                row += "<td>" + (data.address || "") + "</td>";
                row += "<td>" + (data.district || "") + "</td>";
                row += "<td>" + (data.state || "") + "</td>";
                row += "<td>" + (data.pinCode || "") + "</td>";
                row += "<td>" + (data.profession || "") + "</td>";
                row += "<td>" + (data.academicBackground || "") + "</td>";
                row += "<td>" + (data.financialStatus ? "Active" : "Inactive") + "</td>";

                row += "<td>" +
                    "<button type='button' class='btn btn-sm btn-primary' " +
                    "onclick='editConsultant(" + data.id + ")'>" +
                    "<i class='fa fa-edit'></i></button>" +
                    "</td>";

                row += "<td>" +
                    "<button type='button' class='btn btn-danger btn-sm' " +
                    "onclick='deleteConsultant(" + data.id + ")'>" +
                    "<i class='fa fa-trash'></i></button>" +
                    "</td>";

                row += "</tr>";

            } else {

                row += "<tr>";
                row += "<td colspan='16' style='text-align:center;'>Data Not Found</td>";
                row += "</tr>";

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
// EDIT / DELETE
// =========================================
function editConsultant(id) {
    window.location.href = contextPath + "/addNewConsultant?id=" + id;
}

function deleteConsultant(id) {

    if (!confirm("Are you sure to delete?")) return;

    $.ajax({
        url: contextPath + "/api/financial/delete/" + id,
        type: "DELETE",

        success: function(res) {

            let msg = (res && res.message) ? res.message : res;
            alert(msg || "Deleted Successfully");

            if ($("#tableBodyAdvisor").length) {
                loadConsultantTable();
            }

        },

        error: function(xhr) {

            alert("Delete Failed");
            console.log(xhr.responseText);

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

            for (let i = 0; i < data.length; i++) {
                options += "<option value='" + data[i].name + "'>" + data[i].name + "</option>";
            }

            $("#branchName").append(options);

        },

        error: function(xhr) {

            console.log(xhr.responseText);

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
            document.getElementById(previewId).src = e.target.result;
        };

        reader.readAsDataURL(input.files[0]);

    }

}


// =========================================
// PAGE NAVIGATION (WIZARD)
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

    // View Downline: table load (sirf jahan table ho)
    if ($("#tableBodyAdvisor").length) {
        loadConsultantTable();
    }

    // Save / Update button
    $("#ContentPlaceHolder1_btnSave").off("click").on("click", function(e) {

        e.preventDefault();
        saveConsultant();

    });

    // Edit mode check (URL me ?id=...)
    const urlParams = new URLSearchParams(window.location.search);
    const id = urlParams.get("id");

    if (id) {

        $("#memberId").val(id);

        // Edit mode me button UPDATE
        $("#ContentPlaceHolder1_btnSave").text("UPDATE");
        $(".content-header h5").text("UPDATE CONSULTANT");

        loadConsultantById(id);

    }

    // Search box: Enter key se search
    $("#advisorSearchbyCode").off("keydown").on("keydown", function(e) {

        if (e.key === "Enter") {
            e.preventDefault();
            ShowDetails();
        }

    });

});


// =========================================
// DOB -> AGE
// =========================================
$(document).on("change", "#dob", function() {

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

    if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < dob.getDate())) {
        age--;
    }

    $("#age").val(age);

});
