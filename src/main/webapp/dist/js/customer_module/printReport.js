$(document).ready(function () {

    loadBranches();

    function loadBranches() {

        $.ajax({
            url: '/api/customization/getAllBranchMaster',
            type: 'GET',
            success: function (response) {

                var dropdown = $('#branchName');
                dropdown.empty();
                dropdown.append('<option value="">---SELECT BRANCH---</option>');

                // 🔥 IMPORTANT CHANGE HERE
                $.each(response.data, function (index, branch) {
                    dropdown.append(
                        $('<option>', {
                            value: branch.id,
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
});