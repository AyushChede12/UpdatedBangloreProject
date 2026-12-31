<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<jsp:include page="../header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<style>
table {
	border-collapse: collapse;
	border-spacing: 0;
	width: 100%;
	border: 1px solid #ddd;
}

th, td {
	text-align: left;
	padding: 8px;
}
</style>
<body class="skin-blue sidebar-mini"
	onload="GetPolicyNoReportSection();"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
		<!-- Header Start-->
		<jsp:include page="../menu.jsp" />
		<!-- Header End -->
		<!-- Left side column. contains the logo and sidebar -->
		<!-- Aside Menu Start-->
		<jsp:include page="../asideMenu.jsp" />
		<!-- Content Wrapper. Contains page content -->
		<div class="content-wrapper" style="min-height: 1105.75px;">

			<section class="content-header">
				<h1 id="ContentPlaceHolder1_IdHeader">
					<b>GENERATE REPORT</b>
				</h1>
				<h5 style="margin-left: 18px;">GOLD LOAN DOCUMENT</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Statement</li>
				</ol>
			</section>
			<section class="content">

				<div class="row">
					<div class="col-md-12">
						<div class="box box-warning form-container">
							<div class="box-header ">
								<h3 class="box-title">Search Box</h3>
							</div>
							<div class="form-horizontal">
								<div class="box-body">
									<div class="col-md-6" style="margin-top: 15px;">

										<label>Select by Policy No.<strong style="color: Red">*</strong></label>
										<select name="policyno" id="policyno"
											class="form-control select2" style="width: 100%;">
											<option value=""></option>
										</select>

									</div>
									<div class="col-md-2" style="margin-top: 25px;">

										<label></label>
										<button type="submit" name="btnsearch"
											onclick="policyStatement52();" id="btnsearch"
											class="btn btn-success  margin-20">SEARCH
										</button>

									</div>
								</div>
							</div>
						</div>
						<div class="box box-success form-container"
							style=" overflow: auto !important;">
							<div class="box-header ">
								<h3 class="box-title">Search Result</h3>
								<div class="box-tools pull-right"></div>
							</div>
							<div class="box-body">

								<table id="tablepolicy" cellspacing="0" cellpadding="3"
									rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" style="width: 100%; border-collapse: collapse;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<td>CSP Name</td>
											<td>Address</td>
											<td>Advisor Code</td>
											<td>Advisor Name</td>
											<td>Age</td>
											<td>CHKIS SMS</td>
											<td>District</td>
											<td>DOB</td>
											<td>Joint Code</td>
											<td>Joint Name</td>
											<td>M Date</td>
											<td>MIS Interest</td>
											<td>Maturity Amount</td>
											<td>Member Name</td>
											<td>MIS Mode</td>
											<td>Mode</td>
											<td>Mode of OP</td>
											<td>Nominee Age</td>
											<td>Nominee Name</td>
											<td>Nominee Relation</td>
											<td>Paymode</td>
											<td>Phone No</td>
											<td>Pin</td>
											<td>Policy Amount</td>
											<td>Policy Date</td>
											<td>Relative Name</td>
											<td>Remark</td>
											<td>Scheme Name</td>
											<td>Scheme Type</td>
											<td>Search Member Code</td>
											<td>State</td>
											<td>Term</td>
											<td>Total Deposit</td>
											<td>Policy No</td>
										</tr>
									</thead>
									<tbody id="tableBody"></tbody>
									<caption style="font-weight: bold; ">Policy
										Statement Report</caption>
								</table>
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
	<script src="${pageContext.request.contextPath}/js/ChequeClear.js"></script>
	<!-- Policy Statement -->
	<!-- <script src="${pageContext.request.contextPath}/js/investmentSection.js"></script> -->
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>

</body>

</html>
