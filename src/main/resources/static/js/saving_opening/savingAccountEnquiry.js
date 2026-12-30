$(document).ready(function () {

    // Load dropdowns when page loads
    loadBranches();
    loadSchemes();

    // Search button click
    $("#btnSearch").click(function (e) {
        e.preventDefault();
        showTableDataOfSearchSaving();
    });

});


/* ================================
   LOAD BRANCH DROPDOWN
================================ */
function loadBranches() {

    $.ajax({
        url: "api/saving/getAllBranch",
        type: "GET",
        success: function (response) {

            $("#branchName").empty();
            $("#branchName").append('<option value="">--SELECT BRANCH--</option>');

            if (response.data && response.data.length > 0) {

                $.each(response.data, function (i, branch) {

                    $("#branchName").append(
                        "<option value='" + branch.id + "'>" + branch.branchName + "</option>"
                    );

                });

            }

        },
        error: function () {
            console.log("Branch load error");
        }
    });

}


/* ================================
   LOAD SCHEME DROPDOWN
================================ */
function loadSchemes() {

    $.ajax({
        url: "api/saving/getAllSchemes",
        type: "GET",
        success: function (response) {

            $("#schemeName").empty();
            $("#schemeName").append('<option value="">--SELECT SCHEME--</option>');

            if (response.data && response.data.length > 0) {

                $.each(response.data, function (i, scheme) {

                    $("#schemeName").append(
                        "<option value='" + scheme.id + "'>" + scheme.schemeName + "</option>"
                    );

                });

            }

        },
        error: function () {
            console.log("Scheme load error");
        }
    });

}


/* ================================
   SEARCH SAVING ACCOUNT
================================ */
function showTableDataOfSearchSaving() {

    var branchId = $("#branchName").val() || null;
    var fDate = $("#fDate").val() || null;
    var toDate = $("#tDate").val() || null;
    var customerName = $("#accHolderName").val() || null;
    var accountNo = $("#accountNo").val() || null;
    var memberCode = $("#memberCode").val() || null;
    var advisorCode = $("#advisorCode").val() || null;
    var schemeId = $("#schemeName").val() || null;

    // Date validation
    if (fDate && toDate && fDate > toDate) {
        alert("From Date cannot be greater than To Date");
        return;
    }

    $.ajax({
        url: "api/saving/searchSavingAccount",
        type: "GET",

        data: {
            branchId: branchId,
            fDate: fDate,
            toDate: toDate,
            customerName: customerName,
            accountNo: accountNo,
            memberCode: memberCode,
            advisorCode: advisorCode,
            schemeId: schemeId
        },

        success: function (res) {

            $("#tableBody").empty();

            if (!res.data || res.data.length === 0) {

                $("#tableBody").append(
                    "<tr><td colspan='12' style='text-align:center;'>No Data Found</td></tr>"
                );

                return;
            }

            $.each(res.data, function (i, acc) {

                var row = "<tr>" +
                    "<td>" + (acc.id || "") + "</td>" +
                    "<td>" + (acc.openingDate || "") + "</td>" +
                    "<td>" + (acc.branchName || "") + "</td>" +
                    "<td>" + (acc.accountNo || "") + "</td>" +
                    "<td>" + (acc.searchMemberCode || "") + "</td>" +
                    "<td>" + (acc.customerName || "") + "</td>" +
                    "<td>" + (acc.mobileNo || "") + "</td>" +
                    "<td>" + (acc.jointName || "") + "</td>" +
                    "<td>" + (acc.sbPlan || "") + "</td>" +
                    "<td>" + (acc.openingAmount || "") + "</td>" +
                    "<td>" + (acc.remarks || "") + "</td>" +
                    "<td>" + (acc.sbPlan || "") + "</td>" +
                    "</tr>";

                $("#tableBody").append(row);

            });

        },

        error: function () {

            alert("Error loading data");

        }

    });

}