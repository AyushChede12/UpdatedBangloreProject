$(document).ready(function () {

    /* 🔹 Load Customers into Dropdown */
    $.ajax({
        type: "GET",
        url: "/api/customer/getAadharCustomers",
        success: function (data) {
            console.log("Loaded Customers:", data); // Debug
            const $dropdown = $("#selectByCode").empty()
                .append('<option value="">--SELECT CUSTOMER CODE--</option>');

            // Populate dropdown
            data.forEach(function(c) {
                $dropdown.append('<option value="' + c.customerId + '">' + c.customerId + "-" + c.customerName+ '</option>');
            });
        },
        error: function () {
            alert("❌ Failed to load customers.");
        }
    });

    /* 🔹 Fetch Customer Data on Selection */
    $("#selectByCode").on("change", function () {
        const customerId = $(this).val();
        if (!customerId) return;

        $.ajax({
            type: "POST",
            url: "/api/customer/fetchByCustomerId",
            contentType: "application/json",
            data: JSON.stringify({ customerId }),
            success: function (data) {
                const c = Array.isArray(data) ? data[0] : data;
                if (!c) return alert("❌ Customer not found.");

                // Fill form fields
                $("#customerName").val(c.customerName || "");
                $("#customerId").val(c.customerId || "");
                $("#mobileNo").val(c.mobileNo || "");
                $("#emailId").val(c.emailId || "");
                $("#aadharNo").val(c.aadharNo || "");
                $("#registrationDate").val(c.registrationDate || "");
                $("#panNo").val(c.panNo || "");
                $("#voterNo").val(c.voterNo || "");

                // Image previews
                $("#previewPhoto").attr("src", c.photo ? "/upload/" + c.photo : "");
                $("#previewSignature").attr("src", c.signature ? "/upload/" + c.signature : "");

				
                // Update Verify Button
				const $btn = $("#completeVerify");

				// Remove any previous color class
				$btn.removeClass("btn-success btn-danger");

				// Add the correct color class
				if (c.verified === true) {
				    $btn.addClass("btn-success")
				        .text("✔ VERIFIED")
				        .prop("disabled", true);
				} else {
				    $btn.addClass("btn-danger")
				        .text("CLICK HERE TO VERIFY COMPLETE")
				        .prop("disabled", false);
				}


            },
            error: function () {
                alert("❌ Error fetching customer details.");
            }
        });
    });

    /* 🔹 Complete Verify Button */
    $("#completeVerify").on("click", function () {
        const customerId = $("#customerId").val();
        if (!customerId) return alert("⚠ Please select a customer first.");

        $.ajax({
            type: "POST",
            url: "/api/customer/verifyCustomer",
            contentType: "application/json",
            data: JSON.stringify({ customerId }),
			success: function (data) {
			    const c = Array.isArray(data) ? data[0] : data;
			    if (!c) return alert("❌ Customer not found.");

				const $btn = $("#completeVerify");

				// Remove any previous color class
				$btn.removeClass("btn-success btn-danger");

				// Add the correct color class
				if (c.verified === true) {
				    $btn.addClass("btn-success")
				        .text("✔ VERIFIED")
				        .prop("disabled", true);
				} else {
				    $btn.addClass("btn-danger")
				        .text("CLICK HERE TO VERIFY COMPLETE")
				        .prop("disabled", false);
				}

			},
            error: function () {
                alert("❌ Server error during verification.");
            }
        });
    });

});
