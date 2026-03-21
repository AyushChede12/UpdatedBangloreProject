$(document).ready(function () {

    /* 🔹 Set Opening Date = Today */
    let today = new Date().toISOString().split('T')[0];
    $("#openingDate").val(today);


    /* 🔹 Load Customers */
    $.ajax({
        type: "GET",
        url: "/api/saving/fetchAllCustomer",
        success: function (response) {

            const $dropdown = $("#searchMemberCode");
            $dropdown.empty();
            $dropdown.append('<option value="">--SELECT MEMBER CODE--</option>');

            response.data.forEach(function (c) {
                $dropdown.append(
                    '<option value="' + c.customerNo + '">' +
                    c.customerNo + ' - ' + c.customerName +
                    '</option>'
                );
            });

        },
        error: function () {
            alert("Failed to load customers");
        }
    });


    /* 🔹 Load Relations */
    $.ajax({
        type: "GET",
        url: "/api/customization/getAllRelation",
        success: function (response) {

            const $relationDropdown = $("#jointRelation");
            $relationDropdown.empty();
            $relationDropdown.append('<option value="">--SELECT RELATION--</option>');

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
                    alert("Customer not found");
                    return;
                }

                $("#customerName").val(c.customerName || "");
                $("#dob").val(c.dob || "");
                $("#age").val(c.age || "");
                $("#mobileNo").val(c.mobileNo || "");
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

            },
            error: function () {
                alert("Failed to fetch customer details");
            }

        });

    });


    /* 🔹 SAVE SAVING ACCOUNT */
    $("#createSavingAccountForm").on("submit", function (e) {

        e.preventDefault();

        /* Validation */
        if ($("#searchMemberCode").val() === "") {
            alert("Please select Member Code");
            return;
        }

        if ($("#openingAmount").val() === "") {
            alert("Please enter Opening Amount");
            return;
        }

		let savingAccountData = {

		    openingDate: $("#openingDate").val(),

		    searchMemberCode: $("#searchMemberCode").val(),   // ✅ correct

		    customerName: $("#customerName").val(),
		    dob: $("#dob").val(),
		    age: $("#age").val(),
		    mobileNo: $("#mobileNo").val(),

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

		   sbPlan: $("#sbPlan option:selected").text(),
		    openingAmount: $("#openingAmount").val(),

		    advisorCode: $("#advisorCode").val(),
		    advisorName: $("#advisorName").val(),

		    openingFees: $("#openingFees").val(),

		    paymentMode: $("#paymentMode").val(),
		    remarks: $("#remarks").val(),

		    chkisactive: $("#chkisactive").is(":checked") ? "ON" : "OFF",
		    chkisSms: $("#chkisSms").is(":checked") ? "ON" : "OFF",
		    chkdebitcard: $("#chkdebitcard").is(":checked") ? "ON" : "OFF"
		};

        $.ajax({

            url: "/api/saving/saveSavingAccount",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify(savingAccountData),

            success: function (response) {

                if (response.status === 200 || response.status === 201) {

                 alert("Saving Account Created Successfully\nAccount No: " + response.data.accountNo);
                    $("#createSavingAccountForm")[0].reset();

                } else {
                    alert(response.message);
                }

            },

            error: function () {

                alert("Error saving account");

            }

        });

    });

});