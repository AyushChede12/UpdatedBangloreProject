<jsp:include page="../header.jsp" />
<script>
	var executiveContextPath = "${pageContext.request.contextPath}";
</script>
<body
	onload="loadExecutiveFounderInit()"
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
									<input type="hidden" id="existingPhotoName" value="">
									<input type="hidden" id="existingSignatureName" value="">
									<!-- row 1 -->
									<div class="col-md-12" style="margin-top: 15px;">
										<div class="col-md-3">

											<label>TYPE <strong style="color: Red">*</strong></label> <select
												name="type" id="type" class="form-control"
												style="width: 100%;">
												<option selected="selected" value="">--SELECT--</option>
												<option value="Founder">FOUNDER</option>
												<option value="CoFounder">COFOUNDER</option>
											</select> <small id="vtype" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>

										<div class="col-md-3">
											<label>BRANCH NAME <strong style="color: Red">*</strong></label> <select name="branchName"
												id="branchName" class="form-control">
												<option value="">-- SELECT BRANCH NAME--</option>
											</select> <small id="vbranchName" class="text-danger ef-err" style="font-weight: bold;"></small>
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

											</select> <small id="vprefix" class="text-danger ef-err" style="font-weight: bold;"></small>

										</div>
										<div class="col-md-3">
											<label>FULL NAME <strong style="color: Red">*</strong></label>
											<input name="directorName" type="text" id="fullName" maxlength="100"
												class="form-control" Placeholder="ENTER FULL NAME"
												style="text-transform: uppercase;" /> <small
												id="vfullName" class="text-danger ef-err"
												style="font-weight: bold;"></small>
										</div>

									</div>


									<!-- row 2 -->

									<div class="col-md-12" style="margin-top: 15px;">
										<div class="col-md-3">
											<label>DOB <strong style="color: Red">*</strong></label>

											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="dateOfBirth" type="date" id="dob"
													class="form-control" />
											</div>
											<small id="vdob" class="text-danger ef-err" style="font-weight: bold;"></small>

										</div>

										<div class="col-md-3">
											<label>FOUNDER NO/ DIN/ PROMOTER NO <strong style="color: Red">*</strong></label> <input
												name="dinNoPromoterNo" type="text" id="founderNo" maxlength="20"
												class="form-control"
												Placeholder="ENTER FOUNDER NO/DIN No/PROMOTER NO"
												style="text-transform: uppercase;" /> <small
												id="vfounderNo" class="text-danger ef-err"
												style="font-weight: bold;"></small>
										</div>

										<div class="col-md-3">
											<label for="appointmentDate">APPOINTMENT DATE <strong
												style="color: Red">*</strong>
											</label>

											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="appointmentDate" type="date"
													id="appointmentDate" class="form-control" />
											</div>
											<small id="vappointmentDate" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>

										<div class="col-md-3">
											<label>RELATIVE NAME <strong style="color: Red">*</strong></label> <input name="relativeName"
												type="text" id="relativeName" maxlength="100" class="form-control"
												Placeholder="ENTER RELATIVE NAME"
												style="text-transform: uppercase;" />
											<small id="vrelativeName" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>

									</div>

									<!-- row 3 -->
									<div class="col-md-12" style="margin-top: 15px;">

										<div class="col-md-3">
											<label>ADDRESS <strong style="color: Red">*</strong></label> <input name="address" type="text"
												id="address" maxlength="200" class="form-control"
												Placeholder="ENTER ADDRESS"
												style="text-transform: uppercase;" />
											<small id="vaddress" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>

										<div class="col-md-3">

											<label>STATE <strong style="color: Red">*</strong></label> <input name="state" type="text"
												id="state" maxlength="50" class="form-control" Placeholder="ENTER STATE"
												style="text-transform: uppercase;" />
											<small id="vstate" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>

										<div class="col-md-3">
											<label>DISTRICT <strong style="color: Red">*</strong></label> <input name="district" type="text"
												id="district" maxlength="50" class="form-control"
												Placeholder="ENTER DISTRICT"
												style="text-transform: uppercase;" />
											<small id="vdistrict" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>

										<div class="col-md-3">
											<label for="pin">PIN CODE <strong style="color: Red">*</strong></label> <input name="pin"
												type="text" maxlength="6" id="pin" class="form-control"
												Placeholder="ENTER 6-DIGIT PIN" inputmode="numeric" />
											<small id="vpin" class="text-danger ef-err" style="font-weight: bold;"></small>

										</div>
									</div>

									<!-- row 4  -->
									<div class="col-md-12" style="margin-top: 15px;">

										<div class="col-md-3">
											<label>AADHAR NO. <strong style="color: Red">*</strong></label> <input name="aadharno" type="text"
												maxlength="12" id="aadharNo" class="form-control"
												Placeholder="ENTER 12-DIGIT AADHAR NO" inputmode="numeric" />
											<small id="vaadharNo" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>

										<div class="col-md-3">
											<label>PAN NO. <strong style="color: Red">*</strong></label> <input name="panNo" type="text"
												maxlength="10" id="panNo" class="form-control"
												Placeholder="E.G. ABCDE1234F" style="text-transform: uppercase;" />
											<small id="vpanNo" class="text-danger ef-err" style="font-weight: bold;"></small>

										</div>
										<div class="col-md-3">
											<label for="mobileNo">MOBILE NO. <strong
												style="color: Red">*</strong>
											</label> <input name="mobileNo" type="text" maxlength="10"
												id="mobileNo" class="form-control"
												Placeholder="ENTER 10-DIGIT MOBILE NO" autocomplete="off" inputmode="numeric" />
											<small id="vmobileNo" class="text-danger ef-err" style="font-weight: bold;"></small>

										</div>

										<div class="col-md-3">
											<label for="emailId">EMAIL ID <strong style="color: Red">*</strong></label> <input
												name="emailId" type="email" id="emailId" maxlength="100" class="form-control"
												Placeholder="ENTER EMAIL ID" autocomplete="off" />
											<small id="vemailId" class="text-danger ef-err" style="font-weight: bold;"></small>

										</div>

									</div>
									<!-- row 5  -->
									<div class="col-md-12" style="margin-top: 15px;">

										<div class="col-md-3">
											<label for="faceValue">FACE VALUE <strong style="color: Red">*</strong></label> <input
												name="shareNominalValue" type="text" oninput="calculateShares()"
												Placeholder="ENTER FACE VALUE" id="faceValue"
												class="form-control" />
											<small id="vfaceValue" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>

										<div class="col-md-3">
											<label for="shareAmount">SHARE AMOUNT <strong
												style="color: Red">*</strong>
											</label> <input name="shareAmount" type="text" id="shareAmount"
												oninput="calculateShares()" class="form-control"
												Placeholder="ENTER SHARE AMOUNT" />
											<small id="vshareAmount" class="text-danger ef-err" style="font-weight: bold;"></small>
										</div>
										<div class="col-md-3">
											<label for="noOfShare">NO. OF SHARE <strong style="color: Red">*</strong></label> <input
												name="noOfShare" type="text" readonly="readonly"
												id="noOfShare" class="form-control"
												Placeholder="NO. OF SHARE" />
											<small id="vnoOfShare" class="text-danger ef-err" style="font-weight: bold;"></small>

										</div>
									</div>



								</div>
								<!-- row 6 -->
								<div class="documents">
									<div class="col-md-12 text-center" style="margin-top: 25px;">
										<div class="col-md-6">
											<div class="box-header with-border text-center">
												<h3 class="box-title">PHOTO <strong style="color: Red">*</strong></h3>
												<p style="font-size: 11px; color: #666; margin: 2px 0;">JPG, JPEG, PNG or WEBP (Max 2 MB)</p>
											</div>
											<input type="file" name="photo" id="photoImg"
												accept="image/jpeg,image/png,image/webp,.jpg,.jpeg,.png,.webp"
												onchange="previewImage(this,'photo','vphoto')"
												style="display: none;"> <label for="photoImg" style="cursor: pointer;">
												<img id="photo"
												src="${pageContext.request.contextPath}/images/upload/upload.png"
												onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/upload/company-default-upload.jpg';"
												style="width: 150px; height: 150px; object-fit: cover; border: 1px solid #ccc; cursor: pointer; border-radius: 6px;">
											</label>
											<div><small id="vphoto" class="text-danger ef-err" style="font-weight: bold;"></small></div>
											<div><small id="photoFileStatus" class="text-success" style="font-weight: 600;"></small></div>
										</div>


										<div class="col-md-6">
											<div class="box-header with-border text-center">
												<h3 class="box-title">SIGNATURE <strong style="color: Red">*</strong></h3>
												<p style="font-size: 11px; color: #666; margin: 2px 0;">JPG, JPEG, PNG or WEBP (Max 2 MB)</p>
											</div>
											<input type="file" name="signature" id="signatureImg"
												accept="image/jpeg,image/png,image/webp,.jpg,.jpeg,.png,.webp"
												onchange="previewImage(this,'signature','vsignature')"
												style="display: none;"> <label for="signatureImg" style="cursor: pointer;">
												<img id="signature"
												src="${pageContext.request.contextPath}/images/upload/upload.png"
												onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/upload/company-default-upload.jpg';"
												style="width: 150px; height: 150px; object-fit: cover; border: 1px solid #ccc; cursor: pointer; border-radius: 6px;">
											</label>
											<div><small id="vsignature" class="text-danger ef-err" style="font-weight: bold;"></small></div>
											<div><small id="signatureFileStatus" class="text-success" style="font-weight: 600;"></small></div>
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
										<label>PAYMENT BY <strong style="color: Red">*</strong></label>
										<select onchange="callthedepostnumber(this.value);"
											name="paymode" id="paymentMode" class="form-control"
											style="width: 100%;">
											<option value="">--SELECT PAYMENT MODE--</option>
											<option selected value="Cash">CASH</option>
											<option value="Cheque">CHEQUE</option>
											<option value="Online">ONLINE</option>
											<option value="NEFT">NEFT</option>
										</select>
										<small id="vpaymentMode" class="text-danger ef-err" style="font-weight: bold;"></small>
									</div>

									<div id="chequeNoDiv" class="col-md-6"
										style="margin-top: 15px; display: none;">
										<label>CHEQUE NO <strong style="color: Red">*</strong></label> <input name="chequeNO" type="text"
											id="chequeNO" maxlength="10" class="form-control"
											placeholder="ENTER 6-10 DIGIT CHEQUE NO" inputmode="numeric" />
										<small id="vchequeNO" class="text-danger ef-err" style="font-weight: bold;"></small>
									</div>

									<div id="chequeDateDiv" class="col-md-6"
										style="margin-top: 15px; display: none;">
										<label>CHEQUE DATE <strong style="color: Red">*</strong></label> <input name="chequeDate"
											type="date" id="chequeDate" class="form-control" />
										<small id="vchequeDate" class="text-danger ef-err" style="font-weight: bold;"></small>
									</div>

									<div id="depositDiv" class="col-md-6"
										style="margin-top: 15px; display: none;">
										<label>DEPOSIT A/C <strong style="color: Red">*</strong></label> <input name="deposite" type="text"
											id="deposite" maxlength="30" class="form-control"
											placeholder="ENTER DEPOSIT A/C" />
										<small id="vdeposite" class="text-danger ef-err" style="font-weight: bold;"></small>
									</div>

									<div id="referenceDiv" class="col-md-6"
										style="margin-top: 15px; display: none;">
										<label>REFERENCE NO <strong style="color: Red">*</strong></label> <input name="referenceNo"
											type="text" id="referenceNo" maxlength="35" class="form-control"
											placeholder="ENTER REFERENCE NO" />
										<small id="vreferenceNo" class="text-danger ef-err" style="font-weight: bold;"></small>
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
										<button type="button" id="cancelEdit"
											onclick="resetExecutiveFounderForm()"
											class="btn btn-default pull-right margin-r-5"
											style="display: none;">Cancel Edit</button>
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

	<!-- </form> -->
</body>
</html>