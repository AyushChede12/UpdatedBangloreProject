$(document).ready(function () {

    console.log("JS Loaded ✅");

    // Load branches on page load
    loadBranches();

    // Search button click
    $('#btnSearch').on('click', function () {
        console.log("Search Button Clicked ✅");
        searchThroughSearchBox123();
    });

    // ===============================
    // LOAD BRANCHES
    // ===============================
    function loadBranches() {
        $.ajax({
            url: '/api/customization/getAllBranchMaster',
            type: 'GET',
            success: function (response) {

                console.log("Branches Loaded:", response);

                var dropdown = $('#branchName');
                dropdown.empty();
                dropdown.append('<option value="">---SELECT BRANCH---</option>');

                $.each(response.data, function (index, branch) {
                    dropdown.append($('<option>', {
                        value: branch.id,              // ID
                        text: branch.branchName        // NAME
                    }));
                });
            },
            error: function (error) {
                console.error("Error loading branches:", error);
            }
        });
    }

    // ===============================
    // SEARCH FUNCTION
    // ===============================
    function searchThroughSearchBox123() {

        // ✅ IMPORTANT FIX
        var branchName = $('#branchName option:selected').text();

        var customerId = ($('#customerId').val() || '').trim();
        var customerName = ($('#customerName').val() || '').trim();
        var fromDate = $('#fromDate').val();
        var toDate = $('#toDate').val();

        console.log("Search Params:", {
            branchName, customerId, customerName, fromDate, toDate
        });

        // ===============================
        // VALIDATION
        // ===============================
        if (!branchName || branchName === "---SELECT BRANCH---") {
            alert('Please select branch.');
            return;
        }

        if (!customerId && !customerName) {
            alert('Enter Customer ID or Name.');
            return;
        }

        if (fromDate && toDate && fromDate > toDate) {
            alert('From Date cannot be greater than To Date.');
            return;
        }

        // ===============================
        // AJAX CALL
        // ===============================
        $.ajax({
            url: '/api/customer/searchCustomer',
            type: 'GET',
            data: {
                branchName: branchName,   // ✅ FIXED
                customerId: customerId,
                customerName: customerName,
                fromDate: fromDate,
                toDate: toDate
            },
            success: function (response) {

                console.log("API Response:", response);

                var tableBody = $('#findCustomerTableBody');
                tableBody.empty();

                if (!response || response.length === 0) {
                    tableBody.append('<tr><td colspan="9" style="text-align:center;">No data found</td></tr>');
                    return;
                }

                $.each(response, function (index, cust) {

                    var row = `<tr>
                        <td>${index + 1}</td>
                        <td>${cust.customerId || ''}</td>
                        <td>${cust.customerName || ''}</td>
                        <td>${cust.registrationDate || ''}</td>
                        <td>${cust.address || ''}</td>
                        <td>${cust.mobileNo|| ''}</td>
                        <td>${cust.aadharNo || ''}</td>
                        <td>${cust.nomineeName || ''}</td>
                        <td>${cust.nomineeMobileNo || ''}</td>
                    </tr>`;

                    tableBody.append(row);
                });
            },
            error: function (err) {
                console.error("Search Error:", err);
                alert("Search failed!");
            }
        });
    }

});