<%@page import="java.util.List"%>
<jsp:include page="../header.jsp" />
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<!-- <form method="post"
		action="http://admin:eqfi%23123@eqfinidhi.eadmin.in/Admin/AddMemberApproval.aspx"
		id="form1"> -->
	<div
		style="height: auto; min-height: 100%;  background: url(dist/img/back.jpg);">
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
					<b>APPROVALS</b>
				</h1>
				<h5 style="margin-left: 18px;">APPROVE CUSTOMER</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Approval</li>
				</ol>
			</section>

			<section class="content">
				<div class="row">
					<div class="col-md-12">

						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Search Box</h3>
							</div>

							<div class="box-body form-horizontal">
								<div class="row four-field-row">

									<div class="col-md-4">
										<label class="col-sm-4 control-label">Branch :</label>
										<div class="col-sm-8">
											<select name="branchName" id="branchName"
												class="form-control" style="width: 100%;">
												<option value="" selected="selected">All Branch</option>

											</select>
										</div>
									</div>

									<div class="col-md-4">
										<label class="col-sm-4 control-label">From Date :</label>
										<div class="col-sm-8">
											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="fDate" type="date" id="fDate"
													class="form-control"
													data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
													data-mask="" />
											</div>
										</div>
									</div>

									<div class="col-md-4">
										<label class="col-sm-4 control-label">To Date :</label>
										<div class="col-sm-8">
											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="tDate" type="date" id="tDate"
													class="form-control"
													data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
													data-mask="" />
											</div>
										</div>
									</div>
								</div>


								<div class="form-group text-center">
									<label></label> <a id="btnSearch"
										class="btn btn-success margin-20"
										href="javascript:getMemberApproval()"> <span
										class="fa fa-search"></span> SEARCH
									</a>
								</div>
							</div>
						</div>
						
						<div class="form-container"
							style="box-shadow: none; overflow: auto !important;">
							<div class="box-header">
								<h3 class="box-title">Search Box Table</h3>
							</div>
										<div class="box-body form-horizontal">
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" id="gdvData"
									style="width: 100%; border-collapse: collapse;">
									<caption></caption>
									<tr style="color: White; background-color: #008385;">
										<th scope="col">Select</th>
										<th scope="col">Sr. No.</th>
										<th scope="col">Member Name</th>
										<th scope="col">DOB</th>
										<th scope="col">AGE</th>
										<th scope="col">Gender</th>
										<th scope="col">Address</th>
										<th scope="col">Education</th>
										<th scope="col">Aadhar No.</th>
										<th scope="col">Pan No.</th>
										<th scope="col">Phone No.</th>
										<th scope="col">Email Id</th>
										<th scope="col">Branch Name</th>
									</tr>
									<tbody id="tableBody"></tbody>
								</table>
								<div class="text-center" style="margin-top: 10px;">
									<button type="button" id="btnApproveMember" class="btn btn-primary"
										onclick="approveSelectedMembers();">Approve</button>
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
	<script src="${pageContext.request.contextPath}/js/approvalSection.js"></script>
	<script src="${pageContext.request.contextPath}/js/GetAllBranch.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<!-- </form> -->
</body>
</html>