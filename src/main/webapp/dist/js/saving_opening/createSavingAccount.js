$(document).ready(function () {

    /* 🔹 Set Opening Date = Today */
    let today = new Date().toISOString().split('T')[0];
    $("#openingDate").val(today);

    /* 🔹 Load Customers */
    $.ajax({
        type: "GET",
        url: "/api/saving/fetchAllCustomer",
        success: function (response) {

            const $dropdown = $("#searchMemberCode").empty()
                .append('<option value="">--SELECT MEMBER CODE--</option>');

            response.data.forEach(function (c) {

                $dropdown.append(
                    '<option value="' + c.customerNo + '">' +
                    c.customerNo + ' - ' + c.customerName +
                    '</option>'
                );

            });

        }
    });

    /* 🔹 Load Relations */
    $.ajax({
        type: "GET",
        url: "/api/customization/getAllRelation",
        success: function (response) {

            const $relationDropdown = $("#jointRelation").empty()
                .append('<option value="">--SELECT RELATION--</option>');

            response.data.forEach(function (rel) {

                $relationDropdown.append(
                    '<option value="' + rel.relationName + '">' +
                    rel.relationName +
                    '</option>'
                );

            });

        }
    });

    /* 🔹 Fetch Customer Data */
    $("#searchMemberCode").on("change", function () {

        const customerNo = $(this).val();
        if (!customerNo) return;

        $.ajax({
            type: "GET",
            url: "/api/saving/fetchCustomer/" + customerNo,

            success: function (response) {

                const c = response.data;

                if (!c) {
                    alert("Member not found");
                    return;
                }

                $("#customerName").val(c.customerName || "");
                $("#dob").val(c.dob || "");
                $("#age").val(c.age || "");
                $("#phoneno").val(c.mobileNo || "");
                $("#address").val(c.address || "");
                $("#district").val(c.district || "");
                $("#state").val(c.state || "");
                $("#pinCode").val(c.pinCode || "");

                $("#nomineeName").val(c.nomineeName || "");
                $("#nomineeRelation").val(c.nomineeRelation || "");
                $("#nomineeAge").val(c.nomineeAge || "");

                $("#relativeName").val(
                    (c.relativeName || "") + " (" + (c.relativeRelation || "") + ")"
                );

                $("#openingFees").val(c.customerFees || "");

                $("#branchName").val(c.branchName || "");

            }

        });

    });
	
	/* 🔹 SAVE SAVING ACCOUNT */
	$("#createSavingAccountForm").on("submit", function (e) {

	    e.preventDefault();

	    let savingAccountData = {

	        openingDate: $("#openingDate").val(),
	        customerNo: $("#searchMemberCode").val(),
	        customerName: $("#customerName").val(),
	        dob: $("#dob").val(),
	        age: $("#age").val(),
	        mobileNo: $("#phoneno").val(),

	        relativeName: $("#relativeName").val(),

	        nomineeName: $("#nomineeName").val(),
	        nomineeAge: $("#nomineeAge").val(),
	        nomineeRelation: $("#nomineeRelation").val(),

	        address: $("#address").val(),
	        district: $("#district").val(),
	        state: $("#state").val(),
	        pinCode: $("#pinCode").val(),

	        branchName: $("#branchName").val(),

	        modeOfOperation: $("#modeOfOperation").val(),

	        jointCode: $("#jointCode").val(),
	        jointName: $("#jointName").val(),
	        jointRelation: $("#jointRelation").val(),

	        sbPlan: $("#sbPlan").val(),

	        openingAmount: $("#openingAmount").val(),

	        advisorCode: $("#advisorCode").val(),
	        advisorName: $("#advisorName").val(),

	        openingFees: $("#openingFees").val(),

	        paymentMode: $("#paymentMode").val(),
	        remarks: $("#remarks").val(),

	        isActive: $("#chkisactive").is(":checked"),
	        smsSend: $("#chkisSms").is(":checked"),
	        debitCardIssue: $("#chkdebitcard").is(":checked")
	    };

	    $.ajax({

	        url: "/api/saving/saveSavingAccount",
	        type: "POST",
	        contentType: "application/json",
	        data: JSON.stringify(savingAccountData),

	        success: function (response) {

	            if (response.status === 200 || response.status === 201) {

	                alert("Saving Account Created Successfully");

	                $("#createSavingAccountForm")[0].reset();

	                // optional redirect
	                // window.location.href="/savingAccountList";

	            } else {

	                alert(response.message);
	            }
	        },

	        error: function (error) {

	            console.error(error);
	            alert("Error saving account");

	        }

	    });

	});

});