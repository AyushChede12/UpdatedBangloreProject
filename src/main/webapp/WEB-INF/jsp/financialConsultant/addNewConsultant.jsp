<jsp:include page="../header.jsp" />
<%
String status = (String) request.getAttribute("status");
if (status != null && status.equals("success")) {
%>
<script>
	alert("Saved Successfully");
</script>


<%
}
%>

<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true"
	onload=" <!-- appendSelectMember(); --> RelativeRelationDropdown(); selectPosition(); branchNameList();">
	<!-- <form method="post" action="saveAdvisor" id="form1"
		modelAttribute="user"> -->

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
			<form id="fileUploadForm" method="post"
				action="${pageContext.request.contextPath}/api/financial/saveConsultant"
				enctype="multipart/form-data">

				<section class="content-header">
					<h1 id="ContentPlaceHolder1_IdHeader">
						<b>FINANCIAL/CONSULTANT</b>
					</h1>
					<h5 style="margin-left: 18px;">ADD CONSULTANT</h5>


				</section>
				<div class="wizard-steps">
					<div class="wizard-step active" id="step1">
						<div class="step-circle">1</div>
						<div class="step-title">CONSULTANT DETAILS</div>
						<div class="wizard-line"></div>
					</div>
					<div class="wizard-step inactive" id="step2">
						<div class="step-circle">2</div>
						<div class="step-title">INTRODUCER DETAILS</div>
					</div>

					<div class="wizard-step inactive" id="step3">
						<div class="step-circle">3</div>
						<div class="step-title">PAYMENT DETAILS</div>
					</div>
				</div>
				<style>
.box-body {
	padding: 30px 35px;
}

.four-col-row {
	margin-bottom: 30px;
}

.four-col-row label {
	font-weight: 500;
	margin-bottom: 6px;
}

