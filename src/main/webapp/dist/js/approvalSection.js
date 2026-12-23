/* MEMBER APPROVAL */
function getMemberApproval() {
    var branchName = document.getElementById("branchName").value;
    var fromDate = document.getElementById("fDate").value;
    var toDate = document.getElementById("tDate").value;

    if (!branchName) {
        alert("Please select branch.");
        return;
    }
    if (!fromDate || !toDate) {
        alert("Please select From Date and To Date.");
        return;
    }

    $.ajax({
        type: "GET",
        url: "/api/customer/getCustomerByBranchAndDate",
        data: {
            branchName: branchName,
            fromDate: fromDate,
            toDate: toDate
        },
        success: function (data) {
            var tableData = "";
            var list = Array.isArray(data) ? data : [];

            if (list.length === 0) {
                tableData = '<tr><td colspan="13" class="text-center">No records found.</td></tr>';
            } else {
                for (var i = 0; i < list.length; i++) {
                    var value = list[i] || {};
                    var j = i + 1;
                    var isApproved = value.approved === true || value.approved === 1 || value.approved === "1" || value.isApproved === true || value.isApproved === 1 || value.isApproved === "1";
                    var checkboxCell = '';
                    if (value.id && !isApproved) {
                        checkboxCell = '<input type="checkbox" class="member-approve-checkbox" value="' + value.id + '">';
                    } else if (isApproved) {
                        checkboxCell = '<span class="label label-success">Approved</span>';
                    } else {
                        checkboxCell = '-';
                    }

                    tableData += '<tr>' +
                        '<td class="text-center">' + checkboxCell + '</td>' +
                        '<td>' + j + '</td>' +
                        '<td>' + (value.customerName || value.memberName || '') + '</td>' +
                        '<td>' + (value.dob || '') + '</td>' +
                        '<td>' + (value.age || '') + '</td>' +
                        '<td>' + (value.gender || '') + '</td>' +
                        '<td>' + (value.address || '') + '</td>' +
                        '<td>' + (value.education || '') + '</td>' +
                        '<td>' + (value.aadharNo || '') + '</td>' +
                        '<td>' + (value.panNo || value.pan || '') + '</td>' +
                        '<td>' + (value.mobileNo || value.phoneno || '') + '</td>' +
                        '<td>' + (value.emailId || value.emailid || '') + '</td>' +
                        '<td>' + (value.branchName || '') + '</td>' +
                    '</tr>';
                }
            }

            document.querySelector("#tableBody").innerHTML = tableData;
        },
        error: function (xhr) {
            console.error("Member approval search failed:", xhr && xhr.responseText ? xhr.responseText : xhr);
            alert("Failed to retrieve data");
        }
    });
}

function approveSelectedMembers() {
    var selectedIds = [];
    $(".member-approve-checkbox:checked").each(function () {
        selectedIds.push(parseInt($(this).val(), 10));
    });

    if (selectedIds.length === 0) {
        alert("Please select at least one customer to approve.");
        return;
    }

    if (!confirm("Approve selected customer(s)?")) {
        return;
    }

    $.ajax({
        type: "POST",
        url: "/api/customer/approveMembers",
        contentType: "application/json",
        data: JSON.stringify({ ids: selectedIds }),
        success: function (response) {
            alert((response && response.message) ? response.message : "Customer approved successfully.");
            getMemberApproval();
        },
        error: function (xhr) {
            console.error("Member approval failed:", xhr && xhr.responseText ? xhr.responseText : xhr);
            var msg = "Failed to approve customer.";
            if (xhr && xhr.responseJSON && xhr.responseJSON.message) {
                msg = xhr.responseJSON.message;
            }
            alert(msg);
        }
    });
}

/* SHARE APPROVAL */
function getShareApproval() {
    var input = {
        branchName: document.getElementById("branchName").value,
        fDate: document.getElementById("fDate").value,
        tDate: document.getElementById("tDate").value,
    };
	console.log("Input:", input);
    const myJson = JSON.stringify(input);

    $.ajax({
        type: "POST",
        contentType: "application/json",
        data: myJson,
        url: 'shareApproval',
        async: false,
        success: function (data) {
            var tableData = "";
            for (let i = 0; i < data.length; i++) {
                const value = data[i];
                var j = i + 1;
                tableData += `<tr>
                    <td>${j}</td>
                    <td>${value.memberName}</td>
                    <td>${value.doj}</td>
                    <td>${value.noOfShare}</td>
                    <td>${value.previousShare}</td>
                    <td>${value.transferAmount}</td>
                    <td>${value.sharebalance}</td>
              		<td>${value.paymode}</td>
              		<td>${value.remarks}</td>
                </tr>`;
            }
            const tableBody = document.querySelector("#tableBody");
            tableBody.innerHTML = tableData;
        },
        error: function () {
            alert("Failed to retrieve data");
        },
    });
}

