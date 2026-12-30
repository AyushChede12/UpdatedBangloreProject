<%@page import="java.util.List"%>
<jsp:include page="../header.jsp" />
<body
	onload="getAllLoanId();getAllLoanPlanName();getAllItemMasterName();getAllILockerName();getAllPurityMasterName();fetchAllMember()"
	class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<form method="post" action="GroupPayment" modelAttribute="GroupPayment"
		id="form1">
		<div
			style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
			<!-- Header Start-->
			<jsp:include page="../menu.jsp" />
			<!-- Header End -->
			<!-- Left side column. contains the logo and sidebar -->
			<!-- Aside Menu Start-->
			<jsp:include page="../asideMenu.jsp" />
			<!-- Aside Menu end -->

			<!-- Content Wrapper. Contains page content -->
			<div class="content-wrapper" style="min-height: 1105.75px;">
				<section class="content-header">
					<h1 id="ContentPlaceHolder1_IdHeader">
						<b>GROUP MANAGEMENT</b>
					</h1>
					<h5 style="margin-left: 18px;">GROUP LOAN PAYMENT</h5>
					<ol class="breadcrumb">
						<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
						<li><a href="#">Dashboard</a></li>
						<li class="active">Loan Details</li>
					</ol>
				</section>
				<div class="wizard-steps">
					<div class="wizard-step active" id="step1">
						<div class="step-circle">1</div>
						<div class="step-title">LOAN PLAN DETAILS</div>
						<div class="wizard-line"></div>
					</div>
					<div class="wizard-step inactive" id="step2">
						<div class="step-circle">2</div>
						<div class="step-title">DEDUCTION DETAILS</div>
					</div>
					<div class="wizard-step inactive" id="step3">
						<div class="step-circle">3</div>
						<div class="step-title">PAYMENT DETAILS</div>
					</div>

				</div>

				<section class="content">
					<div id="ContentPlaceHolder1_idSearch" class="row">
						<div class="col-md-12">
							<div class="box box-warning form-container">
								<div class="box-header ">
									<h3 class="box-title">Search Details</h3>
								</div>
								<div class="form-horizontal">
									<div class="box-body">
										<div class="col-md-6" style="margin-top: 15px;">

											<label>Select by LoanID <strong style="color: Red">*</strong>
											</label> <select name="searchLoanID" id="searchLoanID"
												class="form-control select2" style="width: 100%;">
												<option selected="selected" value=""></option>
											</select>

										</div>
									</div>
								</div>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-md-12">
							<div class="box box-info form-container" id="loanSection">
								<div class="box-header ">
									<h3 class="box-title">Loan Details</h3>
								</div>
								<div class="box-body">

									<div class="col-md-3" style="margin-top: 15px;">
										<label>Loan Date <strong style="color: Red">*</strong></label>

										<div class="input-group date">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="loanDate" type="date" id="loanDate"
												class="form-control"
												data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
												data-mask="" />
										</div>
										<span id="ContentPlaceHolder1_RequiredFieldValidator5"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Loan Date</span>
									</div>

									<div class="col-md-3" style="margin-top: 15px;">
										<label>Search Member <strong style="color: Red">*</strong></label>



										<select name="searchMemberCode" id="searchMemberCode"
											onchange="displayMemberDetails()"
											class="form-control select2" style="width: 100%;">
											<option value="">Select Member</option>


										</select> <span
											id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
											Member Code</span>

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label>Relative Details <strong style="color: Red">*</strong>
										</label> <input name="relativeDetails" type="text" readonly="readonly"
											id="relativeDetails" class="form-control"
											PlaceHolder="Enter Relative Name &amp; Relation" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidatorBranchCode"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Relative Name & Relation</span>

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="txtDOB">DOB <strong style="color: Red">*</strong>
										</label>

										<div class="input-group date" style="width: 100%;">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="dob" type="text" value="01/08/2022"
												readonly="readonly" id="dob" class="form-control"
												data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
												data-mask="" />
										</div>
									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label>AGE <strong style="color: Red">*</strong>
										</label> <input name="age" type="text" value="0" maxlength="2"
											readonly="readonly" id="age" class="form-control"
											Placeholder="Enter Age"
											onkeypress="return isNumberOnlyKey(this, event);"
											autocomplete="off" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidator12"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Age</span>

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="txtPhoneno">Mobile No <strong
											style="color: Red">*</strong>
										</label> <input name="phoneno" type="text" maxlength="10"
											readonly="readonly" id="phoneno" class="form-control"
											Placeholder="Enter Mobile No" autocomplete="off"
											onkeypress="return isNumberOnlyKey(this, event);" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidator8"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Phone No</span>

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="txtSMSStatus">SMS Status </label> <input
											name="smsStatus" type="text" readonly="readonly"
											id="smsStatus" class="form-control"
											PlaceHolder="Enter SMS Status" />

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="txtAddress">Address <strong
											style="color: Red">*</strong>
										</label>

										<textarea name="address" rows="2" cols="20"
											readonly="readonly" id="address" class="form-control"
											Placeholder="Enter Addess">
                                 </textarea>
										<span id="ContentPlaceHolder1_RequiredFieldValidator3"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Address</span>

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="txtPin">Pin Code <strong
											style="color: Red">*</strong>
										</label> <input name="pin" type="text" maxlength="6"
											readonly="readonly" id="pin" class="form-control"
											Placeholder="Enter Pincode" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidator4"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											PIN</span>

									</div>


									<div class="col-md-3" style="margin-top: 15px;">
										<label>Branch Name <strong style="color: Red">*</strong></label>

										<select name="cspName" id="cspName" class="form-control"
											style="width: 100%;">
											<option value="">Select Branch</option>


										</select>

									</div>
									<div id="ContentPlaceHolder1_updtpnl" style="margin-top: 15px;">
										<div class="col-md-3" style="margin-top: 15px;">
											<label>Loan Plan Name <strong style="color: Red">*</strong>
											</label> <select name="loanPlanName" id="loanPlanName"
												class="form-control" style="width: 100%;"
												onchange="displayLoanMasterDetails()">
												<option value="">Select loan Plan Master</option>


											</select>
										</div>
									</div>
									<div class="col-md-3" style="margin-top: 15px;"
										style="margin-top: 15px;">
										<label for="txtLoanROI">Loan Type <strong
											style="color: Red">*</strong>
										</label> <input name="loanType" type="text" readonly="readonly"
											id="loanType" class="form-control" PlaceHolder="Loan Type" />

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="ddlPlanTerm">Plan Term <strong
											style="color: Red">*</strong>
										</label> <input name="planTerm" type="text" readonly="readonly"
											id="planTerm" class="form-control" PlaceHolder="Plan Term" />


									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="ddlLoanMode">Loan Mode <strong
											style="color: Red">*</strong>
										</label> <input name="mode" type="text" readonly="readonly" id="mode"
											class="form-control" PlaceHolder="Enter Mode" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidator1"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Mode</span>
									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label>ROI(%)</label> <input name="loanROI" type="text"
											readonly="readonly" id="loanROI" class="form-control"
											PlaceHolder="Enter Loan ROI" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidatorLoanROI"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Loan ROI</span>
									</div>

									<div class="col-md-3" style="margin-top: 15px;">
										<label>Loan Amount <strong style="color: Red">*</strong></label>

										<input name="loanAmount" type="text"
											onkeypress="inputLoanAmount()" id="loanAmount"
											class="form-control" PlaceHolder="Enter Loan Amount"
											onpaste="return false" autocomplete="off" /> <span
											id="loanAmountMsg"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Loan Amount</span>

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="txtROIType">ROI Type <strong
											style="color: Red">*</strong>
										</label> <input name="ROIType" type="text" readonly="readonly"
											id="ROIType" class="form-control"
											PlaceHolder="Enter ROI Type" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidatortxtROIType"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											ROI Type</span>

									</div>
									<div class="col-md-3" style="margin-top: 15px;">
										<label for="txtEMIAmount">EMI Amount <strong
											style="color: Red">*</strong>
										</label> <input name="emiAmount" type="text" readonly="readonly"
											id="emiAmount" class="form-control"
											PlaceHolder="Enter EMI Amount" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidatortxtEMIAmount"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											EMI Amount</span>

									</div>

									<div class="col-md-3" style="margin-top: 15px;">
										<label for="txtLoanPurpose">Loan Purpose <strong
											style="color: Red">*</strong>
										</label> <input name="loanPurpose" type="text" id="loanPurpose"
											class="form-control" PlaceHolder="Enter Loan Purpose" /> <span
											id="loanPurposeMsg"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
											Loan Purpose</span>

									</div>
									<div class="col-md-12" style="margin-top: 15px;">

										<div class=" col-md-3"
											style="display: flex; margin: 15px 0 30px;">
											<div class="box-body">
												<div>
													<h4>
														<b>LOGO</b>
													</h4>
													<p class="help-block">MAXIMUM 10MB</p>
												</div>
												<div class="col-md-3">

													<div class="text-center">
														<img id="preview" class="profile-user-img"
															src="upload_Files/${Logo}" alt="Image"
															style="height: 110px; width: 110px;"> <input
															type="file" name="filetag" id="filetag" />
													</div>

												</div>
												<!-- <div class="clearfix"></div> -->
											</div>


											<div class="box-body">
												<div>
													<h4>
														<b>SIGNATURE</b>
													</h4>
													<p class="help-block">MAXIMUM 10MB</p>
												</div>
												<div class="col-md-3">

													<div class="text-center">
														<img id="secondpreview" class="profile-user-img"
															src="upload_Files/${Signature}" alt="Image"
															style="height: 110px; width: 110px;"> <input
															type="file" name="secondfiletag" id="secondfiletag" />
													</div>

												</div>
												<!-- <div class="clearfix"></div> -->
											</div>

										</div>
									</div>


								</div>
								<div class="box-footer">
									<button type="button" class="btn btn-success pull-right"
										onclick="goToDeductionDetails()">Next</button>
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-md-12">

							<div class="box box-danger form-container" id="deductionSection"
								style="display: none;">
								<div class="box-header ">
									<h3 class="box-title">Deduction Details</h3>
								</div>
								<div class="box-body">

									<div id="ContentPlaceHolder1_uppnlde">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="txtProcessingFee">Processing Fee<strong
												style="color: Red">*</strong>
											</label> <input name="processingFee" type="text" id="processingFee"
												class="form-control" />

										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="txtLegalAmt">Legal Amt<strong
												style="color: Red">*</strong>
											</label> <input name="legalAmt" type="text" id="legalAmt"
												class="form-control" />

										</div>
									</div>
									<div id="ContentPlaceHolder1_uppnkad">
										<div class="col-md-3" style="margin-top: 15px;">
											<label>Advisor/Collector Code <strong
												style="color: Red">*</strong>
											</label> <input name="advisorCode" type="text" id="advisorCode"
												class="form-control"
												placeholder="Enter Advisor/Collector Code" /> <span
												id="advisorCodeMsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

										</div>
									</div>


									<div id="ContentPlaceHolder1_upduc">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="txtGST">GST<strong style="color: Red">*</strong></label>

											<input name="GST" type="text" id="GST" class="form-control" />

										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="txtInsuranceAmt">Insurance Amt<strong
												style="color: Red">*</strong>
											</label> <input name="insuranceAmt" type="text" id="insuranceAmt"
												class="form-control" />

										</div>
									</div>
									<div id="ContentPlaceHolder1_uppnladname">
										<div class="col-md-3" style="margin-top: 15px;">
											<label>Advisor/Collector Name <strong
												style="color: Red">*</strong>
											</label> <input name="advisorName" type="text" id="advisorName"
												class="form-control"
												placeholder="Enter Advisor/Collector Name" /> <span
												id="advisorName"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												Advisor/Collector Name</span>

										</div>
									</div>

								</div>
								<div class="box-footer">
									<div class="row col-md-12">
										<button type="button" class="btn btn-success"
											onclick="backToLoanDetails()">PREVIOUS</button>
										<button type="button" class="btn btn-success pull-right"
											onclick="goToPaymentDetails()">Next</button>
									</div>
								</div>
							</div>

						</div>


						<div id="ContentPlaceHolder1_idpay" class="row">
							<div class="col-md-12">
								<div class="box box-danger form-container" id="paymentSection"
									style="display: none;">
									<div class="box-header ">
										<h3 class="box-title">Payment Details</h3>
									</div>
									<div class="box-body">
										<div class="col-md-3">

											<label for="drpPaymentBy">Chrg. Deduct by Cash</label> <select
												name="ddlcharges" id="ddlcharges" class="form-control"
												style="width: 100%;">
												<option selected="selected" value="YES">YES</option>
												<option value="NO">NO</option>
											</select>
										</div>

										<div class="col-md-3">
											<label>Payment Date <strong style="color: Red">*</strong>
											</label>

											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="payDate" type="date" value="01/08/2022"
													id="payDate" class="form-control"
													data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
													data-mask="" />
											</div>

										</div>
										<div class="col-md-3">
											<label for="txtProcessingFee">Payment Status</label> <input
												name="paymentStatus" type="text" readonly="readonly"
												id="paymentStatus" class="form-control"
												style="font-weight: bold;" />

										</div>
										<div class="col-md-3">
											<label for="drpPaymentBy">Payment By <strong
												style="color: Red">*</strong>
											</label> <select name="paymode" id="paymode" class="form-control"
												style="width: 100%;">
												<option selected="selected" value="Cash">Cash</option>
												<option value="Cheque">Cheque</option>
												<option value="Online">Online</option>
												<option value="NEFT">NEFT</option>
												<option value="SBAccount">SBAccount</option>
											</select>

										</div>

										<div class="col-md-3">

											<label>Pay Remarks</label> <input name="remarks" type="text"
												id="remarks" class="form-control" />

										</div>
									</div>
									<div class="box-footer">
										<div class="row col-md-12">
											<button type="button" class="btn btn-success"
												onclick="backToDeductionDetails()">PREVIOUS</button>
											<button type="submit"
												name="ctl00$ContentPlaceHolder1$btnSave" id="button"
												class="btn btn-success pull-right margin-r-5">Payment
											</button>
										</div>
									</div>
								</div>

							</div>
						</div>
					</div>
				</section>
			</div>
			<!-- /.content-wrapper -->
			<div class="control-sidebar-bg"></div>
		</div>
		<script src="bower_components/jquery/dist/jquery.min.js"></script>
		<!-- Bootstrap 3.3.7 -->
		<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
		<!-- InputMask -->
		<script src="plugins/input-mask/jquery.inputmask.js"></script>
		<script src="plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
		<script src="plugins/input-mask/jquery.inputmask.extensions.js"></script>
		<!-- date-range-picker -->
		<script src="bower_components/moment/min/moment.min.js"></script>
		<script
			src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>
		<!-- bootstrap datepicker -->
		<script
			src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>
		<!-- bootstrap color picker -->
		<script
			src="bower_components/bootstrap-colorpicker/dist/js/bootstrap-colorpicker.min.js"></script>
		<!-- bootstrap time picker -->
		<script src="plugins/timepicker/bootstrap-timepicker.min.js"></script>
		<!-- SlimScroll -->
		<script
			src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
		<!-- iCheck 1.0.1 -->
		<script src="plugins/iCheck/icheck.min.js"></script>
		<!-- FastClick -->
		<script src="bower_components/fastclick/lib/fastclick.js"></script>
		<!-- AdminLTE App -->
		<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
		<!-- AdminLTE for demo purposes -->
		<script src="${pageContext.request.contextPath}/js/demo.js"></script>
		<!-- Select2 -->
		<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	</form>
	<script>
		function goToDeductionDetails() {
			$("#loanSection").hide();
			$("#deductionSection").show();

			$("#step1").removeClass("active").addClass("completed");
			$("#step2").removeClass("inactive").addClass("inactive");
		}
		function backToLoanDetails() {
			$("#deductionSection").hide();
			$("#loanSection").show();

			$("#step2").removeClass("active").addClass("inactive");
			$("#step1").removeClass("completed").addClass("active");
		}
		function goToPaymentDetails() {
			$("#deductionSection").hide();
			$("#paymentSection").show();

			$("#step2").removeClass("active").addClass("completed");
			$("#step3").removeClass("inactive").addClass("inactive");
		}
		function backToDeductionDetails() {
			$("#paymentSection").hide();
			$("#deductionSection").show();

			$("#step3").removeClass("active").addClass("inactive");
			$("#step2").removeClass("completed").addClass("active");
		}
	</script>
</body>
<!-- Dk/Admin/GoldLoanApplication.aspx?Type=Payment EDB D 09:27:11 GMT -->
</html>
