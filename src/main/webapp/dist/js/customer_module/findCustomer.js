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


  
	function searchThroughSearchBox123() {

	    var branchName = $('#branchName option:selected').text();
	    var customerId = $('#customerId').val().trim();
	    var customerName = $('#customerName').val().trim();
	    var fromDate = $('#fromDate').val();   // NEW
	    var toDate = $('#toDate').val();       // NEW

	    // Validation: at least one filter must be entered
	    if (!branchName && !customerId && !customerName && !fromDate && !toDate) {
	        alert('Please enter at least one search criteria.');
	        return;
	    }

	    $.ajax({
	        url: '/api/customer/searchCustomer',
	        type: 'GET',
	        data: {
	            branchName: branchName,
	            customerId: customerId,
	            customerName: customerName,
	            fromDate: fromDate,   // NEW
	            toDate: toDate        // NEW
	        },
	        success: function (response) {

	            var tableBody = $('#findCustomerTableBody');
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
	                            <td>${customer.mobileNo}</td>
	                            <td>${customer.aadharNo}</td>
	                            <td>${customer.nomineeName}</td>
	                            <td>${customer.nomineeMobileNo}</td>
	                        </tr>
	                    `);
	                });

	            } else {
	                tableBody.append('<tr><td colspan="8" class="text-center">No records found.</td></tr>');
	            }
	        },
	        error: function (error) {
	            console.error('Error fetching search results:', error);
	        }
	    });
	}
	
});