/* ADVISOR/COLLECTOR APPROVAL */
function getAdvisorApproval() {
  var input = {
    branchName: document.getElementById("branchName").value,
    fDate: document.getElementById("fDate").value,
    tDate: document.getElementById("tDate").value,
  };
  //console.log("Input:", input);
  $.ajax({
    type: "POST",
    contentType: "application/json",
    data: JSON.stringify(input),
    url: '/advisorApproval',
    success: function (data) {
      var tableData = "";
      for (let i = 0; i < data.length; i++) {
        const value = data[i];
        var j = i + 1;
        tableData += `<tr>
          <td>${j}</td>
          <td>${value.memberName}</td>
          <td>${value.dob}</td>
          <td>${value.age}</td>
          <td>${value.address}</td>
          <td>${value.education}</td>
          <td>${value.mobileNo}</td>
          <td>${value.occupation}</td>
          <td>${value.joiningDate}</td>
          <td>${value.paymentBy}</td>
        </tr>`;
      }
      const tableBody = document.querySelector("#tableBody");
      tableBody.innerHTML = tableData;

      // Additional code to handle when no data is returned
      if (data.length === 0) {
        tableBody.innerHTML = "<tr><td colspan='10'>No data found.</td></tr>";
      }
    },
    error: function () {
      alert("Failed to retrieve data");
    },
  });
}

/* BRANCH CASH TRANSFER APPROVAL */
function getCSPCashTransferApproval(){
    var input = {
        branchName: document.getElementById("branchName").value,
        fromDate: document.getElementById("fromDate").value,
        toDate: document.getElementById("toDate").value,
    };
	console.log("Input:", input);
    const myJson = JSON.stringify(input);

    $.ajax({
        type: "POST",
        contentType: "application/json",
        data: myJson,
        url: 'cspCashTransferApproval',
        async: false,
        success: function (data) {
            var tableData = "";
            for (let i = 0; i < data.length; i++) {
                const value = data[i];
                var j = i + 1;
                tableData += `<tr>
                    <td>${j}</td>
                    <td>${value.ledgerName}</td>
                    <td>${value.memberCode}</td>
                    <td>${value.accountNo}</td>
                    <td>${value.payment}</td>
                    <td>${value.received}</td>
                    <td>${value.section}</td>
                    <td>${value.txnDate}</td>
                </tr>`;
            }
            const tableBody = document.querySelector("#tableBody");
            tableBody.innerHTML = tableData;
        },
        error: function () {
            alert("Failed to retrieve data");
        },
    });
}





//Get The Branch Name.
function getBranchName(){

//	alert("hi")

  			$.ajax({
            type:"get",
            contentType: "application/json",
            url: 'getAllBranch',
            asynch: false,
            success: function(data) {

            var appenddata1 = "";
                    //var jsonData1 = JSON.parse(data1.d);
                    for (var i = 0; i < data.length; i++) {
                         appenddata1 += "<option value ='"+data[i].name+"'>"+data[i].name +"</option>";
                    }
                    $("#branchName").append(appenddata1);



            } ,
    	    error: function(){
    	    	alert("Device control failed");
    	    }
        });

}



//Get The Table Through Branch Name.
function getTableBranchName(){

var branchName = document.getElementById("branchName");
var fDate = document.getElementById("fDate");
var tDate = document.getElementById("tDate");
		var input1 = {
                     "branchName": branchName.value,
                     "fDate": fDate.value,
                     "tDate": tDate.value
             }

             	var input2 = {

                     "fDate": fDate.value,
                     "tDate": tDate.value
             }

  			$.ajax({
            type:"post",
            contentType: "application/json",
             data: JSON.stringify(input1),
            url: 'searchByBranchName',
            asynch: false,
            success: function(response) {

   		 for (var i = 0; i < response.data.length; i++){
				//alert(data[i].branchName)
				//var j=1;
				const tableData1 = response.data.map(function (value) {
					return (
						`<tr>
                         <td>${value.id}</td> 
                         <td>${value.address}</td>
                         <td>${value.branchName}</td>
						 
                         </tr>`
					);
				}).join('');
				const tableBody1 = document.querySelector("#tableBody");
				tableBody1.innerHTML = tableData1;
			}


            } ,
    	    error: function(){
    	    	alert("Device control failed");
    	    }
        });



        $.ajax({
            type:"post",
            contentType: "application/json",
             data: JSON.stringify(input2),
            url: 'searchByDate',
            asynch: false,
            success: function(response) {

   		 for (var i = 0; i < response.data.length; i++){
				//alert(data[i].branchName)
				//var j=1;
				const tableData1 = response.data.map(function (value) {
					return (
						`<tr>
                         <td>${value.id}</td> 
                         <td>${value.address}</td>
                         <td>${value.branchName}</td>
						 
                         </tr>`
					);
				}).join('');
				const tableBody1 = document.querySelector("#tableBody");
				tableBody1.innerHTML = tableData1;
			}


            } ,
    	    error: function(){
    	    	alert("Device control failed");
    	    }
        });

}



