$(document).ready(function(){
	
	loadRelation();
	loadBranch();
	loadCategory();
	loadStates();
	
	// ================= LOAD DISTRICT WHEN STATE CHANGES =================
	$('#state').on('change', function () {

	    var selectedState = $(this).val();

	    var districtDropdown = $('#district');
	    districtDropdown.empty();
	    districtDropdown.append('<option value="">--SELECT DISTRICT--</option>');

	    if (selectedState) {

	        $.ajax({
	            url: '/api/customer/getDistrictByState/' + selectedState,
	            type: 'GET',
	            success: function (response) {

	                $.each(response.data, function (index, district) {
	                    districtDropdown.append(
	                        $('<option>', {
	                            value: district,
	                            text: district
	                        })
	                    );
	                });

	            },
	            error: function (error) {
	                console.log("Error loading district:", error);
	            }
	        });
	    }
	});
	
	// ================= LOAD TALUKA WHEN DISTRICT CHANGES =================
	$('#district').on('change', function () {

	    var selectedDistrict = $(this).val();

	    var talukaDropdown = $('#taluka');
	    talukaDropdown.empty();
	    talukaDropdown.append('<option value="">--SELECT TALUKA--</option>');

	    if (selectedDistrict) {

	        $.ajax({
	            url: '/api/customer/getTalukaByDistrict/' + selectedDistrict,
	            type: 'GET',
	            success: function (response) {

	                $.each(response.data, function (index, taluka) {
	                    talukaDropdown.append(
	                        $('<option>', {
	                            value: taluka,
	                            text: taluka
	                        })
	                    );
	                });

	            },
	            error: function (error) {
	                console.log("Error loading taluka:", error);
	            }
	        });
	    }
	});
	
	
	//Get today's date
	const today = new Date();
	const yyyy = today.getFullYear();
	
	const mm = String(today.getMonth()+1).padStart(2,'0');
	const dd = String(today.getDate()).padStart(2,'0');
	
	const formattedDate = `${yyyy}-${mm}-${dd}`;
	  
	//set registration date
	$("#registrationDate").val(formattedDate);
	// ================= AADHAR FIELD SHOW / HIDE =================
	function toggleAadharField() {
	    const auth = String($("#authenticateFor").val() || "").trim().toUpperCase();
	    if (auth === "WITHOUT AADHAR") {
	        $("#aadharField").hide();
	        $("#aadharNo").val("");
	    } else {
	        $("#aadharField").show();
	    }
	}

	$("#authenticateFor").on("change", toggleAadharField);
	toggleAadharField();
	
	//=============================FOR SAVE OR UPDATE====================
	
	$("#customerForm").on("submit", function (e)
	 {
	    e.preventDefault();

	    // ===== BLANK / DUMMY DATA CHECK =====
	    const requiredFields = [
	        ["authenticateFor", "Authenticate For"],
	        ["customerId", "Customer ID"],
	        ["customerNamePrefix", "Prefix"],
	        ["customerName", "Customer Name"],
	        ["registrationDate", "Registration Date"],
	        ["dob", "DOB"],
	        ["address", "Address"],
	        ["state", "State"],
	        ["district", "District"],
	        ["taluka", "Taluka"],
	        ["pinCode", "PIN Code"],
	        ["aadharNo", "Aadhar No"],
	        ["branchName", "Branch Name"],
	        ["mobileNo", "Mobile No"],
	        ["religion", "Religion"],
	        ["category", "Category"],
       	    ["nationality", "Nationality"],
	        ["nomineeName", "Nominee Name"],
	        ["shareAllotedfrom", "Share Allotted From"],
	        ["noOfShares", "No. of Shares"],
	        ["shareAmount", "Share Amount"],
	        ["paymentMode", "Payment Mode"]
	    ];

	    function isEmptyValue(v) {
	        const s = String(v == null ? "" : v).trim();
	        return s === "" || /^--+\s*SELECT/i.test(s) || /^SELECT\s/i.test(s);
	    }

	    const isWithoutAadhar = String($("#authenticateFor").val() || "").trim().toUpperCase() === "WITHOUT AADHAR";

	    for (const pair of requiredFields) {
	        const id = pair[0];
	        const label = pair[1];
	        if (id === "aadharNo" && isWithoutAadhar) {
	            continue;
	        }
	        if (isEmptyValue($("#" + id).val())) {
	            alert("Please fill " + label + ".");
	            $("#" + id).focus();
	            return false;
	        }
	    }

	    if (!/^\d{10}$/.test(String($("#mobileNo").val() || "").trim())) {
	        alert("Mobile No must be 10 digits.");
	        $("#mobileNo").focus();
	        return false;
	    }
	    if (!isWithoutAadhar && !/^\d{12}$/.test(String($("#aadharNo").val() || "").trim())) {
	        alert("Aadhar No must be 12 digits.");
	        $("#aadharNo").focus();
	        return false;
	    }
	    if (!/^\d{6}$/.test(String($("#pinCode").val() || "").trim())) {
	        alert("PIN Code must be 6 digits.");
	        $("#pinCode").focus();
	        return false;
	    }
	    // ===== END BLANK / DUMMY DATA CHECK =====

	    const formData = new FormData(this);
		
	    formData.set("clientStatusIsActive", 
	        $("#clientStatusIsActive").is(":checked") ? "on" : "off");

	    formData.set("chkmobileBanking", 
	        $("#chkmobileBanking").is(":checked") ? "on" : "off");

	    formData.set("chkNetBanking", 
	        $("#chkNetBanking").is(":checked") ? "on" : "off");

	    formData.set("chkSmsSend", 
	        $("#chkSmsSend").is(":checked") ? "on" : "off");

	    formData.set("chkMinor", 
	        $("#chkMinor").is(":checked") ? "on" : "off");


	    $.ajax({
	        type: "POST",
	        url: "/api/customer/addCustomer",
	        data: formData,
	        processData: false,
	        contentType: false,

			success: function (response) {

			const isUpdate = $("#id").val();
			const savedId = (response && response.data && response.data.customerId)
			    ? response.data.customerId : "";

			alert((isUpdate
			    ? "Customer updated successfully!"
			    : "Customer saved successfully!")
			    + (savedId ? "\nCustomer ID: " + savedId : ""));
				
			    // Reset form
				$("#customerForm")[0].reset();
				$("#registrationDate").val(formattedDate);   // add this
				toggleAadharField();

			    $("#id").val("");
			    $("#saveBtn").text("Save");

			    // ✅ Set default upload images again
			    const defaultImg = "/images/upload/upload.png";

			    $("#previewPhoto").attr("src", defaultImg);
			    $("#previewSignature").attr("src", defaultImg);
			    $("#previewAadhar").attr("src", defaultImg);
			    $("#previewPanCard").attr("src", defaultImg);

			    // Clear file inputs
			    $("input[type='file']").val("");

			    fetchAllCustomers();
			},

	        error: function (xhr) {
	            let msg = "Something went wrong";

	            if (xhr.responseJSON && xhr.responseJSON.message) {
	                msg = xhr.responseJSON.message;
	            }

	            alert(msg);
	        }
	    });
	});
	fetchAllCustomers();

});


