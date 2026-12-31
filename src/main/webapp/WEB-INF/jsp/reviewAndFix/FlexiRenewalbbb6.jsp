<jsp:include page="../header.jsp" />
<body onload="PolicyNoInDropdown(); BranchNameForFlexiDeposit();"
	class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<!--     <form method="post" action="http://admin:eqfi%23123@eqfinidhi.eadmin.in/Admin/FlexiRenewal.aspx?IsModification=true" onsubmit="javascript:return WebForm_OnSubmit();" id="form1"> -->
	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
		<!-- Header Start-->
		<jsp:include page="../menu.jsp" />
		<!-- Header End -->
		<!-- Left side column. contains the logo and sidebar -->
		<!-- Aside Menu Start-->
		<jsp:include page="../asideMenu.jsp" />
		<!-- Aside Menu end -->
		<!-- Left side column. contains the logo and sidebar -->
		<!-- Content Wrapper. Contains page content -->
		<div class="content-wrapper" style="min-height: 1105.75px;">
			<section class="content-header">
				<h1 id="ContentPlaceHolder1_IdHeader">
					<b>REVIEW & FIX</b>
				</h1>
				<h5 style="margin-left: 18px;">FLEXIBLE TRANSACTION REMOVAL</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Deposit/Withdrawal</li>
				</ol>
			</section>
			<section class="content">

				<div class="row">
					<div class="col-md-12">

						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Policy Details</h3>
							</div>

							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Txn Date<strong
											style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="ctl00$ContentPlaceHolder1$txtTDate" type="date"
													id="ContentPlaceHolder1_txtTDate" class="form-control"
													data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
													data-mask="" />
											</div>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Branch Name<strong
											style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<select name="ctl00$ContentPlaceHolder1$ddlBranchName"
												id="branchName" class="form-control select2"
												style="width: 100%;">
												<option value="" selected="selected">--Select--</option>
											</select> <span
												id="ContentPlaceHolder1_RequiredFieldValidatorddlBranchName"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
												Branch Name</span>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Select Policy
											No.<strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<select
												onchange="investmentSectionDailyFlexiTransactionDelete()"
												name="searchbyPolicyNo" id="searchbyPolicyNo"
												class="form-control select2" style="width: 100%;">
												<option selected="selected" value="">--Select--</option>
											</select> <span
												id="ContentPlaceHolder1_RequiredFieldValidatorAccountNo"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
												Account No.</span>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Emp. Code<strong
											style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtEmpCode"
												type="text" readonly="readonly"
												placeholder="Enter Emp. Code"
												id="ContentPlaceHolder1_txtEmpCode" class="form-control" />
											<span id="ContentPlaceHolder1_RequiredFieldValidator3"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												Emp. Code</span>
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Member Code<strong
											style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtMemberCode"
												type="text" readonly="readonly"
												id="ContentPlaceHolder1_txtMemberCode" class="form-control"
												Placeholder="Enter Member Code" /> <span
												id="ContentPlaceHolder1_RequiredFieldValidatorMembercode"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												Member Code</span>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Name<strong
											style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtACHolderName"
												type="text" readonly="readonly"
												id="ContentPlaceHolder1_txtACHolderName"
												class="form-control" Placeholder="Enter A/C Holder Name" />
											<span id="ContentPlaceHolder1_RequiredFieldValidator1"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												A/C Holder Name</span>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Mobile Number<strong
											style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtMobile" type="text"
												readonly="readonly" id="ContentPlaceHolder1_txtMobile"
												class="form-control" Placeholder="Enter Mobile Number" /> <span
												id="ContentPlaceHolder1_RequiredFieldValidatorMobilenumber"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												Mobile Number</span>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Plan Code<strong
											style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtPlanCode"
												type="text" readonly="readonly"
												id="ContentPlaceHolder1_txtPlanCode" class="form-control"
												Placeholder="Enter Plan Code" /> <span
												id="ContentPlaceHolder1_RequiredFieldValidator2"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												Plan Code</span>
										</div>
									</div>
								</div>
							</div>
						</div>


						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Payment Details</h3>
							</div>
							<div class="box-body form-horizontal">

								<div class="row four-field-row">
									<div class="col-md-4">
										<label class="col-sm-4 control-label">Plan Balance <strong
											style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtBalance"
												type="text" readonly="readonly"
												placeholder="Enter Plan Balance"
												id="ContentPlaceHolder1_txtBalance" class="form-control" />
										</div>
									</div>
									<div class="col-md-4">
										<label for="txtTransactionFor" class="col-sm-4 control-label">Transaction
											For</label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtTransactionFor"
												type="text" id="ContentPlaceHolder1_txtTransactionFor"
												class="form-control" Placeholder="Enter Transaction For" />
										</div>
									</div>
									<div class="col-md-4">
										<label for="txtRemarks" class="col-sm-4 control-label">Remarks
										</label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtRemarks"
												type="text" id="ContentPlaceHolder1_txtRemarks"
												class="form-control" Placeholder="Enter Remarks" />
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-4">
										<label for="ddlTransactionType" class="col-sm-4 control-label">Txn.
											Type<strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<select name="ctl00$ContentPlaceHolder1$ddlTransactionType"
												id="ContentPlaceHolder1_ddlTransactionType"
												class="form-control" style="width: 100%;">
												<option value="" selected="selected">--Select--</option>
												<option value="Deposit">Deposit</option>
												<option value="Withdrawal">Withdrawal</option>
											</select>
										</div>
									</div>
									<div class="col-md-4">
										<label for="txtAmount" class="col-sm-4 control-label">Amount
											<strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<input name="ctl00$ContentPlaceHolder1$txtAmount" type="text"
												id="ContentPlaceHolder1_txtAmount" class="form-control"
												Placeholder="Enter Amount" onpaste="return false"
												onkeypress="return isNumberOnlyKey(this, event);"
												autocomplete="off" /> <span
												id="ContentPlaceHolder1_RequiredFieldValidatorAmount"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												Amount</span>
										</div>
									</div>
									<div class="col-md-4">
										<label for="drpPaymentBy" class="col-sm-4 control-label">Payment
											By <strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<select name="ctl00$ContentPlaceHolder1$ddlPaymode"
												id="ContentPlaceHolder1_ddlPaymode" class="form-control"
												style="width: 100%;">
												<option value="" selected="selected">--Select--</option>
												<option value="Cash">Cash</option>
												<option value="Cheque">Cheque</option>
												<option value="Online">Online</option>
												<option value="NEFT">NEFT</option>
												<option value="SBAccount">SBAccount</option>
											</select>
										</div>
									</div>
								</div>
								<div class="row four-field-row">
									<div class=" col-md-3"
										style="display: flex; margin: 15px 0 30px;">
										<div class="box-body">
											<div>
												<h4>
													<b class="box-title">Photo</b>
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
									</div>
									<div class=" col-md-3"
										style="display: flex; margin: 15px 0 30px;">
										<div class="box-body">
											<div>
												<h4>
													<b class="box-title">Signature</b>
												</h4>
												<p class="help-block">Maximum 10MB</p>
											</div>
											<div class="col-md-3">

												<div class="text-center">
													<img name="secondpreview" id="secondpreview"
														class="profile-user-img"
														src="data:image/png;base64,${aadharPhoto}" alt="image"
														style="height: 110px; width: 115px;" /> <input
														type="file" name="secondfiletag" id="secondfiletag" />
												</div>

											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="box-footer text-center">
								<div class="row col-md-12">
									<input type="submit" name="ctl00$ContentPlaceHolder1$btnDelete"
										value="Delete Last Entry"
										onclick="softdeleteintegrationforFlexiTransactionDelete();"
										id="ContentPlaceHolder1_btnDelete"
										class="btn btn-danger" />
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
	<script src="${pageContext.request.contextPath}/js/Rectification.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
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
	<!-- </form> -->
</body>
<!-- Dk/Admin/FlexiRenewal.aspx?IsModification=true EDB D 09:27:15 GMT -->
</html>
