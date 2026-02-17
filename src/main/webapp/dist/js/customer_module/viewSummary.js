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
                        text: customer.id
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

            $('#id').val(data.id);
            $('#memberName').val(data.customerName);
            $('#registrationDate').val(data.registrationDate);
            $('#relativeName').val(data.relativeName);
            $('#address').val(data.address);
            $('#pinCode').val(data.pinCode);
            $('#state').val(data.state);
            $('#mobileNo').val(data.mobileNo);
            $('#aadharNo').val(data.aadharNo);
            $('#pan').val(data.panNo);
            $('#nomineeName').val(data.nomineeName);
            $('#emailId').val(data.emailId);
            $('#dob').val(data.dob);
            $('#age').val(data.age);
            $('#bankCode').val(data.bankCode);
            $('#gender').val(data.gender);

        },
        error: function (error) {
            console.log("Error loading details:", error);
        }
    });
}
