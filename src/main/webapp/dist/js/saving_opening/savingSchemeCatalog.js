$(document).ready(function () {

    fetchAllSchemes();

    // SAVE OR UPDATE
    $("#saveSchemeBtn").off("click").on("click", function () {

        const schemeData = {
            id: $("#id").val() || null,
            schemeName: $("#schemeName").val(),
            annualROI: $("#annualROI").val(),
            minOpeningAmount: $("#minOpeningAmount").val(),
            monthlyAvgBal: $("#monthlyAvgBal").val(),
            lockInBalance: $("#lockInBalance").val(),
            smsCharges: $("#smsCharges").val(),
            smsInterval: $("#smsInterval").val(),
            freeIfscCollectionpm: $("#freeIfscCollectionpm").val(),
            freeTransferspm: $("#freeTransferspm").val(),
            singleTxnLimit: $("#singleTxnLimit").val(),
            dailyMaxLimit: $("#dailyMaxLimit").val(),
            weeklyMaxLimit: $("#weeklyMaxLimit").val(),
            monthlyMaxLimit: $("#monthlyMaxLimit").val(),
            serviceCharges: $("#serviceCharges").val(),
            serviceInterval: $("#serviceInterval").val(),
            cardCharge: $("#cardCharge").val(),
            cardLimitMonthly: $("#cardLimitMonthly").val(),
            cardTotalLimitYearly: $("#cardTotalLimitYearly").val()
        };

        $.ajax({
            type: "POST",
            url: "/api/saving/saveScheme",
            contentType: "application/json",
            data: JSON.stringify(schemeData),

            success: function () {

                const isUpdate = $("#id").val();

                alert(isUpdate
                    ? "Scheme updated successfully!"
                    : "Scheme saved successfully!");

                resetForm();
                fetchAllSchemes();
            },

            error: function (xhr) {
                let msg = "Something went wrong";

                if (xhr.responseJSON && xhr.responseJSON.message) {
                    msg = xhr.responseJSON.message;
                }

                alert(msg);
            }
        });
    });

});


// ============================
// FETCH ALL
// ============================

function fetchAllSchemes() {

    $.ajax({
        type: "GET",
        url: "/api/saving/getAllSchemes",
        success: function (response) {

            if (response.data) {
                populateSchemeTable(response.data);
            }
        },
        error: function () {
            alert("Failed to load scheme data");
        }
    });
}


// ============================
// POPULATE TABLE
// ============================

function populateSchemeTable(schemes) {

    const $tbody = $("#savingSchemeTableBody");
    $tbody.empty();

    $.each(schemes, function (index, s) {

        const row = `
            <tr>
                <td>${index + 1}</td>
                <td>${s.schemeName || ""}</td>
                <td>${s.annualROI || ""}</td>
                <td>${s.minOpeningAmount || ""}</td>
                <td>${s.monthlyAvgBal || ""}</td>
                <td>${s.lockInBalance || ""}</td>
                <td>${s.smsCharges || ""}</td>
                <td>${s.smsInterval || ""}</td>
                <td>${s.freeIfscCollectionpm || ""}</td>
                <td>${s.freeTransferspm || ""}</td>
                <td>${s.singleTxnLimit || ""}</td>
                <td>${s.dailyMaxLimit || ""}</td>
                <td>${s.weeklyMaxLimit || ""}</td>
                <td>${s.monthlyMaxLimit || ""}</td>
                <td>${s.serviceCharges || ""}</td>
                <td>${s.serviceInterval || ""}</td>
                <td>${s.cardCharge || ""}</td>
                <td>${s.cardLimitMonthly || ""}</td>
                <td>${s.cardTotalLimitYearly || ""}</td>
                <td>
				<button class="btn btn-xs btn-success"
				    onclick="editScheme(${s.id})">Edit</button>

				<button class="btn btn-xs btn-danger"
				    onclick="deleteScheme(${s.id})">Delete</button>
                </td>
            </tr>
        `;

        $tbody.append(row);
    });
}


// ============================
// DELETE
// ============================

function deleteScheme(id) {

    if (!confirm("Are you sure you want to delete this scheme?")) {
        return;
    }

    $.ajax({
        type: "POST",
        url: "/api/saving/deleteSchemeById/" + id,
        success: function (response) {
            alert(response.message || "Scheme deleted successfully!");
            fetchAllSchemes();
        },
        error: function () {
            alert("Failed to delete scheme");
        }
    });
}


// ============================
// RESET
// ============================

function resetForm() {

    $("#savingSchemeForm")[0].reset();
    $("#id").val("");
    $("#saveSchemeBtn").text("Save");
}