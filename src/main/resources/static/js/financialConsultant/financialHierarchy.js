function FetchDetail() {

    let code = document.getElementById("financialSearchbyCode").value;

    if(code.length === 0) return;

    fetch(contextPath + "/api/financial/getByFinancialCode", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            financialCode: code
        })
    })
    .then(res => res.json())
    .then(response => {

        let data = response.data;

        if(!data){
            document.getElementById("financialName").value = "";
            document.getElementById("position").value = "";
            return;
        }

        document.getElementById("financialName").value = data.financialName || "";
        document.getElementById("position").value = data.position || "";

    });
}
function searchFinancial(){

    let code = document.getElementById("financialSearchbyCode").value;


		if (code == "") {
			alert("Please Enter Financial Code");
			return;
		}

    fetch(contextPath + "/api/financial/getByFinancialCode", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            financialCode: code
        })
    })
    .then(res => res.json())
    .then(response => {

        let data = response.data;
        let tbody = document.getElementById("tableBodyAdvisor");
        tbody.innerHTML = "";

        if(!data){
            tbody.innerHTML = "<tr><td colspan='14'>No Data Found</td></tr>";
            return;
        }

        let row = `
            <tr>
                <td>1</td>
                <td>${data.financialCode}</td>
                <td>${data.financialName}</td>
                <td>${data.joiningDate || ""}</td>
                <td>${data.dob || ""}</td>
                <td>${data.contactNo || ""}</td>
                <td>${data.branchName || ""}</td>
                <td>${data.address || ""}</td>
                <td>${data.district || ""}</td>
                <td>${data.state || ""}</td>
                <td>${data.pinCode || ""}</td>
                <td>${data.profession || ""}</td>
                <td>${data.academicBackground || ""}</td>
                <td>${data.financialStatus ? "Active" : "Inactive"}</td>
            </tr>
        `;

        tbody.innerHTML = row;

    });
}
