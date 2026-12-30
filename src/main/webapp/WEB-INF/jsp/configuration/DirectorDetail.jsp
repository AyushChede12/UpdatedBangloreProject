<jsp:include page="../header.jsp" />
<script src="jquery-3.6.3.min.js"></script>
<script>
	$(document).ready(function() {
		$("#branchTable").hide();

		$("#hide").click(function() {
			$("#branchTable").hide();
			$("#show").show();
			$("#hide").hide();
		});

		$("#show").click(function() {
			$("#branchTable").show();
			$("#hide").show();
			$("#show").hide();
		});
	});

	function calculate() {
		var FaceValue = document.getElementById('shareNominalValue').value;
		var ShareAmount = document.getElementById('shareAmount').value;
		var NoOfShare = document.getElementById('noOfShare');
		var result = (10 * ShareAmount);
		noOfShare.value = result;
	}
</script>
<body
	onload="getAllDirectorMaster();setBranchInSelectOption();fetchDepositeAccount()"
	class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<!-- <form method="post" action="saveDirectorMaster" modelAttribute="saveDirectorMaster"  id="form1" name="addDirector"  enctype="multipart/form-data"> -->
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
					<b>CUSTOMIZATION</b>
				</h1>
				<h5 style="margin-left: 18px;">ADD EXECUTIVE/FOUNDER</h5>

			</section>
			<form id="myForm" name="myForm" enctype="multipart/form-data">
				<div class="wizard-steps">
					<div class="wizard-step active" id="step1">
						<div class="step-circle">1</div>
						<div class="step-title">EXECUTIVE DETAILS</div>
						<div class="wizard-line"></div>
					</div>

					<div class="wizard-step inactive" id="step2">
						<div class="step-circle">2</div>
						<div class="step-title">PAYMENT DETAILS</div>
					</div>
				</div>
				<section class="content">
					<div class="row" id="executiveForm">
						<div class="col-md-12">
							<div class="form-container">
								<div class="box-header">
									<h3 class="box-title">EXECUTIVE/FOUNDER DETAILS</h3>
								</div>
								<div class="box-body">
									<input type="hidden" name="id" id="id">
									<!-- row 1 -->
									<div class="col-md-12" style="margin-top: 15px;">
										<div class="col-md-3">

											<label>TYPE <strong style="color: Red">*</strong></label> <select
												name="type" id="type" class="form-control"
												style="width: 100%;">
												<option selected="selected" value="">--SELECT--</option>
												<option value="Founder">FOUNDER</option>
												<option value="CoFounder">COFOUNDER</option>
											</select> <span id="typeMsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3">
											<label>BRANCH NAME :</label> <select name="branchName"
												id="branchName" class="form-control">
												<option value="">-- SELECT BRANCH NAME--</option>
											</select> <small id="vbranchname" style="color: red;"></small>
										</div>

										<div class="col-md-3">
											<label>PREFIX <strong style="color: Red">*</strong></label> <select
												name="prefix" id="prefix" class="form-control"
												style="width: 100%;">
												<option value="Mr.">MR.</option>
												<option value="Ms.">MS.</option>
												<option value="Mrs.">MRS.</option>
												<option value="Smt.">SMT.</option>
												<option value="Md.">MD.</option>

											</select> <span id="prefixMsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

										</div>
										<div class="col-md-3">
											<label>FULL NAME <strong style="color: Red">*</strong></label>
											<input name="directorName" type="text" id="fullName"
												class="form-control" Placeholder="ENTER FULL NAME"
												style="text-transform: uppercase;" /> <span
												id="directorNameMsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

									</div>


									<!-- row 2 -->

									<div class="col-md-12" style="margin-top: 15px;">
										<div class="col-md-3">
											<label>DOB</label>

											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="dateOfBirth" type="date" id="dob"
													class="form-control"
													data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
													data-mask="" style="text-transform: uppercase;" /> <span
													id="dateOfBirthMsg"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
											</div>

										</div>

										<div class="col-md-3">
											<label>FOUNDER NO/ DIN/ PROMOTER NO</label> <input
												name="dinNoPromoterNo" type="text" id="founderNo"
												class="form-control"
												Placeholder="ENTER FOUNDER NO/DIN No/PROMOTER NO"
												style="text-transform: uppercase;" /> <span
												id="dinNoPromoterNoMsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3">
											<label for="txtAppointmentDate">APPOINTMENT DATE <strong
												style="color: Red">*</strong>
											</label>

											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="appointmentDate" type="date"
													id="appointmentDate" class="form-control"
													data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
													data-mask="" style="text-transform: uppercase;" /> <span
													id="appointmentDateMsg"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
											</div>
										</div>

										<div class="col-md-3">
											<label>RELATIVE NAME</label> <input name="relativeName"
												type="text" id="relativeName" class="form-control"
												Placeholder="ENTER RELATIVE NAME"
												style="text-transform: uppercase;" />
										</div>

									</div>

									<!-- row 3 -->
									<div class="col-md-12" style="margin-top: 15px;">

										<div class="col-md-3">
											<label>ADDRESS</label> <input name="address" type="text"
												id="address" class="form-control"
												Placeholder="ENTER ADDRESS"
												style="text-transform: uppercase;" />
										</div>

										<div class="col-md-3">

											<label>STATE</label> <input name="state" type="text"
												id="state" class="form-control" Placeholder="ENTER STATE"
												style="text-transform: uppercase;" />
										</div>

										<div class="col-md-3">
											<label>DISTRICT</label> <input name="district" type="text"
												id="district" class="form-control"
												Placeholder="ENTER DISTRICT"
												style="text-transform: uppercase;" />
										</div>

										<div class="col-md-3">
											<label for="txtPin">PIN CODE</label> <input name="pin"
												type="text" maxlength="7" id="pin" class="form-control"
												Placeholder="ENTER PIN" />

										</div>
									</div>

									<!-- row 4  -->
									<div class="col-md-12" style="margin-top: 15px;">

										<div class="col-md-3">
											<label>AADHAR NO.</label> <input name="aadharno" type="text"
												maxlength="12" id="aadharNo" class="form-control"
												Placeholder="ENTER AADHAR NO" />
										</div>

										<div class="col-md-3">
											<label>PAN NO.</label> <input name="panNo" type="text"
												maxlength="10" id="panNo" class="form-control"
												Placeholder="ENTER PAN" style="text-transform: uppercase;" />

										</div>
										<div class="col-md-3">
											<label for="txtMobileNo">MOBILE NO. <strong
												style="color: Red">*</strong>
											</label> <input name="mobileNo" type="text" maxlength="10"
												id="mobileNo" class="form-control"
												Placeholder="ENTER MOBILE NO" autocomplete="off" />

										</div>

										<div class="col-md-3">
											<label for="txtEmailId">EAMIL ID</label> <input
												name="emailId" type="text" id="emailId" class="form-control"
												Placeholder="ENTER EAMIL ID"
												style="text-transform: uppercase;" />

										</div>

									</div>
									<!-- row 5  -->
									<div class="col-md-12" style="margin-top: 15px;">

										<div class="col-md-3">
											<label for="txtShareNominalValue">FACE VALUE</label> <input
												name="shareNominalValue" type="text" oninput="calculate()"
												Placeholder="ENTER FACE VALUE" id="faceValue"
												class="form-control" style="text-transform: uppercase;" />
										</div>

										<div class="col-md-3">
											<label for="txtShareAmount">SHARE AMOUNT <strong
												style="color: Red">*</strong>
											</label> <input name="shareAmount" type="text" id="shareAmount"
												onkeyup="calculate()" class="form-control"
												Placeholder="ENTER SHARE AMOUNT" />
										</div>
										<div class="col-md-3">
											<label for="txtTotalShareValue">NO. OF SHARE</label> <input
												name="noOfShare" type="text" readonly="readonly"
												id="noOfShare" class="form-control"
												Placeholder="NO. OF SHARE" />

										</div>
									</div>



								</div>
								<!-- row 6 -->
								<div class="documents">
									<div class="col-md-12  text-center" style="margin-top: 25px;">
										<div class="col-md-6">
											<div class="box-header with-border text-center">
												<h3 class="box-title">PHOTO</h3>

											</div>
											<input type="file" name="photo" id="photoImg"
												accept="image/*" onchange="previewImage(this,'photo')"
												style="display: none;"> <label for="photoImg">
												<img id="photo" src="../images/upload/upload.png"
												style="width: 150px; height: 150px; border: 1px solid #ccc; cursor: pointer;">
											</label> <span id="vphoto" class="text-danger"></span>
										</div>


										<div class="col-md-6 ">
											<div class="box-header with-border text-center">
												<h3 class="box-title">SIGNATURE</h3>
											</div>
											<input type="file" name="signature" id="signatureImg"
												accept="image/*" onchange="previewImage(this,'signature')"
												style="display: none;"> <label for="signatureImg">
												<img id="signature" src="../images/upload/upload.png"
												style="width: 150px; height: 150px; border: 1px solid #ccc; cursor: pointer;">
											</label> <span id="vsingnature" class="text-danger"></span>
										</div>
									</div>
								</div>
								<!-- FOOTER -->
								<div class="box-footer">
									<button type="button" class="btn btn-success pull-right"
										onclick="goToPaymentDetails()">NEXT</button>
								</div>
							</div>
						</div>
					</div>
					<div class="row" id="paymentDetailsSection" style="display: none;">
						<div class="col-md-12 ">
							<div class="form-container">
								<div class="box-header  ">
									<h3 class="box-title">PAYMENT DETAILS</h3>
								</div>
								<div class="box-body">
									<div class="col-md-6" style="margin-top: 15px;">
										<label>PAYMENT BY<strong style="color: Red">*</strong></label>
										<select onchange="callthedepostnumber(this.value);"
											name="paymode" id="paymentMode" class="form-control"
											style="width: 100%;">
											<option selected value="Cash">CASH</option>
											<option value="Cheque">CHEQUE</option>
											<option value="Online">ONLINE</option>
											<option value="NEFT">NEFT</option>
										</select>
									</div>

									<div id="chequeNoDiv" class="col-md-6"
										style="margin-top: 15px; display: none;">
										<label>CHEQUE NO</label> <input name="chequeNO" type="text"
											id="chequeNO" class="form-control"
											placeholder="ENTER CHEQUE NO" />
									</div>

									<div id="chequeDateDiv" class="col-md-6"
										style="margin-top: 15px; display: none;">
										<label>CHEQUE DATE</label> <input name="chequeDate"
											type="date" id="chequeDate" class="form-control" />
									</div>

									<div id="depositDiv" class="col-md-6"
										style="margin-top: 15px; display: none;">
										<label>DEPOSIT A/C</label> <input name="deposite" type="text"
											id="deposite" class="form-control"
											placeholder="ENTER DEPOSIT A/C" />
									</div>

									<div id="referenceDiv" class="col-md-6"
										style="margin-top: 15px; display: none;">
										<label>REFERENCE NO</label> <input name="referenceNo"
											type="text" id="referenceNo" class="form-control"
											placeholder="ENTER REFERENCE NO" />
									</div>
								</div>
								<div class="box-footer" style="margin-top: 15px;">
									<div class="row col-md-12">
										<button type="button" class="btn btn-success"
											onclick="backToShareDetails()">PREVIOUS</button>
										<button type="button" name="save" value="Save" id="save"
											onclick="saveExecutiveFounder()"
											class="btn btn-success pull-right margin-r-5">Save</button>
										<button type="button" name="update" value="update" id="update"
											onclick="updateExecutiveFounder()"
											class="btn btn-success pull-right margin-r-5">Update</button>
										<button type="button" name="hide" value="hide" id="hide"
											class="btn btn-success pull-right margin-r-5"
											style="display: none;">Hide</button>
										<button type="button" name="show" value="show" id="show"
											class="btn btn-success pull-right margin-r-5">Show</button>
									</div>
								</div>

							</div>
							<div class="form-container table-responsive" id="branchTable">
								<div class="box-body">

									<table
										class="table table-bordered table-hover table-striped custom-table datatable">
										<thead>
											<tr>
												<th scope="col">Director ID</th>
												<th scope="col">Type</th>
												<th scope="col">Full Name</th>
												<th scope="col">DIN No.</th>
												<th scope="col">AppDate</th>
												<th scope="col">Share Amount</th>
												<th scope="col">No. Of Share</th>
												<th scope="col">Payment By</th>
												<th scope="col">Edit</th>
												<th scope="col">Delete</th>
											</tr>
										</thead>
										<tbody id="categoryTable">
											<!-- dynamic rows -->
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</section>
			</form>
		</div>
	</div>








	<!-- /.content-wrapper -->
	<div class="control-sidebar-bg"></div>
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/customization/ExecutiveFounder.js"></script>

	<!-- <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
	<script src="bower_components/jquery/dist/jquery.min.js"></script>
	Bootstrap 3.3.7
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	InputMask
	<script src="plugins/input-mask/jquery.inputmask.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.extensions.js"></script>
	date-range-picker
	<script src="bower_components/moment/min/moment.min.js"></script>
	<script
		src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>
	bootstrap datepicker
	<script
		src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>
	bootstrap color picker
	<script
		src="bower_components/bootstrap-colorpicker/dist/js/bootstrap-colorpicker.min.js"></script>
	bootstrap time picker
	<script src="plugins/timepicker/bootstrap-timepicker.min.js"></script>
	SlimScroll
	<script
		src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	iCheck 1.0.1
	<script src="plugins/iCheck/icheck.min.js"></script>
	FastClick
	<script src="bower_components/fastclick/lib/fastclick.js"></script> -->
	<!-- AdminLTE App -->

	<!-- AdminLTE for demo purposes -->
	<!-- 	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	<script src="${pageContext.request.contextPath}/js/config.js"></script>
	Select2
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script> -->
	<script>
		function previewImage(input, previewId) {

			if (input.files && input.files[0]) {

				let file = input.files[0];

				// ✅ image validation
				if (!file.type.startsWith("image/")) {
					alert("Please select a valid image file");
					input.value = "";
					return;
				}

				let reader = new FileReader();

				reader.onload = function(e) {
					$("#" + previewId).attr("src", e.target.result);
					alert("File uploaded successfully");
				};

				reader.readAsDataURL(file);
			}
		}
	</script>

	<script>
		function goToPaymentDetails() {

			$("#executiveForm").hide();
			$("#paymentDetailsSection").show();

			$("#step1").removeClass("active").addClass("completed");
			$("#step2").removeClass("inactive").addClass("active");
		}

		function backToShareDetails() {
			$("#paymentDetailsSection").hide();
			$("#executiveForm").show();

			$("#step2").removeClass("active").addClass("inactive");
			$("#step1").removeClass("completed").addClass("active");
		}
	</script>

	<script>
		function callthedepostnumber(paymode) {

			// first sagle hide
			$("#chequeNoDiv").hide();
			$("#chequeDateDiv").hide();
			$("#depositDiv").hide();
			$("#referenceDiv").hide();

			if (paymode === "Cheque") {
				$("#chequeNoDiv").show();
				$("#chequeDateDiv").show();
				$("#depositDiv").show();
			} else if (paymode === "Online" || paymode === "NEFT") {
				$("#depositDiv").show();
				$("#referenceDiv").show();
			}
			// Cash sathi kahi pan show nahi
		}
	</script>


	<!-- </form> -->
</body>
</html>