@media ( max-width : 991px) {
	.col-md-3 {
		margin-bottom: 20px;
	}
}
</style>

				<section class="content ">

					<input type="hidden" id="memberId" name="id" />

					<!-- ================= Advisor / Collector Details ================= -->
					<div class="row " id="advisorDetailsSection">
						<div class="col-md-12">
							<div class="form-container">

								<div class="box-header ">
									<h3 class="box-title">FINANCIAL CONSULTANT DETAILS</h3>
								</div>



								<div class="box-body ">

									<!-- ROW 1 -->
									<div>
										<div class="col-md-3">
											<label>JOINING DATE *</label> <input type="date"
												id="joiningDate" name="joiningDate" class="form-control">
											<span id="vjoiningDate" class="text-danger"></span>

										</div>

										<div class="col-md-3">
											<label>FINANCIAL CODE *</label> <input id="financialCode"
												name="financialCode" class="form-control"
												value="${financialCode} "readonly>
										</div>

										<div class="col-md-3">
											<label>FINANCIAL NAME *</label> <input id="financialName"
												name="financialName" placeholder="ENTER FINANCIAL NAME"
												class="form-control" style="text-transform: uppercase;">
											<span id="vfinancialName" class="text-danger"></span>
										</div>

										<div class="col-md-3">
											<label>DOB *</label> <input type="date" id="dob" name="dob"
												placeholder="ENTER DATE OF BIRTH" class="form-control">
											<span id="vdob" class="text-danger"></span>
										</div>
									</div>

									<!-- ROW 2 -->
									<div>


										<div class="col-md-3" style="margin-top: 15px;">
											<label>AGE</label> <input placeholder="ENTER AGE" id="age"
												name="age" class="form-control" readonly> <span
												id="vage" class="text-danger"></span>
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label>CONTACT NO *</label> <input id="contactNo"
												placeholder="ENTER CONTACT NO" name="contactNo"
												class="form-control"> <span id="vcontactNo"
												class="text-danger"></span>
										</div>

										<!-- <div class="col-md-3" style="margin-top: 15px;">
											<label>Relative Name</label> <input id="relativeName"
												name="relativeName"  class="form-control">
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label>Relation</label> <input id="relativeRelation"
												name="relativeRelation" class="form-control">
										</div> -->
										<div class="col-md-3" style="margin-top: 15px;">
											<label>BRANCH NAME *</label> <select id="branchName"
												name="branchName" class="form-control">
												<option value="">SELECT BRANCH</option>
												<option>RESHIMBAGH</option>
											</select> <span id="vbranchName" class="text-danger"></span>

										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label>ADDRESS *</label>
											<textarea id="address" name="address" class="form-control"
												style="text-transform: uppercase;"></textarea>
											<span id="vaddress" class="text-danger"></span>
										</div>
									</div>

									<!-- ROW 3 -->
									<div>


										<div class="col-md-3" style="margin-top: 15px;">
											<label>DISTRICT *</label> <input id="district"
												placeholder="ENTER DISTRICT" name="district"
												class="form-control" style="text-transform: uppercase;">
											<span id="vdistrict" class="text-danger"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label>STATE *</label> <input id="state" name="state"
												placeholder="ENTER STATE" class="form-control"
												style="text-transform: uppercase;"> <span
												id="vstate" class="text-danger"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label>PIN CODE *</label> <input id="pinCode" name="pinCode"
												placeholder="ENTER PIN CODE" class="form-control"> <span
												id="vpinCode" class="text-danger"></span>
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label>PROFESSION</label> <input id="profession"
												placeholder="ENTER PROFESSION" name="profession"
												class="form-control" style="text-transform: uppercase;">
											<span id="vprofession" class="text-danger"></span>
										</div>
									</div>

									<!-- ROW 4 -->
									<div>


										<div class="col-md-3 pull-left" style="margin-top: 15px;">
											<label>ACADEMIC BACKGROUND</label> <input
												id="academicBackground"
												placeholder="ENTER ACADEMIC BACKGROUND"
												name="academicBackground" class="form-control"
												style="text-transform: uppercase;"> <span
												id="vacademicBackground" class="text-danger"></span>
										</div>

										<!-- <div class="col-md-3" style="margin-top: 15px;">
											<label>Nominee Name</label> <input id="nomineeName"
												name="nomineeName" class="form-control">
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label>Nominee Age</label> <input id="nomineeAge"
												name="nomineeAge" class="form-control">
										</div> -->
									</div>

									<!-- ROW 5 -->
									<div>


										<!-- div class="col-md-3" style="margin-top: 15px;">
											<label>Nominee Relation</label> <select id="relation"
												name="relation" class="form-control"></select>
										</div> -->
									</div>

									<!-- ================= PHOTO & SIGNATURE ================= -->
									<div class="documents">

										<div class="col-md-12  text-center" style="margin-top: 25px;">
											<div class="col-md-6">
												<div class="box-header with-border text-center">
													<h3 class="box-title">PHOTO</h3>

												</div>
												<input type="file" name="aadharCard" id="aadharCard"
													accept="image/*"
													onchange="previewImage(this,'previewFront')"
													style="display: none;"> <label for="aadharCard">
													<img id="previewFront" src="../images/upload/upload.png"
													style="width: 150px; height: 150px; border: 1px solid #ccc; cursor: pointer;">
												</label> <span id="vaadharCard" class="text-danger"></span>
											</div>


											<div class="col-md-6 ">
												<div class="box-header with-border text-center">
													<h3 class="box-title">SIGNATURE</h3>
												</div>
												<input type="file" name="signature" id="signature"
													accept="image/*"
													onchange="previewImage(this,'previewBack')"
													style="display: none;"> <label for="signature">
													<img id="previewBack" src="../images/upload/upload.png"
													style="width: 150px; height: 150px; border: 1px solid #ccc; cursor: pointer;">
												</label> <span id="vsingnature" class="text-danger"></span>
											</div>
										</div>

									</div>


								</div>

								<div class="box-footer">
									<button type="button" class="btn btn-success pull-right"
										onclick="goToInducerDetails()">NEXT</button>
								</div>







							</div>
						</div>
					</div>


					<!-- ================= Introducer Details ================= -->
					<div class="row" id="inducerDetailsSection" style="display: none;">
						<div class="col-md-12">
							<div class="box form-container">
								<div class="box-header ">
									<h3 class="box-title">INTRODUCER DETAILS</h3>
								</div>
								<div class="box-body">

									<div class="row ">
										<div class="col-md-3">
											<label>SELECT POSITION *</label> <select id="position"
												name="position" class="form-control select2">
												<option value="">SELECT</option>
												<option>INTRODUCER</option>
											</select> <span id="vposition" class="text-danger"></span>




										</div>

										<div class="col-md-3">
											<label>REFERENCE CODE *</label> <input id="referenceCode"
												placeholder="ENTER REFERENCE CODE" name="referenceCode"
												class="form-control"> <span id="vreferenceCode"
												class="text-danger"></span>
										</div>

										<div class="col-md-3">
											<label>REFERENCE NAME</label> <input id="referenceName"
												placeholder="ENTER REFERENCE NAME" class="form-control"
												style="text-transform: uppercase;"> <span
												id="vreferenceName" class="text-danger"></span>
										</div>

										<!-- <div class="col-md-3">
										<label>Position *</label> <input id="position" readonly
											class="form-control">
									</div> -->
									</div>

								</div>
								<!-- FOOTER -->
								<div class="box-footer">
									<button type="button" class="btn btn-success"
										onclick="backToAdvisorDetails()">PREVIOUS</button>

									<button type="button" class="btn btn-success pull-right"
										onclick="goToPaymentDetails()">NEXT</button>
								</div>
							</div>

						</div>
					</div>

					<!-- ================= Payment Details ================= -->
					<div class="row" id="paymentDetailsSection" style="display: none;">
						<div class="col-md-12">
							<div class="form-container">
								<div class="box-header ">
									<h3 class="box-title">PAYMENT DETAILS</h3>
								</div>

								<div class="box-body">
									<div class="row ">

										<div class="col-md-3">
											<label>FEES (IF ANY)*</label> <input id="feesIfAny"
												name="feesIfAny" placeholder="ENTER FEES"
												class="form-control"> <span id="vfeesIfAny"
												class="text-danger"></span>
										</div>

										<div class="col-md-3">
											<label>MODE OF PAYMENT *</label> <select id="modeOfPayment"
												name="modeOfPayment" class="form-control">
												<option value="">Select</option>
												<option>CASH</option>
												<option>ONLINE</option>
												<option>CHEQUE</option>
												<option>NEFT</option>
											</select> <span id="vmodeOfPayment" class="text-danger"></span>
										</div>

										<div class="col-md-3">
											<label>FINANCIAL STATUS *</label><br> <label
												class="switch"> <input type="hidden"
												name="financialStatus" value="false"> <input
												type="checkbox" name="financialStatus" value="true"><span
												class="slider round" id="financialStatus"></span>
											</label>

										</div>

										<div class="col-md-3">
											<label>SMS SEND *</label><br> <label class="switch">
												<input type="hidden" name="smsSend" value="false"> <input
												type="checkbox" name="smsSend" value="true"> <span
												class="slider round"></span>
											</label>
										</div>

									</div>

									<div class="row four-col-row" style="margin-top: 15px;">
										<div class="col-md-6">
											<label><b>REMARKS</b></label>
											<textarea id="remarks" name="remarks" class="form-control"
												style="text-transform: uppercase;"></textarea>
										</div>
									</div>

								</div>





								<div class="box-footer text-right ">
									<button type="button" class="btn btn-success pull-left"
										onclick="backToInducerDetails()">PREVIOUS</button>

									<button type="button" id="ContentPlaceHolder1_btnSave"
										class="btn btn-success">SAVE</button>
								</div>



							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-md-12">
							<div class="form-container" style="overflow: auto !important;">
								<!-- <div class="box-body">

									 <a href="#ContentPlaceHolder1_tvChain_SkipLink"><img alt="Skip Navigation Links." src="../WebResource36b9.gif?d=n6roid9SKBH96J-M01DIwXu8AFTlJ0NKCwSCBAM-p8e2lSHer2vgGuJjw3jVuvLHAQmmzlIaZuZsC-ewAFbHN546Bjo9RqSioCmd2B2TAq01&amp;t=637290976998988531" width="0" height="0" style="border-width:0px;" /></a><div id="ContentPlaceHolder1_tvChain" style="font-size:Medium;">
								</div> -->
								<a id="ContentPlaceHolder1_tvChain_SkipLink"></a>
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" id="ContentPlaceHolder1_gdvData"
									class="display nowrap table table-hover table-striped table-bordered"
									id="shareCertificate" style="min-width: 2000px;border-radius: 8px;">
									<caption></caption>
									<tr style="color: White; background-color: #FF5349; ">
										<th style="border-radius: 8px 0 0 ">SLNO</th>
										<th>FINANCIAL CODE</th>
										<th>FINANCIAL NAME</th>
										<th>JOINING DATE</th>
										<th>DOB</th>
										<th>CONTACT NO</th>
										<th>BRANCH</th>
										<th>ADDRESS</th>
										<th>DISTRICT</th>
										<th>STATE</th>
										<th>PIN CODE</th>
										<th>PROFESSION</th>
										<th>ACADEMIC BACKGROUND</th>
										<th>STATUS</th>
										<th>EDIT</th>
										<th style="border-radius: 0 8px 0 0">DELETE</th>
									</tr>

									<tbody id="tableBodyAdvisor">

									</tbody>
								</table>
							</div>
						</div>
					</div>

				</section>
			</form>
		</div>
	</div>






	<!-- /.content-wrapper -->
	<div class="control-sidebar-bg"></div>

	<!-- AdminLTE App -->
	<script src="dist/js/adminlte.min.js"></script>

	<script>
      var contextPath = "${pageContext.request.contextPath}";
    </script>
	<script src="dist/js/financialConsultant/AddNewConsultant.js"></script>


	<!-- <script src="bower_components/jquery/dist/jquery.min.js"></script>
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
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	
	AdminLTE for demo purposes
	<script src="dist/js/demo.js"></script>
	<script src="dist/js/AdvisorTeamCollection.js"></script>
	<script src="dist/js/RelativeRelation.js"></script>
	Select2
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
	</script> -->


	<!-- </form> -->
</body>
</html>