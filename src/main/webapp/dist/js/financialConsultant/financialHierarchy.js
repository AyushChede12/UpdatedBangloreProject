function searchFinancial() {

	const code = document.getElementById("financialSearchbyCode").value.trim();

	// ✅ Validation
	if (code === "") {
		alert("Please enter Financial Code");
		return;
	}

	fetch(`/api/financial/getByCode?code=${code}`)
		.then(res => res.json())
		.then(data => {

			// ✅ Wrong Code Validation
			if (!data || Object.keys(data).length === 0) {
				alert("Invalid Financial Code");
				return;
			}

			document.getElementById("financialName").value = data.financialName || "";
			document.getElementById("position").value = data.position || "";

			let tbody = document.getElementById("tableBodyAdvisor");
			tbody.innerHTML = "";

			let row = `
                <tr>
                    <td>1</td>
                    <td>${data.financialCode || ""}</td>
                    <td>${data.financialName || ""}</td>
                    <td>${data.contactNo || ""}</td>
                    <td>${data.joiningDate || ""}</td>
                    <td>${data.address || ""}</td>
                    <td>${data.branchName || ""}</td>
                    <td>${data.financialStatus ? 'ACTIVE' : 'INACTIVE'}</td>
                </tr>
            `;

			tbody.innerHTML = row;
		})
		.catch(err => {
			console.error(err);
			alert("Invalid Financial Code");
		});
}




function FetchDetail() {

	let code = document.getElementById("financialSearchbyCode").value;

	if (code === "") return;

	fetch(contextPath + "/api/financial/getByCode?code=" + code)
		.then(res => res.json())
		.then(data => {

			if (data) {
				document.getElementById("financialName").value = data.financialName || "";
				document.getElementById("position").value = data.position || "";
			}
		});
}



