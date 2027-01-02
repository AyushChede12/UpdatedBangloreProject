/* 1. Data Retrival */

/* function AddInvestmentAjax()

{	

	let searchMemberCode= document.getElementById("searchMemberCode").value;

	$.ajax({

		type:"get",

		contentType: "application/json",

		url: 'SelectMember',

		data:{searchMemberCode: searchMemberCode},

		asynch: false,

		success: function(data) {  

			for (let i = 0; i < data.length; i++)

			{

				var img = document.getElementById('preview');

				img.src=`upload/`+data[i].photo+``;

				var img2 = document.getElementById('secondpreview');

				img2.src=`upload/`+data[i].signature+``;

				document.getElementById("policyDate").value=data[i].policyDate;

				document.getElementById("searchMemberCode").value=data[i].searchMemberCode;

				document.getElementById("memberName").value=data[i].memberName;

				document.getElementById("dob").value=data[i].dob;

				document.getElementById("age").value=data[i].age;

				document.getElementById("relativeName").value=data[i].relativeName;

				document.getElementById("phoneno").value=data[i].phoneno;

				document.getElementById("nomineeName").value=data[i].nomineeName;

				document.getElementById("nomineeAge").value=data[i].nomineeAge;

				document.getElementById("nomineeRelation").value=data[i].nomineeRelation;

				document.getElementById("address").value=data[i].address;

				document.getElementById("district").value=data[i].district;

				document.getElementById("state").value=data[i].state;

				document.getElementById("pin").value=data[i].pin;

				document.getElementById("CSPName").value=data[i].CSPName;

				document.getElementById("modeOfOp").value=data[i].modeOfOp;

				document.getElementById("jointCode").value=data[i].jointCode;

				document.getElementById("jointName").value=data[i].jointName;

				document.getElementById("mDate").value=data[i].mDate;

				document.getElementById("schemeType").value=data[i].schemeType;

				document.getElementById("schemeName").value=data[i].schemeName;

				document.getElementById("term").value=data[i].term;

				document.getElementById("mode").value=data[i].mode;

				document.getElementById("misMode").value=data[i].misMode;

				document.getElementById("policyAmount").value=data[i].policyAmount;

				document.getElementById("totalDeposit").value=data[i].totalDeposit;

				document.getElementById("maturityAmount").value=data[i].maturityAmount;

				document.getElementById("mISInterest").value=data[i].mISInterest;

				document.getElementById("paymode").value=data[i].paymode;

				document.getElementById("remarks").value=data[i].remarks;

				document.getElementById("advisorCode").value=data[i].advisorCode;

				document.getElementById("advisorName").value=data[i].advisorName;

				document.getElementById("chkisSms").value=data[i].chkisSms;

				let photoValue =data[i].photo;

			}

		},

		error: function(){

			alert("Device control failed");

		}

	});

}

*/


// ======================================================
// MEMBER API
// ======================================================

function getAllClients() {

    $.ajax({

        type: "GET",

        url: "/api/policies/getAllClients",

        dataType: "json",

        success: function(data) {

            var dropdown = $("#searchMemberCode");

            dropdown.empty();

            dropdown.append('<option value="">Select Member</option>');

            for (var i = 0; i < data.length; i++) {

                dropdown.append(
                    $("<option></option>")
                        .val(data[i].customerId)
                        .text(data[i].customerId + " - " + data[i].customerName)
                        .attr("data-name", data[i].customerName)
                );

            }

            dropdown.trigger("change.select2");

            console.log("Members loaded:", data.length);

        },

        error: function(xhr) {

            console.log("Member API Error:", xhr.status, xhr.responseText);

            alert("Unable to load customer list.");

        }

    });

}

// ======================================================
// BRANCH API
// ======================================================

