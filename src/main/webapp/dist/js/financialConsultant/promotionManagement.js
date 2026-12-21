function selectCodeOfAdvisor() {
    $.ajax({
        url: "/api/financial/getAllConsultants",
        type: "GET",
        success: function (response) {

            var list = response.data; // 
            $("#financialCode").empty();
            $("#financialCode").append('<option value="">SELECT CODE</option>');

            $.each(list, function (index, item) {
                $("#financialCode").append(
                    '<option value="' + item.financialCode + '">' 
                    + item.financialCode + ' - ' + item.financialName +
                    '</option>'
                );
            });
        },
        error: function (error) {
            console.log(error);
        }
    });
	
	$("#updateBtn").click(function(){
		alert("updated successfully");
	})
}

$("#financialCode").change(function () {

    var code = $(this).val();

    if (code !== "") {

        $.ajax({
            url: "/api/financial/getByFinancialCode",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({ financialCode: code }),
            success: function (response) {

                var data = response.data;

                $("#Branch").val(data.branchName);
                $("#oldPosition").val(data.position);

            },
            error: function (error) {
                console.log(error);
            }
        });
    } else {
        $("#Branch").val("");
        $("#oldPosition").val("");
    }
});

