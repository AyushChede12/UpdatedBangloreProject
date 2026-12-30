$.ajax({
	url: "api/customization/getAllBranchMaster",   // 👈 your API URL
	type: "GET",
	dataType: "json",
	success: function(response) {

		// If your response is like: response.data = []
		let branchName = response.data;

		$("#branchName").empty();
		$("#branchName").append('<option value="">-- SELECT BRANCH NAME --</option>');

		$.each(branchName, function(index, branch) {
			$("#branchName").append(
				'<option value="' + branch.branchName + '">' + branch.branchName + '</option>'
			);
		});
	},
	error: function() {
		alert("Failed to load Branch Name");
	}
});


// ================= COMMON FORM DATA =================
function buildFormData() {

    let formData = new FormData();

    formData.append("id", $("#id").val());
    formData.append("type", $("#type").val());
    formData.append("branchName", $("#branchName").val());
    formData.append("prefix", $("#prefix").val());
    formData.append("fullName", $("#fullName").val());
    formData.append("dob", $("#dob").val());
    formData.append("founderNo", $("#founderNo").val());
    formData.append("appointmentDate", $("#appointmentDate").val());
    formData.append("relativeName", $("#relativeName").val());
    formData.append("address", $("#address").val());
    formData.append("state", $("#state").val());
    formData.append("district", $("#district").val());
    formData.append("pin", $("#pin").val());
    formData.append("aadharNo", $("#aadharNo").val());
    formData.append("panNo", $("#panNo").val());
    formData.append("mobileNo", $("#mobileNo").val());
    formData.append("emailId", $("#emailId").val());
    formData.append("faceValue", $("#faceValue").val());
    formData.append("shareAmount", $("#shareAmount").val());
    formData.append("noOfShare", $("#noOfShare").val());
    formData.append("paymentMode", $("#paymentMode").val());
    formData.append("chequeNo", $("#chequeNO").val());
    formData.append("chequeDate", $("#chequeDate").val());
    formData.append("deposite", $("#deposite").val());
    formData.append("referenceNo", $("#referenceNo").val());

    // ✅ CORRECT FILE IDs (tujhya JSP nusar)
    let photoFile = $("#photoImg")[0].files[0];
    let signFile = $("#signatureImg")[0].files[0];

    if (photoFile) formData.append("photo", photoFile);
    if (signFile) formData.append("signature", signFile);

    return formData;
}

// ================= SAVE =================
function saveExecutiveFounder() {

    let id = $("#id").val();

    if (id) {
        alert("For update please click UPDATE button");
        return;
    }

    $.ajax({
        url: "/api/customization/addExecutiveFounderData",
        type: "POST",
        data: buildFormData(),
        processData: false,
        contentType: false,

        success: function (res) {
            alert(res.message);
			location.reload();
            $("#myForm")[0].reset();
            $("#id").val("");
        },
        error: function () {
            alert("Error while saving");
        }
    });
}

// ================= UPDATE =================
function updateExecutiveFounder() {

    let id = $("#id").val();

    if (!id) {
        alert("Please select record to update");
        return;
    }

    $.ajax({
        url: "/api/customization/addExecutiveFounderData",
        type: "POST",
        data: buildFormData(),
        processData: false,
        contentType: false,

        success: function (res) {
            alert(res.message);
			location.reload();
            $("#myForm")[0].reset();
            $("#id").val("");
        },
        error: function () {
            alert("Error while updating");
        }
    });
}