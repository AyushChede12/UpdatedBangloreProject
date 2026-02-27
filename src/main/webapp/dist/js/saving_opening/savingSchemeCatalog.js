$(document).ready(function () {

    // ================= LOAD ALL SCHEMES ON PAGE LOAD =================
    fetchAllSchemes();


    // ================= SAVE SCHEME BUTTON CLICK =================
    $("#saveSchemeBtn").click(function (e) {

        e.preventDefault();   // STOP default submit (very important)

        const schemeData = {
            schemeName: $("#schemeName").val(),
            annualROI: $("#annualROI").val(),
            minOpeningAmount: $("#minOpeningAmount").val(),
            monthlyAvgBal: $("#monthlyAvgBal").val(),
            lockInbalance: $("#lockInbalance").val(),
            smsCharges: $("#smsCharges").val(),
            smsInterval: $("#smsInterval").val(),
            freeIfscCollectionpm: $("#freeIfscCollectionpm").val(),
            freeTransferspm: $("#freeTransferspm").val(),
            singleTxnLimit: $("#singleTxnLimit").val(),
            dailyMaxLimit: $("#dailyMAXLimit").val(),
            weeklyMaxLimit: $("#weeklyMAXLimit").val(),
            monthlyMaxLimit: $("#monthlyMAXLimit").val(),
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

            success: function (response) {

                alert(response.message || "Scheme saved successfully!");

                resetForm();
                fetchAllSchemes();
            },

            error: function (xhr) {

                let msg = "Error saving scheme";

                if (xhr.responseJSON && xhr.responseJSON.message) {
                    msg = xhr.responseJSON.message;
                }

                alert(msg);
            }
        });

    });

});


// ================= FETCH ALL SCHEMES =================
function fetchAllSchemes() {

    $.ajax({
        type: "GET",
        url: "/api/saving/getAllSchemes",

        success: function (response) {

            if (response.data) {
                populateTable(response.data);
            }
        },

        error: function () {
            alert("Failed to load schemes");
        }
    });
}


// ================= POPULATE TABLE =================
function populateTable(schemes) {

    const tbody = $("#savingSchemeTableBody");
    tbody.empty();

    $.each(schemes, function (index, s) {

        const row = `
            <tr>
                <td>${index + 1}</td>
                <td>${s.schemeName || ""}</td>
                <td>${s.annualROI || ""}</td>
                <td>${s.minOpeningAmount || ""}</td>
                <td>${s.monthlyAvgBal || ""}</td>
                <td>${s.lockInbalance || ""}</td>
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
            </tr>
        `;

        tbody.append(row);
    });
}


// ================= RESET FORM =================
function resetForm() 
{
    $("#schemeName").val("");
    $("#annualROI").val("");
    $("#minOpeningAmount").val("");
    $("#monthlyAvgBal").val("");
    $("#lockInbalance").val("");
    $("#smsCharges").val("");
    $("#smsInterval").val("");
    $("#freeIfscCollectionpm").val("");
    $("#freeTransferspm").val("");
    $("#singleTxnLimit").val("");
    $("#dailyMAXLimit").val("");
    $("#weeklyMAXLimit").val("");
    $("#monthlyMAXLimit").val("");
    $("#serviceCharges").val("");
    $("#serviceInterval").val("");
    $("#cardCharge").val("");
    $("#cardLimitMonthly").val("");
    $("#cardTotalLimitYearly").val("");
}