/*FOR CALCULATING AGE AFTER SELECTING DOB*/
function calculateAge(dobId,ageId) 
{
    const dobValue = document.getElementById(dobId).value;

    if (!dobValue) 
	{
        document.getElementById(ageId).value= "";
        return;
    }

    const dob = new Date(dobValue);
	const today = new Date();
	
	let age = today.getFullYear() - dob.getFullYear();
	const monthDiff = today.getMonth()-dob.getMonth();
	
	if(monthDiff<0 || (monthDiff === 0 && today.getDate() < dob.getDate()))
		{
			age--;
		}
    document.getElementById(ageId).value = age;
}

//==========================================================================
//====================FETCHING RELATIONS FOR DROPDOWN========================
//===========================================================================
function loadRelation()
{
	    $.ajax({
	        url: '/api/customization/getAllRelation',   
	        type: 'GET',
	        success: function (response) {

	            var dropdown = $('#relativeRelation');
	            dropdown.empty();
	            dropdown.append('<option value="">--SELECT RELATIVE RELATION--</option>');

	            $.each(response.data, function (index, data) {
	                dropdown.append(
	                    $('<option>', {
	                        value: data.relationName,   
	                        text: data.relationName 
	                    })
	                );
	            });
	        },
	        error: function (error) {
	            console.log("Error loading relation:", error);
	        }
	    });
	
}