function getAllBranchName() {

	$.ajax({
		type: "GET",
		url: "/api/customization/getAllBranchMaster",
		dataType: "json",
		success: function(response) {

			var dropdown = $("#branchName");

			dropdown.empty();

			dropdown.append('<option value="">Select Branch</option>');

			var branches = response.data;

			for (var i = 0; i < branches.length; i++) {

				dropdown.append(
					$("<option></option>")
						.val(branches[i].branchName)
						.text(branches[i].branchName)
				);
			}

			console.log("Branches Loaded:", branches.length);
		},
		error: function(xhr) {

			console.log(xhr.responseText);

			alert("Unable to load branches!");
		}
	});
}


// ======================================================
// SCHEME PLAN API
// ======================================================

function loadSchemeNames() {

	var schemeType = $("#schemeType").val();

	var dropdown = $("#schemeName");

	var apiUrl = "";

	dropdown.empty();

	dropdown.append('<option value="">Select Scheme</option>');

	$("#term").val("");
	$("#mDate").val("");

	if (schemeType === "") {
		return;
	}

	if (schemeType === "RD") {
		apiUrl = "/api/policies/getRDPlans";
	}

	else if (schemeType === "MIS") {
		apiUrl = "/api/policies/getMISDPlans";
	}

	else if (schemeType === "FD") {
		apiUrl = "/api/policies/getFDPlans";
	}

	else if (schemeType === "DD" || schemeType === "DRD") {
		apiUrl = "/api/policies/getDDPlans";
	}

	else {
		return;
	}

	$.ajax({

		type: "GET",
		url: apiUrl,
		dataType: "json",

		success: function(data) {

			if (!data || data.length === 0) {
				dropdown.append('<option value="">No Plans Available</option>');
				return;
			}

			$.each(data, function(index, plan) {

				$("<option></option>")
					.val(plan.planName)
					.text(plan.planName)
					.data("plan", plan)
					.appendTo(dropdown);

			});

			dropdown.trigger("change.select2");

			console.log("Plans loaded:", data.length);

		},

		error: function(xhr) {

			console.log("Scheme API Error:", xhr.status, xhr.responseText);

			alert("Unable to load Scheme Names.");

		}

	});

}


// ======================================================
// AUTO CURRENT DATE FETCH 
// ======================================================

function setPolicyDate() {
    var today = new Date();
    var date = today.getFullYear() + "-"
        + String(today.getMonth() + 1).padStart(2, '0') + "-"
        + String(today.getDate()).padStart(2, '0');

    $("#policyDate").val(date);
}
// ======================================================
// NAVIGATION FUNCTIONS
// ======================================================

function goPayment() {

	$("#policySection").hide();

	$("#paymentDetails").show();

	$("#step1").removeClass("active").addClass("completed");

	$("#step2").removeClass("inactive").addClass("active");
}


function backPolicy() {

	$("#paymentDetails").hide();

	$("#policySection").show();

	$("#step2").removeClass("active").addClass("inactive");

	$("#step1").removeClass("completed").addClass("active");
}


// ======================================================
// MEMBER NAME FUNCTION
// ======================================================

function makeFieldsReadOnly() {

	$("#memberName, #dob, #age, #relativeName, #phoneno").prop("readonly", true);

	$("#nomineeName, #nomineeAge, #nRelation").prop("readonly", true);

	$("#address, #district, #state, #pinCode").prop("readonly", true);

	$("#term, #totalDeposit, #maturityAmount").prop("readonly", true);

	$("#filetag, #secondfiletag").prop("disabled", true);

	$("#branchName, #jointCode").prop("readonly", true);
}


