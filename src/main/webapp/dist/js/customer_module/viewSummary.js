$(document).ready(function () {
    loadCustomers();

    $('#selectByCode').change(function () {
        var customerId = $(this).val();
        if (customerId !== "") {
            loadCustomerDetails(customerId);
        }
    });
});


// 🔹 Load Customer IDs in Dropdown
function loadCustomers() {
    $.ajax({
        url: '/api/customer/getAllCustomers',
        type: 'GET',
        success: function (data) {

            var dropdown = $('#selectByCode');
            dropdown.empty();
            dropdown.append('<option value="">SELECT CUSTOMER CODE</option>');

            $.each(data, function (index, customer) {
                dropdown.append(
                    $('<option>', {
                        value: customer.id,
                        text: customer.customerId + "-" +customer.customerName
                    })
                );
            });

        },
        error: function (error) {
            console.log("Error fetching customers:", error);
        }
    });
}


// 🔹 Load Full Customer Details
function loadCustomerDetails(id) {

    $.ajax({
        url: '/api/customer/getClientById/' + id,
        type: 'GET',
        success: function (data) {

            $('#customerId').val(data.customerId);
            $('#customerName').val(data.customerName);
            $('#registrationDate').val(data.registrationDate);
            $('#relativeName').val(data.relativeName);
            $('#address').val(data.address);
            $('#pinCode').val(data.pinCode);
            $('#state').val(data.state);
            $('#mobileNo').val(data.mobileNo);
            $('#aadharNo').val(data.aadharNo);
            $('#panNo').val(data.panNo);
            $('#nomineeName').val(data.nomineeName);
            $('#emailId').val(data.emailId);
            $('#dob').val(data.dob);
            $('#age').val(data.age);
            $('#branchName').val(data.branchName);
            $('#gender').val(data.gender);
			
			var defaultImage = "../images/upload/upload.png";

			$("#previewPhoto").attr("src",
			    data.photo ? "/upload/" + data.photo + "?t=" + new Date().getTime() : defaultImage
			);

			$("#previewSignature").attr("src",
			    data.signature ? "/upload/" + data.signature + "?t=" + new Date().getTime() : defaultImage
			);
        },
        error: function (error) {
            console.log("Error loading details:", error);
        }
    });
}
