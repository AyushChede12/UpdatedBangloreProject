$(document).ready(function () {

    // Load all schemes on page load
    fetchAllSchemes();

    // ============================
    // SAVE OR UPDATE
    // ============================
    $("#saveSchemeBtn").off("click").on("click", function (e) {

        e.preventDefault(); // prevent form refresh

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

    // ============================
    // EDIT BUTTON CLICK (Event Delegation)
    // ============================
   $(document).on("click", ".editBtn", function () 
   {
	
        const id = $(this).data("id");
		alert(id);
        editScheme(id);
		
    });
	
	

    // ============================
    // DELETE BUTTON CLICK
    // ============================
    $(document).on("click", ".deleteBtn", function () {
		
        const id = $(this).data("id");
        deleteScheme(id);
    });

});


// ============================
// FETCH ALL SCHEMES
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
                    <button class="btn btn-xs btn-success editBtn"
                        data-id="${s.id}">Edit</button>

                    <button class="btn btn-xs btn-danger deleteBtn"
                        data-id="${s.id}">Delete</button>
                </td>
            </tr>
        `;

        $tbody.append(row);
    });
}


// ============================
// EDIT SCHEME
// ============================
function editScheme(id) {
	alert(id);

    $.ajax({
        type: "GET",
        url: "/api/saving/getSchemeById/" + id,
		
		
		success: function (response) {

		    console.log("FULL RESPONSE:", response);
		    console.log("TYPE:", typeof response);

		    const s = response.data;

		    console.log("DATA OBJECT:", s);

		    alert("Reached here");  // Check if this runs
		},

        error: function () {
            alert("Failed to fetch scheme details");
        }
    });
}


// ============================
// DELETE SCHEME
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
// RESET FORM
// ============================
function resetForm() {

    $("#savingSchemeForm")[0].reset();
    $("#id").val("");
    $("#saveSchemeBtn").text("Save");
}