function getByDataBySearchMemberCode() {

	var customerId = $("#searchMemberCode").val();

	if (!customerId) {

		$("#memberName, #dob, #age, #relativeName, #phoneno, #nomineeName, #nomineeAge, #nRelation, #address, #district, #state, #pinCode").val("");

		$("#branchName").val("").trigger("change");

		$("#preview").attr("src", "");

		$("#secondpreview").attr("src", "");

		return;
	}

	$.ajax({

		type: "GET",

		url: "/api/policies/getClientByCustomerId/" + encodeURIComponent(customerId),

		dataType: "json",

		success: function(data) {

			console.log("Member Details:", data);

			$("#memberName").val(data.customerName || "");

			$("#dob").val(data.dob || "");

			$("#age").val(data.age || "");

			$("#relativeName").val(data.relativeName || "");

			$("#phoneno").val(data.mobileNo || "");

			$("#nomineeName").val(data.nomineeName || "");

			$("#nomineeAge").val(data.nomineeAge || "");

			$("#nRelation").val(data.nomineeRelation || "");

			$("#address").val(data.address || "");

			$("#district").val(data.district || "");

			$("#state").val(data.state || "");

			$("#pinCode").val(data.pinCode || "");

			$("#branchName").val(data.branchName || "").trigger("change");

			if (data.photo && data.photo.trim() !== "") {

				$("#preview").attr(
					"src",
					"/api/policies/getClientImage/photo/" + encodeURIComponent(data.photo)
				);

			} else {

				$("#preview").attr("src", "");
			}

			if (data.signature && data.signature.trim() !== "") {

				$("#secondpreview").attr(
					"src",
					"/api/policies/getClientImage/signature/" + encodeURIComponent(data.signature)
				);

			} else {

				$("#secondpreview").attr("src", "");
			}

			makeFieldsReadOnly();
		},

		error: function(xhr) {

			console.log("Error:", xhr.responseText);

			if (xhr.status === 404) {

				alert("Member details not found!");

			} else {

				alert("Unable to fetch member details!");
			}
		}
	});
}


// ======================================================
// AGE CALCULATION FUNCTION
// ======================================================

function calculateAge() {

	var dobValue = $("#dob").val();

	if (dobValue === "") {

		$("#age").val("");

		return;
	}

	var dob = new Date(dobValue);

	var today = new Date();

	if (dob > today) {

		alert("Date of Birth cannot be in the future.");

		$("#dob").val("");

		$("#age").val("");

		return;
	}

	var age = today.getFullYear() - dob.getFullYear();

	var month = today.getMonth() - dob.getMonth();

	if (month < 0 || (month === 0 && today.getDate() < dob.getDate())) {

		age--;
	}

	$("#age").val(age);
}


// ======================================================
// SCHEME CALCULATION FUNCTIONS
// ======================================================

function getPlanFrequency(interval) {

	interval = (interval || "").toLowerCase();

	if (interval.includes("daily")) return 365;

	if (interval.includes("monthly")) return 12;

	if (interval.includes("quarter") || interval.includes("quater")) return 4;

	if (interval.includes("half")) return 2;

	if (interval.includes("yearly")) return 1;

	return 12;
}


function getSelectedPlan() {

	return $("#schemeName option:selected").data("plan");
}


function calculateInvestment() {

	var plan = getSelectedPlan();

	if (!plan) {
		return;
	}

	var type = $("#schemeType").val();

	var amount = parseFloat($("#policyAmount").val()) || 0;

	var term = parseInt($("#term").val()) || 0;

	var rate = parseFloat(plan.interestRate) || 0;

	var annualRate = rate / 100;

	var frequency = getPlanFrequency(plan.compoundInterval);

	var total = 0;

	var maturity = 0;

	var interest = 0;

	if (amount <= 0 || term <= 0) {

		$("#totalDeposit").val("");

		$("#maturityAmount").val("");

		$("#mISInterest").val("");

		return;
	}

	if (type === "DD" || type === "DRD") {

		total = amount * term;

		for (var d = 1; d <= term; d++) {

			maturity += amount * Math.pow(
				1 + annualRate / frequency,
				frequency * ((term - d + 1) / 365)
			);
		}
	}

	else if (type === "RD") {

		total = amount * term;

		for (var m = 1; m <= term; m++) {

			maturity += amount * Math.pow(
				1 + annualRate / frequency,
				frequency * ((term - m + 1) / 12)
			);
		}
	}

	else if (type === "FD") {

		total = amount;

		if ((plan.interestType || "").toLowerCase() === "simple") {

			interest = amount * annualRate * term;

			maturity = total + interest;

		} else {

			maturity = amount * Math.pow(
				1 + annualRate / frequency,
				frequency * term
			);
		}
	}

	else if (type === "MIS") {

		total = amount * term;

		interest = total * annualRate * (term / 12);

		maturity = total + interest;
	}

	$("#totalDeposit").val(total.toFixed(2));

	$("#maturityAmount").val(maturity.toFixed(2));

	if (type === "MIS") {

		$("#mISInterest").val(interest.toFixed(2));

	} else {

		$("#mISInterest").val("");
	}
}


