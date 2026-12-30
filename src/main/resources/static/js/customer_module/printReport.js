$(document).ready(function ()
 {
    // Load branches and set default dates
    loadBranches();

    // Search button click handler
    $('#btnSearch').on('click', function () 
	{
        searchThroughSearchBox123();
    });

    // Load all branches into dropdown
    function loadBranches() {
        $.ajax({
            url: '/api/customization/getAllBranchMaster',
            type: 'GET',
            success: function (response) {
                var dropdown = $('#branchName');
                dropdown.empty();
                dropdown.append('<option value="">---SELECT BRANCH---</option>');

                $.each(response.data, function (index, branch) {
                    dropdown.append($('<option>', {
                        value: branch.id,
                        text: branch.branchName
                    }));
                });
            },
            error: function (error) {
                console.error("Error loading branches:", error);
            }
        });
    }

 
    // Fetch and populate table based on branch and date
	function searchThroughSearchBox123() {

	    var branchName = $('#branchName option:selected').text();
	    var fromDate = $('#fromDate').val();
	    var toDate = $('#toDate').val();

	    if (!branchName) {
	        alert('Please select a branch.');
	        return;
	    }

	    if (!fromDate || !toDate) {
	        alert('Please select date range.');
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

	            var tableBody = $('#printReportTableBody');
	            tableBody.empty();

	            if (response && response.length > 0) {

	                $.each(response, function (index, customer) {

	                    tableBody.append(`
	                        <tr>
	                            <td>${index + 1}</td>
								<td>${customer.customerId}</td>
	                            <td>${customer.customerName}</td>
	                            <td>${customer.registrationDate}</td>
	                            <td>${customer.address}</td>
								<td>${customer.dob}</td>
	                            <td>${customer.mobileNo}</td>
	                            <td>${customer.aadharNo}</td>
	                            <td>${customer.panNo}</td>
	                            <td>
	                                <a href="/print/${customer.id}" target="_blank">
	                                    <i class="fa fa-print"></i>
	                                </a>
	                            </td>
	                        </tr>
	                    `);

	                });

	            } else {

	                tableBody.append(
	                    '<tr><td colspan="10" class="text-center">No records found.</td></tr>'
	                );

	            }
	        },
	        error: function (error) {
	            console.error('Error fetching search results:', error);
	        }
	    });
	}
});