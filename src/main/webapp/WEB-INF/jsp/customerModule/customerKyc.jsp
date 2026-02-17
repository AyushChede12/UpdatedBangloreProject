<%@page import="com.society.application.model.ClientMaster"%>
<%@ page import="java.util.List"%>
<%@ page import="com.society.application.model.Member"%>
<style>
#completeVerify:focus {
    outline: none;
    box-shadow: none;
}

#completeVerify.btn-success {
    background-color: #28a745 !important;
    border-color: #28a745 !important;
    color: #fff;
}

#completeVerify.btn-danger {
    background-color: #dc3545 !important;
    border-color: #dc3545 !important;
    color: #fff;
}
</style>
<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<%
	String status = (String) request.getAttribute("status");
	%>
	<%
	if (status != null && status.equals("success")) {
	%>
	<script type="text/javascript">
		alert("Data Updated Successfully");
	</script>
	<%
	}
	%>
	<!-- <script type="text/javascript">
		var theForm = document.forms['form1'];
		if (!theForm) {
			theForm = document.form1;
		}

		function __doPostBack(eventTarget, eventArgument) {
			if (!theForm.onsubmit || (theForm.onsubmit() != false)) {
				theForm.__EVENTTARGET.value = eventTarget;
				theForm.__EVENTARGUMENT.value = eventArgument;
				theForm.submit();
			}
		}

		function callback(ids) {
			var input = {
				"id" : ids
			}
			$
					.ajax({
						type : "post",
						contentType : "application/json",
						data : JSON.stringify(input),
						url : 'getMember',
						asynch : false,
						success : function(data) {
							var x = Number(data.id)
							document.getElementById("id").value = x;
							document
									.getElementById("ContentPlaceHolder1_txtMemberName").value = data.memberName;
							document.getElementById("idMemberCode").value = x;
							document
									.getElementById("ContentPlaceHolder1_txtMobile").value = data.phoneno;
							document.getElementById("registrationDate").value = data.registrationDate;
							document
									.getElementById("ContentPlaceHolder1_txtAadharNo").value = data.aadharNo;
							document
									.getElementById("ContentPlaceHolder1_txtPAN").value = data.pan;
							document
									.getElementById("ContentPlaceHolder1_txtVoterNo").value = data.voterNo;
							document
									.getElementById("ContentPlaceHolder1_txtRationNo").value = data.rationNo;
							document
									.getElementById("ContentPlaceHolder1_txtDLNo").value = data.dLNo;
							document
									.getElementById("ContentPlaceHolder1_txtBankName").value = data.bankName;
							document
									.getElementById("ContentPlaceHolder1_txtBankBranch").value = data.bankBranch;
							document
									.getElementById("ContentPlaceHolder1_txtAccountNo").value = data.accountNo;
							document
									.getElementById("ContentPlaceHolder1_txtIFSC").value = data.iFSC;
						},
						error : function() {
							alert("Device control failed");
						}
					});
		}
	</script>
 -->
	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
		<!-- Header Start-->
		<jsp:include page="../menu.jsp" />
		<!-- Header End -->
		<!-- Left side column. contains the logo and sidebar -->
		<!-- Aside Menu Start-->
		<jsp:include page="../asideMenu.jsp" />
		<!-- Aside Menu end -->
		<script type="text/javascript">
			//<![CDATA[
			Sys.WebForms.PageRequestManager._initialize('ctl00$ScriptManager1',
					'form1', [], [], [], 90, 'ctl00');
			//]]>
		</script>
		<form method="get" action="updateMember" id="form1">
		
			<!-- Content Wrapper. Contains page content -->
			<div class="content-wrapper" style="min-height: 1105.75px;">
				<section class="content-header">
					<h1 id="ContentPlaceHolder1_IdHeader">
						<b>CUSTOMER MODULE</b>
					</h1>
					<h5 style="margin-left: 18px;">ADD CUSTOMER KYC</h5>
					<ol class="breadcrumb">
						<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
						<li><a href="#">Dashboard</a></li>
						<li class="active">KYC</li>
					</ol>
				</section>
				<section class="content">
					<div class="row">
						<div class="col-md-12">
							<div class="form-container">
								<div class="box-header">
									<h3 class="box-title">SEARCH DETAILS</h3>
								</div>
								<div class="form-horizontal">
									<div class="box-body">
										<div class="col-md-6">
											<div class="row">
												<label for= "customerId" id = "customerSelection" class="col-sm-4 control-label">SELECT BY CODE<strong
													style="color: Red">*</strong></label>
												<div class="col-sm-8">
													<select name="selectByCode" id="selectByCode"
														class="form-control select2" style="width: 100%;">
														<option selected="selected" value="">--SELECT CUSTOMER CODE--</option>
													</select>
												</div>
											</div>
										</div>
										<input type="hidden" id="id" name="id">
										<div class="col-md-4">
											<div class="row">
												<label class="col-sm-4 control-label">KYC VERIFY BY</label>
												<div class="col-sm-8">
													<span id="kycVerifyby"
														style="color: Red; font-weight: bold;"></span>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-md-12">
							<div class="form-container">
								<div class="box-header">
									<h3 class="box-title">CUSTOMER DETAILS</h3>
								</div>
								<div class="box-body form-horizontal">

									<!-- Row 1 -->
									<div class="row four-field-row">

										<div class="col-md-3">
                             <input type="hidden" id="isVerified" name="isVerified" >
                             
											<label class="col-sm-4 control-label">CUSTOMER NAME </label>
											<div class="col-sm-8">
												<input name="customerName" type="text" value=""
													readonly="readonly" id="customerName"
													class="form-control" placeholder="ENTER CUSTOMER NAME" />
											</div>
										</div>

										<div class="col-md-3">

											<label class="col-sm-4 control-label">CUSTOMER ID</label>
											<div class="col-sm-8">
												<input name="customerId" type="text" value="" readonly="readonly"
													id="customerId" class="form-control"
													Placeholder="ENTER CUSTOMER ID"/> <span
													id="customerId" style="color: Red; font-size: X-Small; font-weight: bold; display: none;">ENTER
													MEMBER CODE</span>
											</div>
										</div>

										<div class="col-md-3">

											<label class="col-sm-4 control-label">MOBILE NO. </label>
											<div class="col-sm-8">
												<input name="mobileNo" type="text" value=""
													readonly="readonly" id="mobileNo"
													class="form-control" Placeholder="ENTER MOBILE NO."
													autocomplete="off" />
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label">REGISTRATION
												DATE *</label>
											<div class="col-sm-8">
												<div class="input-group date">
													<div class="input-group-addon">
														<i class="fa fa-calendar"></i>
													</div>
													<input name="registrationDate" type="text" value=""
														readonly="readonly" id="registrationDate"
														class="form-control"
														data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
														data-mask="" />
												</div>
											</div>
										</div>

									</div>



									<!-- Row 2 -->
									<div class="row four-field-row">

										<div class="col-md-3">

											<label class="col-sm-4 control-label">EMAIL ID </label>
											<div class="col-sm-8">
												<input name="emailId" type="text" value=""
													readonly="readonly" id="emailId"
													class="form-control" Placeholder="ENTER EMAIL ID"
													autocomplete="off" />
											</div>
										</div>

										<div class="col-md-3">

											<label class="col-sm-4 control-label">AADHAR NO</label>
											<div class="col-sm-8">
												<input name="aadharNo" type="text" value="" readonly="readonly"
													id="aadharNo" class="form-control"
													Placeholder="ENTER AADHAR NO." autocomplete="off" />
											</div>
										</div>

										<div class="col-md-3">

											<label class="col-sm-4 control-label">PAN NO. </label>
											<div class="col-sm-8">
												<input name="panNo" type="text" readonly="readonly"
													id="panNo" class="form-control"
													Placeholder="ENTER PAN NO." autocomplete="off" />
											</div>
										</div>

										<div class="col-md-3">
											<label class="col-sm-4 control-label">VOTER NO. </label>
											<div class="col-sm-8">
												<input name="voterNo" type="text"
													id="voterNo" class="form-control" readonly="readonly" Placeholder="ENTER VOTER NO." autocomplete="off"
													style="text-transform: uppercase;" />
											</div>
										</div>

									</div>
									<div class="col-md-6">

										<a id="onlineAadharVerify"
											class="btn btn-success margin-20">ONLINE AADHAR VERIFY</a>
											
										 <a id="onlineVoterVerify"
											class="btn btn-warning margin-20">ONLINE VOTER VERIFY</a> 
											
										<a  id="onlinePANVerify"
											class="btn btn-info margin-20">ONLINE PAN VERIFY</a> 
											
										<button id="completeVerify" class="btn margin-20 btn-danger"
                                          type="button"> CLICK HERE TO VERIFY COMPLETE
