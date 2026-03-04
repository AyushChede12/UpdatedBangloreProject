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

	    var branchId = $('#branchName').val();
	    var customerId = $('#customerId').val().trim();
	    var customerName = $('#customerName').val().trim();
	    var fromDate = $('#fromDate').val();
	    var toDate = $('#toDate').val();

	    if (!branchId) {
	        alert('Please select branch.');
	        return;
	    }

	    if (!customerId) {
	        alert('Please enter Customer ID.');
	        return;
	    }

	    if (!customerName) {
	        alert('Please enter Customer Name.');
	        return;
	    }

	    if (!fromDate) {
	        alert('Please select From Date.');
	        return;
	    }

	    if (!toDate) {
	        alert('Please select To Date.');
	        return;
	    }

	    if (fromDate > toDate) {
	        alert('From Date cannot be greater than To Date.');
	        return;
	    }

	    $.ajax({
	        url: '/api/customer/searchCustomer',
	        type: 'GET',
	        data: {
	            branchId: branchId,
	            customerId: customerId,
	            customerName: customerName,
	            fromDate: fromDate,
	            toDate: toDate
	        },
	        success: function (response) {
	            // your existing success code
	        }
	    });
	}
});