//Renewal Approval

//Get The Table Through Branch Name. in Renewal Approval
function getTableBranchNameRebewalApproval(){

var branchName = document.getElementById("branchName");
var fromdate = document.getElementById("fromdate") || document.getElementById("fDate");
var todate = document.getElementById("todate") || document.getElementById("tDate");
		var input1 = {
                     "branchname": branchName.value,

             }

             	var input2 = {

                     "fromdate": fromdate.value,
                     "todate": todate.value
             }

  			$.ajax({
            type:"post",
            contentType: "application/json",
             data: JSON.stringify(input1),
            url: 'searchByBranchNameRenewalModule',
            asynch: false,
            success: function(response) {

   		 for (var i = 0; i < response.data.length; i++){
				//alert(data[i].branchName)
				//var j=1;
				const tableData1 = response.data.map(function (value) {
					return (
						`<tr>
                         <td>${value.id}</td> 
                         <td>${value.policyno}</td>
                         <td>${value.branchname}</td>
						 
                         </tr>`
					);
				}).join('');
				const tableBody1 = document.querySelector("#tableBody");
				tableBody1.innerHTML = tableData1;
			}


            } ,
    	    error: function(){
    	    	alert("Device control failed");
    	    }
        });



        $.ajax({
            type:"post",
            contentType: "application/json",
             data: JSON.stringify(input2),
            url: 'searchByDateInRenewalApproval',
            asynch: false,
            success: function(response) {

   		 for (var i = 0; i < response.data.length; i++){
				//alert(data[i].branchName)
				//var j=1;
				const tableData1 = response.data.map(function (value) {
					return (
						`<tr>
                         <td>${value.id}</td> 
                         <td>${value.policyno}</td>
                         <td>${value.branchname}</td>
						 
                         </tr>`
					);
				}).join('');
				const tableBody1 = document.querySelector("#tableBody");
				tableBody1.innerHTML = tableData1;
			}


            } ,
    	    error: function(){
    	    	alert("Device control failed");
    	    }
        });

}

// Saving Transcation approval


//Get The Table Through Branch Name. in Saving Transaction
function getTableBranchNamesavingTransactionl(){

var branchName = document.getElementById("branchName");
var fromdate = document.getElementById("fromdate") || document.getElementById("fDate");
var todate = document.getElementById("todate") || document.getElementById("tDate");
		var input1 = {
                     "branchName": branchName.value,

             }

             	var input2 = {

                     "fDate": fromdate.value,
                     "tDate": todate.value
             }

  			$.ajax({
            type:"post",
            contentType: "application/json",
             data: JSON.stringify(input1),
            url: 'searchByBranchNameSavingTxn',
            asynch: false,
            success: function(response) {

   		 for (var i = 0; i < response.data.length; i++){
				//alert(data[i].branchName)
				//var j=1;
				const tableData1 = response.data.map(function (value) {
					return (
						`<tr>
                         <td>${value.id}</td> 
                         <td>${value.accHolderName}</td>
                         <td>${value.branchName}</td>
						 
                         </tr>`
					);
				}).join('');
				const tableBody1 = document.querySelector("#tableBody");
				tableBody1.innerHTML = tableData1;
			}


            } ,
    	    error: function(){
    	    	alert("Device control failed");
    	    }
        });



        $.ajax({
            type:"post",
            contentType: "application/json",
             data: JSON.stringify(input2),
            url: 'searchByDateInSavingApproval',
            asynch: false,
            success: function(response) {

   		 for (var i = 0; i < response.data.length; i++){
				//alert(data[i].branchName)
				//var j=1;
				const tableData1 = response.data.map(function (value) {
					return (
						`<tr>
                         <td>${value.id}</td> 
                         <td>${value.accHolderName}</td>
                         <td>${value.branchName}</td>
						 
                         </tr>`
					);
				}).join('');
				const tableBody1 = document.querySelector("#tableBody");
				tableBody1.innerHTML = tableData1;
			}


            } ,
    	    error: function(){
    	    	alert("Device control failed");
    	    }
        });

}

