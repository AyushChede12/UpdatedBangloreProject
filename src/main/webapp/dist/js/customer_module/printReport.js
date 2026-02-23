$(document).ready(function ()
 {
    // Load branches and set default dates
    loadBranches();
    setCurrentDate();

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

    // Set current date in From and To fields
    function setCurrentDate() {
        let today = new Date();
        let year = today.getFullYear();
        let month = String(today.getMonth() + 1).padStart(2, '0');
        let day = String(today.getDate()).padStart(2, '0');
        let formattedDate = `${year}-${month}-${day}`;

        $('#fromDate').val(formattedDate);
        $('#toDate').val(formattedDate);
    }

    // Fetch and populate table based on branch and date
	function searchThroughSearchBox123() {
	    var branchName = $('#branchName option:selected').text(); // send branchName string

	    if (!branchName) {
	        alert('Please select a branch.');
	        return;
	    }

	    $.ajax({
	        url: '/api/customer/getCustomerByBranchAndDate',
	        type: 'GET',
	        data: { branchName: branchName },
	        success: function (response) {
	            var tableBody = $('#tableBody');
	            tableBody.empty();

	            if (response && response.length > 0) {
	                $.each(response, function (index, customer) {
	                    tableBody.append(`
	                        <tr>
	                            <td>${index + 1}</td>
	                            <td>${customer.customerName}</td>
	                            <td>${customer.dob}</td>
	                            <td>${customer.relativeName}</td>
	                            <td>${customer.address}</td>
	                            <td>${customer.mobileNo}</td>
	                            <td>${customer.aadharNo}</td>
	                            <td>${customer.pan}</td>
	                            <td><a href="/print/${customer.id}" target="_blank">Print</a></td>
	                        </tr>
	                    `);
	                });
	            } else {
	                tableBody.append('<tr><td colspan="9" class="text-center">No records found.</td></tr>');
	            }
	        },
	        error: function (error) {
	            console.error('Error fetching search results:', error);
	        }
	    });
	}
});