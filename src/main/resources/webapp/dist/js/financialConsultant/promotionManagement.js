
$(document).ready(function () {

    // 1. Load all Financial Consultant Codes
    selectCodeOfAdvisor();

    // 2. When Financial Code is selected
    $("#financialCode").on("change", function () {

        var code = $(this).val();

        if (code !== "") {

            $.ajax({
                url: "/api/financial/getByFinancialCode",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify({
                    financialCode: code
                }),

                success: function (response) {

                    console.log("Consultant Details:", response);

                    if (response && response.data) {

                        var data = response.data;

                        $("#Branch").val(data.branchName || "");
                        $("#oldPosition").val(data.position || "");

                    } else {
                        alert("Consultant details not found.");
                    }
                },

                error: function (xhr) {

                    console.log("Error:", xhr.responseText);

                    alert("Unable to fetch consultant details.");
                }
            });

        } else {

            $("#Branch").val("");
            $("#oldPosition").val("");
        }
    });

});


// 3. Load Financial Consultant List
function selectCodeOfAdvisor() {

    $.ajax({

        url: "/api/financial/getAllConsultants",
        type: "GET",

        success: function (response) {

            console.log("Consultant List:", response);

            var list = response.data || [];

            $("#financialCode").empty();

            $("#financialCode").append(
                '<option value="">SELECT CODE</option>'
            );

            $.each(list, function (index, item) {

                $("#financialCode").append(
                    '<option value="' + item.financialCode + '">' +
                    item.financialCode + ' - ' +
                    item.financialName +
                    '</option>'
                );

            });

        },

        error: function (xhr) {

            console.log("Error:", xhr.responseText);

            alert("Unable to load Financial Codes.");
        }

    });

}
