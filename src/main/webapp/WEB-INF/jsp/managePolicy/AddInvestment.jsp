<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">

	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">

		<jsp:include page="../menu.jsp" />
		<jsp:include page="../asideMenu.jsp" />

		<div class="content-wrapper" style="min-height: 1105.75px;">

			<section class="content-header">
				<h1 id="ContentPlaceHolder1_IdHeader">
					<b>MANAGE POLICY</b>
				</h1>
				<h5 style="margin-left: 18px;">ADD NEW POLICY</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Investment</li>
				</ol>
			</section>

			<div class="wizard-steps">
				<div class="wizard-step active" id="step1">
					<div class="step-circle">1</div>
					<div class="step-title">POLICY DETAILS</div>
					<div class="wizard-line"></div>
				</div>
				<div class="wizard-step inactive" id="step2">
					<div class="step-circle">2</div>
					<div class="step-title">PAYMENT DETAILS</div>
				</div>
			</div>

			<section class="content">
				<div class="row">
					<div class="col-md-12">

						<form id="myForm" name="myForm" enctype="multipart/form-data">

							<div class="form-container" id="policySection">

								<div class="box-header">
									<h3 class="box-title">Policy Details</h3>
								</div>

								<div class="box-body form-horizontal">

									<!-- Row 1 -->
									<div class="row four-field-row">

										<div class="col-md-3">
											<label class="col-sm-4 control-label">Policy Date <strong
												style="color: Red">*</strong></label>
											<div class="col-sm-8">
												<div class="input-group date">
													<div class="input-group-addon">
														<i class="fa fa-calendar"></i>
													</div>
													<input name="policyDate" type="date" id="policyDate"
														class="form-control"
														data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
														data-mask="" />
												</div>
												<span id="ContentPlaceHolder1_RequiredFieldValidator5"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Enter Policy Date </span>
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Select Member
												<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">

												<!-- UPDATED MEMBER DROPDOWN -->
												<select name="searchMemberCode" id="searchMemberCode"
													class="form-control select2" style="width: 100%;"
													onchange="getByDataBySearchMemberCode();">

													<option selected="selected" value="">Select Member</option>

												</select>

											</div>
										</div>

										<div class="col-md-3">
											<label for="txtRelativeName" class="col-sm-4 control-label">
												Member Name <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="memberName" type="text" id="memberName"
													class="form-control" Placeholder="Enter Member Name" />
											</div>
										</div>

										<div class="col-md-3">
											<label for="txtDOB" class="col-sm-4 control-label">
												DOB <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<div class="input-group date">
													<div class="input-group-addon">
														<i class="fa fa-calendar"></i>
													</div>
													<input name="dob" type="date" id="dob" class="form-control"
														data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
														data-mask="" />
												</div>
											</div>
										</div>

									</div>

									<!-- Row 2 -->
									<div class="row four-field-row">

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Age <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="age" type="text" maxlength="2" id="age"
													class="form-control" Placeholder="Enter Age"
													autocomplete="off" /> <span
													id="ContentPlaceHolder1_RequiredFieldValidator12"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Enter Age </span>
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label">Relative
												Details</label>
											<div class="col-sm-8">
												<input name="relativeName" type="text" id="relativeName"
													class="form-control" Placeholder="Enter Relative Name" />
											</div>
										</div>

										<div class="col-md-3">
											<label for="txtPhoneno" class="col-sm-4 control-label">
												Mobile No <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="phoneno" type="text" maxlength="10"
													id="phoneno" class="form-control"
													Placeholder="Enter Mobile No" autocomplete="off" /> <span
													id="ContentPlaceHolder1_RequiredFieldValidator8"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Enter Phone No </span>
											</div>
										</div>

										<div class="col-md-3">
											<label for="nomineeName" class="col-sm-4 control-label">
												Nominee Name </label>
											<div class="col-sm-8">
												<input name="nomineeName" type="text" id="nomineeName"
													class="form-control" />
											</div>
										</div>

									</div>

									<!-- Row 3 -->
									<div class="row four-field-row">

										<div class="col-md-3">
											<label for="txtNomineeName" class="col-sm-4 control-label">
												Nominee Age </label>
											<div class="col-sm-8">
												<input name="nomineeAge" type="text" maxlength="2"
													id="nomineeAge" class="form-control" />
											</div>
										</div>

										<div class="col-md-3">
											<label for="drpNomineeRelation"
												class="col-sm-4 control-label"> Relation </label>
											<div class="col-sm-8">
												<select name="nomineeRelation" id="nRelation"
													class="form-control" style="width: 100%;">
													<option value="">Select</option>
													<option value="Brother">Brother</option>
													<option value="Daughter">Daughter</option>
													<option value="Father">Father</option>
													<option value="Friend">Friend</option>
													<option value="Husband">Husband</option>
													<option value="Mother">Mother</option>
													<option value="Sister">Sister</option>
													<option value="Son">Son</option>
													<option value="Wife">Wife</option>
													<option value="Daughter in Law">Daughter in Law</option>
													<option value="Brother in Law">Brother in Law</option>
													<option value="Grand Daughter">Grand Daughter</option>
													<option value="Grand Son">Grand Son</option>
													<option value="Other">Other</option>
												</select>
											</div>
										</div>

										<div class="col-md-3">
											<label for="txtAddress" class="col-sm-4 control-label">
												Address <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<textarea name="address" rows="2" cols="20" id="address"
													class="form-control" Placeholder="Enter Addess"></textarea>
												<span id="ContentPlaceHolder1_RequiredFieldValidator3"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Enter Address </span>
											</div>
										</div>

										<div class="col-md-3">
											<label for="txtDistrict" class="col-sm-4 control-label">
												District <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="district" type="text" id="district"
													class="form-control" Placeholder="Enter District" /> <span
													id="ContentPlaceHolder1_RequiredFieldValidator4"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Enter District </span>
											</div>
										</div>

									</div>

									<!-- Row 4 -->
									<div class="row four-field-row">

										<div class="col-md-3">
											<label for="drpState" class="col-sm-4 control-label">
												State <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="state" type="text" id="state"
													class="form-control" /> <span id="stateError"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Select State </span>
											</div>
										</div>

										<div class="col-md-3">
											<label for="txtPin" class="col-sm-4 control-label">
												Pin Code <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="pin" type="text" maxlength="6" id="pinCode"
													class="form-control" Placeholder="Enter Pincode" /> <span
													id="ContentPlaceHolder1_RequiredFieldValidator1"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Enter PIN </span>
											</div>
										</div>

										<div class="col-md-3">
											<label for="ddlBranch" class="col-sm-4 control-label">
												Branch Name <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="cSPName" id="branchName"
													class="form-control select2" style="width: 100%;">
													<option value="">Select</option>
												</select>
											</div>
										</div>

										<div class="col-md-3">
											<label for="ddlBranch" class="col-sm-4 control-label">
												Operation Mode<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="modeOfOp" id="modeOfOp" class="form-control"
													style="width: 100%;">
													<option value="">Select</option>
													<option value="Single">Single</option>
													<option value="Joint">Joint</option>
												</select>
											</div>
										</div>

									</div>

									<!-- Row 5 -->
									<div class="row four-field-row">

										<div class="col-md-3">
											<label for="txtJointMemberName"
												class="col-sm-4 control-label"> Joint Mem.Code </label>
											<div class="col-sm-8">
												<input name="jointCode" type="text" id="jointCode"
													class="form-control" />
											</div>
										</div>

										<div class="col-md-3">
											<label for="txtJointMemberName"
												class="col-sm-4 control-label"> Joint Name </label>
											<div class="col-sm-8">
												<input name="jointName" type="text" id="jointName"
													class="form-control" />
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Maturity Date
												<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<div class="input-group date">
													<div class="input-group-addon">
														<i class="fa fa-calendar"></i>
													</div>
													<input name="mDate" type="date" id="mDate"
														class="form-control"
														data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
														data-mask="" />
												</div>
												<span id="ContentPlaceHolder1_RequiredFieldValidator2"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Enter Maturity Date </span>
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Scheme Type <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="schemeType" id="schemeType"
													class="form-control" onchange="loadSchemeNames()">
													<option value="">Select</option>
													<option value="DRD">DD</option>
													<option value="RD">RD</option>
													<option value="MIS">MIS</option>	
													<option value="FD">FD</option>


												</select>
											</div>
										</div>

									</div>

									<!-- Row 6 -->
									<div class="row four-field-row">

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Scheme Name <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="schemeName" id="schemeName"
													class="form-control">
													<option value="">Select Scheme</option>
												</select>
											</div>
										</div>

										<div class="col-md-3">
											<label for="txtSchemeName" class="col-sm-4 control-label">
												Scheme Term </label>
											<div class="col-sm-8">
												<input name="term" type="text" id="term"
													class="form-control" />
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Scheme Mode <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="mode" id="mode" class="form-control"
													style="width: 100%;">
													<option selected="selected" value="Mly.">Mly.</option>
												</select>
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> MIS Mode <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="misMode" id="misMode" class="form-control"
													style="width: 100%;">
													<option value="" selected="selected">--Select--</option>
													<option value="cash">Cash</option>
													<option value="online">Online</option>
												</select>
											</div>
										</div>

									</div>

									<!-- Row 7 -->
									<div class="row four-field-row">

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Policy Amount
												<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="policyAmount" type="text" id="policyAmount"
													class="form-control" autocomplete="off"
													onpaste="return false"
													style="color: Red; font-size: Large; font-weight: normal;" />
												<span
													id="ContentPlaceHolder1_RequiredFieldValidatorPolicyAmount"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
													Enter Policy Amount </span>
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Deposit Amount
												<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="totalDeposit" type="text" id="totalDeposit"
													class="form-control" />
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> Maturiy Amount
												<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="maturityAmount" type="text" id="maturityAmount"
													class="form-control" />
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label"> MIS Interest <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="mISInterest" type="text" id="mISInterest"
													class="form-control" />
											</div>
										</div>

									</div>

									<div class="row four-field-row">
										<div class=" col-md-3"
											style="display: flex; margin: 15px 0 30px;">

											<div class="box-body">
												<div>
													<h4>
														<b>Photo</b>
													</h4>
													<p class="help-block">Maximum 10MB</p>
												</div>
												<div class="col-md-3">
													<div class="text-center">
														<img id="preview" class="profile-user-img"
															src="upload_Files/${aadharPhoto}" alt="Image"
															style="height: 110px; width: 110px;"> <input
															type="file" name="filetag" id="filetag" />
													</div>
												</div>
											</div>

											<div class="box-body">
												<div>
													<h4>
														<b>Signature</b>
													</h4>
													<p class="help-block">Maximum 10MB</p>
												</div>
												<div class="col-md-3">
													<div class="text-center">
														<img id="secondpreview" class="profile-user-img"
															src="upload_Files/${Signature}" alt="Image"
															style="height: 110px; width: 110px;"> <input
															type="file" name="secondfiletag" id="secondfiletag" />
													</div>
												</div>
											</div>

										</div>
									</div>

									<div class="clearfix">
										<button type="button" class="btn btn-primary pull-right"
											onclick="goPayment()">NEXT</button>
									</div>

								</div>
							</div>
						

						<div class="form-container" id="paymentDetails"
							style="display: none;">

							<div class="box-header">
								<h3 class="box-title">Payment Details</h3>
							</div>

							<div class="box-body form-horizontal">

								<!-- Row 1 -->
								<div class="row four-field-row">

									<div class="col-md-3">
										<label for="drpPaymentBy" class="col-sm-4 control-label">
											Payment By <strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<select name="paymode" id="paymode" class="form-control"
												style="width: 100%;">
												<option selected="selected" value="">Select</option>
												<option value="Cash">Cash</option>
												<option value="Cheque">Cheque</option>
												<option value="Online">Online</option>
												<option value="NEFT">NEFT</option>
												<option value="SBAccount">SBAccount</option>
											</select>
										</div>
									</div>

									<div class="col-md-3">
										<label class="col-sm-4 control-label">
											Advisor/Collector<strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<input name="advisorCode" type="text" id="advisorCode"
												class="form-control"
												placeholder="Enter Advisor/Collector Code" /> <span
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
												Enter Advisor/Collector Code </span>
										</div>
									</div>

									<div class="col-md-3">
										<label class="col-sm-4 control-label"> Name <strong
											style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<input name="advisorName" type="text" id="advisorName"
												class="form-control"
												placeholder="Enter Advisor/Collector Name" /> <span
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">
												Enter Advisor/Collector Name </span>
										</div>
									</div>

									<div class="col-md-3">
										<label class="col-sm-4 control-label">Remarks</label>
										<div class="col-sm-8">
											<textarea name="remarks" rows="2" cols="20" id="remarks"
												class="form-control" Placeholder="Enter Remarks if any"></textarea>
										</div>
									</div>

								</div>

								<!-- Row 2 -->
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-5 control-label"> SMS Send <strong
											style="color: Red">*</strong>
										</label>
										<div class="col-sm-7">
											<label class="switch"> <input id="chkisSms"
												type="checkbox" name="chkisSms" checked="checked" /> <span
												class="slider round"></span>
											</label>
										</div>
									</div>
								</div>

								<div class="clearfix">
									<button type="button" class="btn btn-default"
										onclick="backPolicy()">PREVIOUS</button>
									<button type="button" class="btn btn-primary pull-right"
										onclick="$('#myForm').trigger('submit');">SAVE</button>
								</div>

							</div>
						</div>

					</div>
				</div>
			</section>
		</div>

		<div class="control-sidebar-bg"></div>
	</div>
	