//==========================================================================
//====================FETCHING CASTE & CAATEGORY FOR DROPDOWN========================
//===========================================================================
function loadCategory() {
    $.ajax({
        url: '/api/customization/getAllCategory',
        type: 'GET',
        success: function (response) {

            var dropdown = $('#category');
            dropdown.empty();
            dropdown.append('<option value="">--SELECT CATEGORY--</option>');

            let uniqueCategories = new Set();

            $.each(response.data, function (index, item) {
                uniqueCategories.add(item.categoryName);
            });

            uniqueCategories.forEach(function (category) {
                dropdown.append(
                    $('<option>', {
                        value: category,
                        text: category
                    })
                );
            });
        }
    });
}

//==========================================================================
//====================FETCHING BRANCHES========================
//===========================================================================
function loadBranch()
{
	    $.ajax({
	        url: '/api/customization/getAllBranchMaster',   
	        type: 'GET',
	        success: function (response) {

	            var dropdown = $('#branchName');
	            dropdown.empty();
	            dropdown.append('<option value="">--SELECT BRANCH--</option>');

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
	            console.log("Error loading branch:", error);
	        }
	    });
	
}

//============================================================
//======================FETCHING STATES=======================
//============================================================
function loadStates() 
{
    $.ajax({
        url: '/api/customer/getAllState',
        type: 'GET',
        success: function (response) {

            var dropdown = $('#state');
            dropdown.empty();
            dropdown.append('<option value="">--SELECT STATE--</option>');

            $.each(response.data, function (index, state) {
                dropdown.append(
                    $('<option>', {
                        value: state,
                        text: state
                    })
                );
            });
        },
        error: function (error) {
            console.log("Error loading states:", error);
        }
    });
}
//=================================
//FETCHING ALL CUSTOMER DATA
// ================================

function fetchAllCustomers() {
    $.ajax({
        type: "GET",
        url: "/api/customer/getAllCustomers",
        dataType: "json",
        success: function (data) {
            populateCustomerTable(data);
        
        },
        error: function () {
            alert("Failed to load customer data");
        }
    });
}

//===============function popuateCustomerTable()===================
function populateCustomerTable(customers) {
    const $tbody = $("#customerDataTableBody");
    $tbody.empty();

    $.each(customers, function (index, c) {
        const row = `
            <tr>
                <td>${c.id || ""}</td>
                <td>${c.authenticateFor || ""}</td>
                <td>${c.customerId || ""}</td>
				<td>${c.customerNo || ""}</td>
                <td>${c.customerName || ""}</td>
                <td>${c.registrationDate || ""}</td>
                <td>${c.gender || ""}</td>
                <td>${c.dob || ""}</td>
                <td>${c.age || ""}</td>
                <td>${c.aadharNo || ""}</td>
                <td>${c.panNo || ""}</td>
                <td>${c.voterNo || ""}</td>
                <td>${c.mobileNo || ""}</td>
                <td>${c.emailId || ""}</td>
				<td style="white-space: nowrap;">
				<button type="button"  class="btn btn-xs btn-success"
				        onclick="editCustomer(${c.id})"> Edit
				</button>


				<button type="button" class="btn btn-xs btn-danger"
				        onclick="deleteSingleRow(${c.id})">   Delete
				</button>
				</td>

            </tr>
        `;
        $tbody.append(row);
    });
}


//====================================================================
//==================DELETE CUSTOMER LOGIC=============================
//====================================================================
function deleteSingleRow(customerId) {

    if (!confirm("Are you sure you want to delete this customer?")) {
        return;
    }

    $.ajax({
        type: "POST",   // ⚠️ MUST be POST
        url: "/api/customer/deleteClientById",
        data: { id: customerId },   // ⚠️ Send as request param
        success: function (response) {
            alert(response.message || "Customer deleted successfully!");

            // 🔥 Refresh table instantly
            fetchAllCustomers();
        },
        error: function (xhr) {
            let msg = "Failed to delete customer";

            if (xhr.responseJSON && xhr.responseJSON.message) {
                msg = xhr.responseJSON.message;
            }

            alert(msg);
        }
    });
}

