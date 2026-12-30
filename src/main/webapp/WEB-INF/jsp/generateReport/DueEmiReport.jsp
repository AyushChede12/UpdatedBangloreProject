<jsp:include page="../header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.1/jquery.min.js"></script>
<body class="skin-blue sidebar-mini"
	onload="GetBranchNameInTheDropDown();"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<!-- <form method="post" action="http://admin:eqfi%23123@eqfinidhi.eadmin.in/Admin/LoanEMIDueReport.aspx" id="form1"> -->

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
					<b>GENERATE REPORT</b>
				</h1>
				<h5 style="margin-left: 18px;">UPCOMING EMI DUE REPORT</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">EMI Due Report</li>
				</ol>
			</section>
			<section class="content">
				<div class="row">
					<div class="col-xs-12">
						<div class="box box-info form-container">
							<div class="box-header ">
								<h3 class="box-title">Search Box</h3>
							</div>
							<div class="box-body">
								<div class="col-md-3" style="margin-top: 15px;">

									<label>Branch</label> <select name="branch" id="branch"
										class="form-control" style="width: 100%;">
										<option>All Branch</option>
									</select>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">

									<label>Plan</label> <select name="plan" id="plan"
										class="form-control" style="width: 100%;">
										<option>All</option>
										<option value=" Gold Plan">Gold Plan</option>
										<option value="Silver Plan">Silver Plan</option>
										<option value="Home Plan">Home Plan</option>
									</select>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">

									<label>Advisor Code</label> <input name="advisorCode"
										type="text" id="advisorCode" class="form-control" />

								</div>
								<div class="col-md-3" style="margin-top: 15px;">

									<label>Till Date :</label>
									<div class="input-group date">
										<div class="input-group-addon">
											<i class="fa fa-calendar"></i>
										</div>
										<input name="tillDate" type="date" id="tillDate"
											class="form-control"
											data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
											data-mask="" />
									</div>

								</div>
								<div class="col-md-12 text-center" style="margin-top: 15px;">

									<label></label>
									<button type="submit" onclick="DueEmiReport();"
										class="btn btn-success  margin-20">Search</button>

								</div>

							</div>
						</div>
						<div class="box box-success form-container"
							style="overflow: auto !important;">
							<div class="box-header ">
								<h3 class="box-title">Search Result</h3>
								<div class="box-tools pull-right"></div>
							</div>
							<div class="box-body">
								
								<div>
									<table cellspacing="0" cellpadding="3" rules="all"
										class="display nowrap table table-hover table-striped table-bordered"
										border="1" style="width: 100%; border-collapse: collapse;">
										<caption></caption>
										<div>
											<h4 style="text-align: center; font-weight: bold;">LOAN
												EMI DUE REPORT</h4>
											
										</div>
										<tr style="color: White; background-color: #008385;">
											<th scope="col">Slno</th>
											<th scope="col">Loan ID</th>
											<th scope="col">Member Code</th>
											<th scope="col">Member Name</th>
											<th scope="col">Loan Date</th>
											<th scope="col">Branch</th>
											<th scope="col">Mobile</th>
											<th scope="col">Loan Name</th>
											<th scope="col">Loan Amt</th>
											<th scope="col">Principal Paid</th>
											<th scope="col">Interest Paid</th>
											<th scope="col">Total Paid</th>
											<th scope="col">Till Due</th>
											<th scope="col">Principal Due</th>
											<th scope="col">Interest Due</th>
										</tr>
										<tbody id="table">
										</tbody>
									</table>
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
	<script src="${pageContext.request.contextPath}/js/DueEmiReport.js"></script>
	<script src="${pageContext.request.contextPath}/js/GetAllBranch.js"></script>
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>

	<!--  </form> -->
</body>

<!-- Dk/Admin/LoanEMIDueReport.aspx EDB D 09:27:21 GMT -->
</html>