</from>

	<script src="bower_components/jquery/dist/jquery.min.js"></script>
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.extensions.js"></script>
	<script src="bower_components/moment/min/moment.min.js"></script>
	<script
		src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>
	<script
		src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>
	<script
		src="bower_components/bootstrap-colorpicker/dist/js/bootstrap-colorpicker.min.js"></script>
	<script src="plugins/timepicker/bootstrap-timepicker.min.js"></script>
	<script
		src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	<script src="plugins/iCheck/icheck.min.js"></script>
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	<script src="${pageContext.request.contextPath}/js/investmentSection .js"></script>
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>

	<script type="text/javascript">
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
	</script>

	<script type="text/javascript">
		function getAllBranchName() {

			$.ajax({
				type : "get",
				contentType : "application/json",
				url : 'getAllBranch',
				asynch : false,

				success : function(data) {

					var appenddata1 = "";

					for (var i = 0; i < data.length; i++) {
						appenddata1 += "<option value='" + data[i].name + "'>"
								+ data[i].name + "</option>";
					}

					$("#CSPName").append(appenddata1);
				},

				error : function() {
					alert("Device control failed");
				}
			});
		}
	</script>

		
<script>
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
                            .text(data[i].customerId)
                            .attr("data-name", data[i].customerName)
                    );
                }

                dropdown.trigger("change.select2");

                console.log("Members loaded:", data.length);
            },

            error: function(xhr) {
                console.log("Error:", xhr.status, xhr.responseText);
                alert("Unable to load customer list.");
            }
        });
    }

    function getByDataBySearchMemberCode() {
        var selectedOption = $("#searchMemberCode option:selected");
        var memberName = selectedOption.attr("data-name");

        $("#memberName").val(memberName || "");
    }

    $(document).ready(function() {
        getAllClients();
    });