// ==========================================
// ============= EDIT CUSTOMER ==============
// ==========================================

function editCustomer(customerId) {

    $.ajax({
        type: "GET",
        url: "/api/customer/getClientById/" + customerId,
        success: function (c) {

            // 🔥 Set hidden ID for update
            $("#id").val(c.id);

            // Fill all fields
            $("#authenticateFor").val(c.authenticateFor).trigger("change");
            $("#customerId").val(c.customerId);
            $("#customerNamePrefix").val(c.customerNamePrefix);
            $("#customerName").val(c.customerName);
            $("#registrationDate").val(c.registrationDate);
            $("#gender").val(c.gender);
            $("#dob").val(c.dob);
            $("#age").val(c.age);
            $("#maritalStatus").val(c.maritalStatus);
            $("#address").val(c.address);
			
		
			// Set state and trigger district load
			$("#state").val(c.state).trigger("change");

			setTimeout(function () {

			    // Set district and trigger taluka load
			    $("#district").val(c.district).trigger("change");

			    setTimeout(function () {

			        // Now taluka dropdown will be loaded
			        $("#taluka").val(c.taluka);

			    }, 500);

			}, 500);
            $("#taluka").val(c.taluka);
            $("#village").val(c.village);
            $("#pinCode").val(c.pinCode);
            $("#relativeName").val(c.relativeName);
            $("#relativeRelation").val(c.relativeRelation);
            if (String($("#authenticateFor").val() || "").trim().toUpperCase() !== "WITHOUT AADHAR") {
                $("#aadharNo").val(c.aadharNo);
            }
            $("#panNo").val(c.panNo);
            $("#voterNo").val(c.voterNo);
            $("#branchName").val(c.branchName);
            $("#mobileNo").val(c.mobileNo);
            $("#emailId").val(c.emailId);
            $("#occupation").val(c.occupation);
            $("#education").val(c.education);
			$("#religion").val(c.religion);
			$("#category").val(c.category);
			$("#caste").val(c.caste);
			$("#nationality").val(c.nationality);
			$("#customerPurpose").val(c.customerPurpose);
			$("#nomineeName").val(c.nomineeName);
			$("#nomineeRelation").val(c.nomineeRelation);
			$("#nomineeAddress").val(c.nomineeAddress);
			$("#nomineeKycNumber").val(c.nomineeKycNumber);
			$("#nomineeMobileNo").val(c.nomineeMobileNo);
			$("#nomineeAge").val(c.nomineeAge);
			$("#nomineeDOB").val(c.nomineeDOB);
			$("#nomineePanNo").val(c.nomineePanNo);
			$("#nomineeKycType").val(c.nomineeKycType);
			$("#customerFees").val(c.customerFees);
			$("#shareAllotedfrom").val(c.shareAllotedfrom);
			$("#noOfShares").val(c.noOfShares);
			$("#shareAmount").val(c.shareAmount);
			$("#paymentMode").val(c.paymentMode);
			$("#remark").val(c.remark);
			$("#clientStatusIsActive").prop("checked", c.clientStatusIsActive === "on");
			$("#chkmobileBanking").prop("checked", c.chkmobileBanking === "on");
			$("#chkNetBanking").prop("checked", c.chkNetBanking === "on");
			$("#chkSmsSend").prop("checked", c.chkSmsSend === "on");
			$("#chkMinor").prop("checked", c.chkMinor === "on");
			if (c.photo) {
			    document.getElementById("previewPhoto").src = "/upload/" + c.photo;
			}

			if (c.signature) {
			    document.getElementById("previewSignature").src = "/upload/" + c.signature;
			}

			if (c.aadharCardImage) {
			    document.getElementById("previewAadhar").src = "/upload/" + c.aadharCardImage;
			}

			if (c.panCardImage) {
			    document.getElementById("previewPanCard").src = "/upload/" + c.panCardImage;
			}

						
            // Scroll to top
            window.scrollTo({ top: 0, behavior: "smooth" });

            // Optional: Change button text
            $("#saveBtn").text("Update Customer");

        },
        error: function () {
            alert("Failed to fetch customer details");
        }
    });
}