</button>

									</div>
									
									
								</div>
								<div class="box-body">
									<div class="row">
										<div class="col-sm-3 text-center">
											<label>PHOTO</label> 
											<input type="file" disabled name="photo"
												id="photo" accept="image/*"
												onchange="previewImage(this,'previewPhoto')"
												style="display: none;"> <label for="photo">
												<img id="previewPhoto" src="../images/upload/upload.png"
												style="width: 150px; height: 150px; border: 1px solid #ccc; cursor: pointer;">
											</label>
										</div>

										<div class="col-sm-3 text-center">
											<label>SIGNATURE</label> <input type="file" disabled name="signature"
												id="signature" accept="image/*"
												onchange="previewImage(this,'previewSignature')"
												style="display: none;"> <label for="signature">
												<img id="previewSignature" src="../images/upload/upload.png"
												style="width: 150px; height: 150px; border: 1px solid #ccc; cursor: pointer;">
											</label>
										</div>
									</div>
									</div>
							</div>
						</div>
					</div>
				<!--	<div class="row">
						<div class="col-md-12">
							<div class="form-container">

						
								 <div class="box-header">
									<h3 class="box-title">BANK DETAILS</h3>
								</div>
								<div class="box-body form-horizontal">

									<div class="row four-field-row">

										<div class="col-md-3">

											<label class="col-sm-4 control-label">BANK NAME :</label>
											<div class="col-sm-8">
												<input name="bankName" type="text"
													id="ContentPlaceHolder1_txtBankName" class="form-control"
													Placeholder="ENTER BANK NAME" autocomplete="off"
													style="text-transform: uppercase;" />
											</div>
										</div>

										<div class="col-md-3">

											<label class="col-sm-4 control-label">BANK BRANCH :</label>
											<div class="col-sm-8">
												<input name="bankBranch" type="text"
													id="ContentPlaceHolder1_txtBankBranch" class="form-control"
													Placeholder="ENTER BANK BRANCH" autocomplete="off"
													style="text-transform: uppercase;" />
											</div>
										</div>

										<div class="col-md-3">

											<label class="col-sm-4 control-label">ACCOUNT NO. :</label>
											<div class="col-sm-8">
												<input name="accountNo" type="text"
													id="ContentPlaceHolder1_txtAccountNo" class="form-control"
													Placeholder="ENTER ACCOUNT NO. " autocomplete="off"
													style="text-transform: uppercase;" />
											</div>
										</div>

										<div class="col-md-3">

											<label class="col-sm-4 control-label">IFSC CODE :</label>
											<div class="col-sm-8">
												<input name="iFSC" type="text"
													id="ContentPlaceHolder1_txtIFSC" class="form-control"
													Placeholder="ENTER IFSC CODE" autocomplete="off"
													style="text-transform: uppercase;" />
											</div>
										</div>
									</div>
								</div>

								<div class="clearfix">
									<button type="button" class="btn btn-primary pull-right"
										onclick="showKyc()">SAVE</button>
								</div>
 					
 
 
                                 	</div>
						</div>
					</div>-->
				</section>
			</div>
	</div>
	<script>
		function previewImage(input, previewId) {
			if (input.files && input.files[0]) {
				const reader = new FileReader();
				reader.onload = function(e) {
					document.getElementById(previewId).src = e.target.result;
				};
				reader.readAsDataURL(input.files[0]);
			}
		}
	</script>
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
	<script src="dist/js/adminlte.min.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="dist/js/demo.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	
	<script src="dist/js/customer_module/newCustomerKYC.js"></script>
	</form>
</body>
</html>