</script>


	<script>
		$(document).rea	dy(function() {

			// Load registered members from Spring Boot API
			getAllClients();

			$("#myForm").submit(function(e) {

				e.preventDefault();

				var formData = new FormData($(this)[0]);

				if ($("#policyDate").val() == "") {
					alert("Enter the Policy Date.");
					return;
				}

				if ($("#searchMemberCode").val() == "") {
					alert("Enter the Member Code.");
					return;
				}

				if ($("#memberName").val() == "") {
					alert("Enter the Member Name");
					return;
				}

				if ($("#dob").val() == "") {
					alert("Enter the DOB");
					return;
				}

				if ($("#phoneno").val() == "") {
					alert("Enter the Phone No");
					return;
				}

				if ($("#address").val() == "") {
					alert("Enter the Address");
					return;
				}

				if ($("#district").val() == "") {
					alert("Enter the District");
					return;
				}

				if ($("#state").val() == "") {
					alert("Enter the State");
					return;
				}

				if ($("#pinCode").val() == "") {
					alert("Enter the pin");
					return;
				}

				if ($("#branchName").val() == "") {
					alert("Enter the Branch Name");
					return;
				}

				if ($("#modeOfOp").val() == "") {
					alert("Enter the Mode of Operation");
					return;
				}

				if ($("#mDate").val() == "") {
					alert("Enter the Maturity Date");
					return;
				}

				if ($("#schemeType").val() == "") {
					alert("Enter the Scheme Type");
					return;
				}

				if ($("#schemeName").val() == "") {
					alert("Enter the Scheme Name");
					return;
				}

				if ($("#mode").val() == "") {
					alert("Enter the Mode");
					return;
				}

				if ($("#misMode").val() == "") {
					alert("Enter MIS Mode");
					return;
				}

				if ($("#policyAmount").val() == "") {
					alert("Enter the Policy Amount");
					return;
				}

				if ($("#totalDeposit").val() == "") {
					alert("Enter Deposit Amount");
					return;
				}

				if ($("#maturityAmount").val() == "") {
					alert("Maturity Amount");
					return;
				}

				if ($("#mISInterest").val() == "") {
					alert("Enter the MIS Interest");
					return;
				}

				if ($("#filetag").val() == "") {
					alert("Choose The Photo");
					return;
				}

				if ($("#secondfiletag").val() == "") {
					alert("Choose The Signature");
					return;
				}

				if ($("#paymode").val() == "") {
					alert("Enter the PayMode");
					return;
				}

				if ($("#advisorCode").val() == "") {
					alert("Enter the Advisor Code");
					return;
				}

				if ($("#advisorName").val() == "") {
					alert("Enter Advisor Name");
					return;
				}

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

				        console.log(xhr.responseText);

				        alert("Investment Save Failed! Check console.");

				    }

				});
		});
	</script>

	<script>
		var fileTag = document.getElementById("filetag"), preview = document
				.getElementById("preview"), secondfiletag = document
				.getElementById("secondfiletag"), secondpreview = document
				.getElementById("secondpreview");

		fileTag.addEventListener("change", function() {
			changeImage(this);
		});

		secondfiletag.addEventListener("change", function() {
			changeImage2(this);
		});

		function changeImage(input) {

			var reader;

			if (input.files && input.files[0]) {

				reader = new FileReader();

				reader.onload = function(e) {
					preview.setAttribute('src', e.target.result);
				}

				reader.readAsDataURL(input.files[0]);
			}
		}

		function changeImage2(input) {

			var reader;

			if (input.files && input.files[0]) {

				reader = new FileReader();

				reader.onload = function(e) {
					secondpreview.setAttribute('src', e.target.result);
				}

				reader.readAsDataURL(input.files[0]);
			}
		}
	</script>

	<script>
		function loadSchemeNames() {

			var schemeType = $("#schemeType").val();
			var dropdown = $("#schemeName");
			var apiUrl = "";

			dropdown.empty();
			dropdown.append('<option value="">Select Scheme</option>');

			if (schemeType === "") {
				return;
			}

			if (schemeType === "RD") {
				apiUrl = "/api/policies/getRDPlans";
			} else if (schemeType === "MIS") {
				apiUrl = "/api/policies/getMISDPlans";
			} else if (schemeType === "FD") {
				apiUrl = "/api/policies/getFDPlans";
			} else if (schemeType === "DRD") {
				apiUrl = "/api/policies/getDDPlans";
			}

			$
					.ajax({

						type : "GET",
						url : apiUrl,
						dataType : "json",

						success : function(data) {

							if (!data || data.length === 0) {
								dropdown
										.append('<option value="">No Plans Available</option>');
								return;
							}

							$.each(data, function(index, plan) {

								$("<option></option>").val(plan.planName).text(
										plan.planName).data("plan", plan)
										.appendTo(dropdown);

							});

							console.log("Plans loaded:", data);

						},

						error : function(xhr) {

							console.log(xhr.responseText);
							alert("Unable to load Scheme Names.");

						}

					});
		}
	</script>
	<script>
		function getPlanFrequency(interval) {

			interval = (interval || "").toLowerCase();

			if (interval.includes("daily"))
				return 365;
			if (interval.includes("monthly"))
				return 12;
			if (interval.includes("quarter") || interval.includes("quater"))
				return 4;
			if (interval.includes("half"))
				return 2;
			if (interval.includes("yearly"))
				return 1;

			return 12;
		}

		// Selected plan details

		function getSelectedPlan() {

			return $("#schemeName option:selected").data("plan");
		}

		// Plan select hone par term fill karo

		$("#schemeName").on("change", function() {

			var plan = getSelectedPlan();

			if (!plan) {
				$("#term").val("");
				return;
			}

			$("#term").val(plan.term);

			calculateInvestment();
		});

		// Amount ya term change hone par calculation

		$("#policyAmount, #term").on("input", function() {
			calculateInvestment();
		});

		function calculateInvestment() {

			var plan = getSelectedPlan();

			if (!plan)
				return;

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

			// DAILY DEPOSIT

			if (type === "DRD") {

				total = amount * term;

				for (var d = 1; d <= term; d++) {

					maturity += amount
							* Math.pow(1 + annualRate / frequency, frequency
									* ((term - d + 1) / 365));
				}
			}

			// RECURRING DEPOSIT

			else if (type === "RD") {

				total = amount * term;

				for (var m = 1; m <= term; m++) {

					maturity += amount
							* Math.pow(1 + annualRate / frequency, frequency
									* ((term - m + 1) / 12));
				}
			}

			// FIXED DEPOSIT

			else if (type === "FD") {

				total = amount;

				if ((plan.interestType || "").toLowerCase() === "simple") {

					interest = amount * annualRate * term;
					maturity = total + interest;

				} else {

					maturity = amount
							* Math.pow(1 + annualRate / frequency, frequency
									* term);
				}
			}

			// MONTHLY INCOME SCHEME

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
	</script>

</body>
</html>