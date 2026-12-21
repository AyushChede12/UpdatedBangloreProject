$(document).ready(function () {

    loadBranches();

    // LOAD BRANCH DROPDOWN
    function loadBranches() {

        $.ajax({
            url: '/api/customization/getAllBranchMaster',
            type: 'GET',

            success: function (response) {

                var dropdown = $('#branchName');

                dropdown.empty();

                dropdown.append(
                    '<option value="">---SELECT BRANCH---</option>'
                );

                $.each(response.data, function (index, branch) {

                    dropdown.append(
                        $('<option>', {
                            value: branch.branchName,
                            text: branch.branchName
                        })
                    );

                });
            },

            error: function (error) {
                console.log("Error loading branches:", error);
            }
        });
    }

    // CUSTOMER SEARCH
    window.searchThroughSearchBox123 = function () {

        var branchName = $('#branchName').val();
        var fromDate = $('#fDate').val();
        var toDate = $('#tDate').val();

        if (branchName === "") {
            alert("Please select branch");
            return;
        }

        if (fromDate === "" || toDate === "") {
            alert("Please select From Date and To Date");
            return;
        }

        $.ajax({

            url: '/api/customer/getCustomerByBranchAndDate',

            type: 'GET',

            data: {
                branchName: branchName,
                fromDate: fromDate,
                toDate: toDate
            },

            success: function (response) {

                var tableBody = $('#tableBody');

                tableBody.empty();

                if (!response || response.length === 0) {

                    tableBody.append(
                        '<tr><td colspan="9" style="text-align:center;">No Customer Found</td></tr>'
                    );

                    return;
                }

                $.each(response, function (index, customer) {

                    var row = `
                        <tr>
                            <td>${index + 1}</td>

                            <td>${escapeHtml(customer.customerName || '')}</td>

                            <td>${escapeHtml(customer.dob || '')}</td>

                            <td>${escapeHtml(customer.relativeName || '')}</td>

                            <td>${escapeHtml(customer.address || '')}</td>

                            <td>${escapeHtml(customer.mobileNo || '')}</td>

                            <td>${escapeHtml(customer.aadharNo || '')}</td>

                            <td>${escapeHtml(customer.panNo || '')}</td>

                            <td>
                                <a href="/print/${customer.id}"
                                   target="_blank"
                                   class="btn btn-primary btn-sm"
                                   title="Print Customer Details">

                                    <i class="fa fa-print"></i>

                                </a>
                            </td>

                        </tr>
                    `;

                    tableBody.append(row);

                });

            },

            error: function (error) {

                console.log("Customer search error:", error);

                alert("Unable to fetch customer records.");

            }

        });

    };

    // HTML ESCAPE
    function escapeHtml(value) {

        return $('<div>').text(value).html();

    }

});