// ======================================================
// IMAGE PREVIEW FUNCTIONS
// ======================================================

function changeImage(input) {

	if (input.files && input.files[0]) {

		var reader = new FileReader();

		reader.onload = function(e) {

			$("#preview").attr("src", e.target.result);
		};

		reader.readAsDataURL(input.files[0]);
	}
}


function changeImage2(input) {

	if (input.files && input.files[0]) {

		var reader = new FileReader();

		reader.onload = function(e) {

			$("#secondpreview").attr("src", e.target.result);
		};

		reader.readAsDataURL(input.files[0]);
	}
}


// ======================================================
// CALCULATE MATURITY DATES
// ======================================================

function calculateMaturityDate() {

	var schemeType = $("#schemeType").val();

	var term = Number($("#term").val());

	var policyDate = $("#policyDate").val();

	if (policyDate === "" || term <= 0 || isNaN(term)) {

		$("#mDate").val("");

		return;
	}

	var dateParts = policyDate.split("-");

	var date = new Date(
		Number(dateParts[0]),
		Number(dateParts[1]) - 1,
		Number(dateParts[2])
	);

	if (schemeType === "DD" || schemeType === "DRD") {

		date.setDate(date.getDate() + term);

	}

	else if (schemeType === "RD" || schemeType === "MIS") {

		date = addMonths(date, term);

	}

	else if (schemeType === "FD") {

		date = addMonths(date, term * 12);

	}
	else {

		$("#mDate").val("");

		return;
	}

	var year = date.getFullYear();

	var month = String(date.getMonth() + 1).padStart(2, "0");

	var day = String(date.getDate()).padStart(2, "0");

	$("#mDate").val(year + "-" + month + "-" + day);
}


function addMonths(date, months) {

	var day = date.getDate();

	date.setDate(1);

	date.setMonth(date.getMonth() + months);

	var lastDay = new Date(
		date.getFullYear(),
		date.getMonth() + 1,
		0
	).getDate();

	date.setDate(Math.min(day, lastDay));

	return date;
}


// ======================================================
// ALL INITIAL API CALLS AND EVENT HANDLERS
// ======================================================

