<jsp:include page="../header.jsp" />
<%@page import="java.util.List"%>
<%@page import="com.society.application.model.GroupMaster"%>
<body
	onload="getAllLoanId();getAllLoanPlanName();getAllItemMasterName();getAllILockerName();getAllPurityMasterName();fetchAllMember()"
	class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<form method="post" action="approveGroupMasterApplication" id="form1"
		model="saveGroupMasterApplication">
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

			<%
			List<GroupMaster> allGroupMaster = (List<GroupMaster>) request.getAttribute("allGroupMaster");
			%>
			<div class="content-wrapper" style="min-height: 1105.75px;">
				<section class="content-header">
					<h1 id="ContentPlaceHolder1_IdHeader">
						<b>GROUP MANAGEMENT</b>
					</h1>
					<h5 style="margin-left: 18px;">GROUP LOAN APPROVAL</h5>
					<ol class="breadcrumb">
						<li><a href="Home.html"> <i class="fa fa-dashboard"></i>Home
						</a></li>
						<li><a href="#">Dashboard</a></li>
						<li class="active">Loan Details</li>
					</ol>
				</section>
				<section class="content">
					<div id="ContentPlaceHolder1_idSearch" class="row">
						<div class="col-md-12">
							<div class="box box-warning form-container">
								<div class="box-header ">
									<h3 class="box-title">Search Details</h3>
								</div>
								<div class="form-horizontal">
									<div class="box-body">
										<div class="col-md-6"style="margin-top: 15px;">

											<label>Select by LoanID <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="id" id="searchGroupID1"
													onchange="javascript:displayGroupLoanApplicationDetails()"
													class="form-control select2" style="width: 100%;">
													<option selected="selected" value=""></option>
													<%
													if (allGroupMaster != null && !allGroupMaster.isEmpty()) {
														for (GroupMaster group : allGroupMaster) {
													%>
													<option value="<%=group.getId()%>"><%=group.getId()%></option>
													<%
													}
													}
													%>
												</select>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</section>
				<div class="row">
					<div class="col-md-12">
						<div class="box box-info form-container">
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
										<input name="loanDate" type="date" value="01/08/2022"
											id="ContentPlaceHolder1_txtLoanDate" class="form-control"
											data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
											data-mask="" />
									</div>
									<span id="loanDateMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
										Loan Date</span>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">
									<label for="txtRelativeName">Group Name <strong
										style="color: Red">*</strong>
									</label> <input name="groupName" type="text" readonly="readonly"
										id="groupName" class="form-control"
										Placeholder="Enter Group Name" /> <span id="groupNameMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">
									<label>Loan Branch <strong style="color: Red">*</strong></label>

									<select name="csp" id="csp" class="form-control"
										style="width: 100%;">
										<option value="">Select Branch</option>

									</select> <span id="cspMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">
									<label>Group Leader Name <strong style="color: Red">*</strong>
									</label> <input name="leaderName" type="text" readonly="readonly"
										id="leaderName" class="form-control" /> <span
										id="leaderNameMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">
									<label>Mobile No. <strong style="color: Red">*</strong></label>

									<input name="mobile" type="text" maxlength="10"
										readonly="readonly" id="mobile" class="form-control" /> <span
										id="mobileMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>

								<div class="col-md-3" style="margin-top: 15px;">

									<label>Group Address <strong style="color: Red">*</strong>
									</label> <input name="grAddr" type="text" readonly="readonly"
										id="grAddr" class="form-control" /> <span id="grAddrMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">
									<label>Assign Employee <strong style="color: Red">*</strong>
									</label> <input name="employee" type="text" readonly="readonly"
										id="employee" class="form-control" /> <span id="employeeMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">
									<label>Collection Day <strong style="color: Red">*</strong>
									</label> <input name="cDay" type="text" readonly="readonly" id="cDay"
										class="form-control" /> <span id="cDayMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">
									<label>Collection Time <strong style="color: Red">*</strong>
									</label> <input name="cTime" type="text" readonly="readonly" id="cTime"
										class="form-control" /> <span id="cTimeMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">
									<label>Loan Purpose <strong style="color: Red">*</strong></label>

									<input name="loanPurpose" type="text" id="loanPurpose"
										class="form-control" /> <span id="purposeMsg"
										style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>

								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="row">

					<!-- End -->
					<div id="ContentPlaceHolder1_idApproval">
						<div class="col-md-12">
							<div class="box box-danger form-container">
								<div class="box-header">
									<h3 class="box-title">Approval Details</h3>
								</div>
								<div class="box-body">
									<div class="col-md-6" style="margin-top: 15px;">

										<label>Approval Date <strong style="color: Red">*</strong>
										</label>

										<div class="input-group date">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="approvalDate" type="date" value="01/08/2022"
												id="approvalDate" class="form-control"
												data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
												data-mask="" />
										</div>


									</div>
									<div class="col-md-6" style="margin-top: 15px;">

										<label for="txtProcessingFee">Approval Status</label> <select
											name="approvalStatus" id="approvalStatus"
											class="form-control select2" style="width: 100%;">
											<option selected="selected" value="reject">Reject</option>
											<option selected="selected" value="approved">Approved</option>
										</select>


									</div>
								</div>
								<div class="box-footer">
									<div class="row col-md-12">
										<div class="box-footer">
											<div class="row col-md-12">
												<div class="box-footer">
													<div class="row col-md-12">
														<button type="submit"
															name="ctl00$ContentPlaceHolder1$btnSave" value="Approve"
															id="button" class="btn btn-success pull-right margin-r-5">Save
														</button>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

			</div>
		</div>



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
</body>
<!-- Dk/Admin/GroupLoanApproval.aspx?Type=Approval EDB D 09:27:12 GMT -->
</html>