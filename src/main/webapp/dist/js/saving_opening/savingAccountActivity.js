$(document).ready(function () {

    // Set today's date in TXN date field
    setTodayDate();

    // Load dropdowns
    loadBranches();
    loadSavingIds();

});


/* ================================
   SET TODAY DATE (TXN DATE)
================================ */
function setTodayDate() {

    let today = new Date();

    let day = String(today.getDate()).padStart(2, '0');
    let month = String(today.getMonth() + 1).padStart(2, '0');
    let year = today.getFullYear();

    let formattedDate = year + "-" + month + "-" + day;

    $("#txtTDate").val(formattedDate);
}


/* ================================
   LOAD BRANCH DROPDOWN
================================ */
function loadBranches() {

    $.ajax({
        url: "api/saving/getAllBranch",
        type: "GET",

        success: function (res) {

            let dropdown = $("#branchName");
            dropdown.empty();
            dropdown.append('<option value="">--SELECT BRANCH--</option>');

            if (res.data && res.data.length > 0) {

                $.each(res.data, function (i, branch) {

                    dropdown.append(
                        `<option value="${branch.id}">${branch.branchName}</option>`
                    );

                });

            }

        },

        error: function () {
            console.log("Error loading branches");
        }
    });

}


/* ================================
   LOAD SAVING IDS
================================ */
function loadSavingIds() {

    $.ajax({
        url: "api/saving/getAllSavingAccounts",
        type: "GET",

        success: function (res) {

            let dropdown = $("#id");
            dropdown.empty();
            dropdown.append('<option value="">--SELECT SAVING ID--</option>');

            if (res.data && res.data.length > 0) {

                $.each(res.data, function (i, acc) {

                    dropdown.append(
                        `<option value="${acc.id}">${acc.id}</option>`
                    );

                });

            }

        },

        error: function () {
            console.log("Error loading saving IDs");
        }
    });

}


/* ================================
   FETCH SAVING ACCOUNT DETAILS
================================ */
function FetchDetailforsavingacc() {

    let savingId = $("#id").val();

    if (!savingId) {
        clearFields();
        return;
    }

    $.ajax({
        url: "api/saving/getSavingById/" + savingId,
        type: "GET",

        success: function (res) {

            let data = res.data;

            if (!data) return;

            $("#memberCode").val(data.memberCode || "");
            $("#memberName").val(data.customerName || "");
            $("#phoneno").val(data.mobileNo || "");
            $("#jointName").val(data.jointName || "");
            $("#sBPlan").val(data.sbPlan || "");
            $("#accountNo").val(data.accountNo || "");
            $("#openingAmount").val(data.openingAmount || "");

        },

        error: function () {
            console.log("Error fetching saving details");
        }
    });

}


/* ================================
   CLEAR FIELDS
================================ */
function clearFields() {

    $("#memberCode").val("");
    $("#memberName").val("");
    $("#phoneno").val("");
    $("#jointName").val("");
    $("#sBPlan").val("");
    $("#accountNo").val("");
    $("#openingAmount").val("");

}