$(document).ready(function() {

	if ($.fn.select2) {

		$(".select2").each(function() {

			if (!$(this).hasClass("select2-hidden-accessible")) {

				$(this).select2();
			}
		});
	}

	makeFieldsReadOnly();

	getAllClients();
	
	setPolicyDate();

	getAllBranchName();

	$("#searchMemberCode").on("change", function() {

		getByDataBySearchMemberCode();

	});

	$("#dob").on("change", function() {

		calculateAge();

	});

	$("#schemeType").on("change", function() {

		loadSchemeNames();

		$("#term").val("");
		$("#totalDeposit").val("");
		$("#maturityAmount").val("");
		$("#mISInterest").val("");
		$("#mDate").val("");

	});

	$("#schemeName").on("change", function() {

		var plan = getSelectedPlan();

		if (!plan) {

			$("#term").val("");
			$("#totalDeposit").val("");
			$("#maturityAmount").val("");
			$("#mISInterest").val("");
			$("#mDate").val("");

			return;
		}

		$("#term").val(plan.term);

		calculateInvestment();

		calculateMaturityDate();

	});

	$("#policyDate").on("change", function() {

		calculateMaturityDate();

	});

	$("#policyAmount, #term").on("input", function() {

		calculateInvestment();

		calculateMaturityDate();

	});

	$("#filetag").on("change", function() {

		changeImage(this);

	});

	$("#secondfiletag").on("change", function() {

		changeImage2(this);

	});


	// ==================================================
	// 10. SAVE INVESTMENT FORM
	// ==================================================

	$("#myForm").on("submit", function(e) {

		e.preventDefault();

		if ($("#policyDate").val() == "") {

			alert("Enter the Policy Date.");

			return;
		}

		if ($("#searchMemberCode").val() == "") {

			alert("Enter the Member Code.");

			return;
		}

		if ($("#memberName").val() == "") {

			alert("Enter the Member Name.");

			return;
		}

		if ($("#dob").val() == "") {

			alert("Enter the DOB.");

			return;
		}

		if ($("#phoneno").val() == "") {

			alert("Enter the Phone No.");

			return;
		}

		if ($("#address").val() == "") {

			alert("Enter the Address.");

			return;
		}

		if ($("#district").val() == "") {

			alert("Enter the District.");

			return;
		}

		if ($("#state").val() == "") {

			alert("Enter the State.");

			return;
		}

		if ($("#pinCode").val() == "") {

			alert("Enter the PIN Code.");

			return;
		}

		if ($("#branchName").val() == "") {

			alert("Enter the Branch Name.");

			return;
		}

		if ($("#modeOfOp").val() == "") {

			alert("Enter the Mode of Operation.");

			return;
		}

		if ($("#mDate").val() == "") {

			alert("Enter the Maturity Date.");

			return;
		}

		if ($("#schemeType").val() == "") {

			alert("Enter the Scheme Type.");

			return;
		}

		if ($("#schemeName").val() == "") {

			alert("Enter the Scheme Name.");

			return;
		}

		if ($("#mode").val() == "") {

			alert("Enter the Mode.");

			return;
		}

		if ($("#misMode").val() == "") {

			alert("Enter MIS Mode.");

			return;
		}

		if ($("#policyAmount").val() == "") {

			alert("Enter the Policy Amount.");

			return;
		}

		if ($("#totalDeposit").val() == "") {

			alert("Enter Deposit Amount.");

			return;
		}

		if ($("#maturityAmount").val() == "") {

			alert("Enter Maturity Amount.");

			return;
		}

		if ($("#schemeType").val() === "MIS" && $("#mISInterest").val() == "") {

			alert("Enter the MIS Interest.");

			return;
		}

		if ($("#filetag").val() == "" && $("#preview").attr("src") == "") {

			alert("Choose The Photo.");

			return;
		}

		if ($("#secondfiletag").val() == "" && $("#secondpreview").attr("src") == "") {

			alert("Choose The Signature.");

			return;
		}

		if ($("#paymode").val() == "") {

			alert("Enter the PayMode.");

			return;
		}

		if ($("#advisorCode").val() == "") {

			alert("Enter the Advisor Code.");

			return;
		}

		if ($("#advisorName").val() == "") {

			alert("Enter Advisor Name.");

			return;
		}

		var formData = new FormData(this);

		$.ajax({

			url: "/api/policies/saveInvestment",

			type: "POST",

			data: formData,

			processData: false,

			contentType: false,

			success: function(data) {

				alert("Investment Saved Successfully!");

				window.location.href = "addInvestment";

			},

			error: function(xhr) {

				console.log("Save Error:", xhr.status, xhr.responseText);

				alert("Investment Save Failed! Check console.");

			}

		});

	});

});