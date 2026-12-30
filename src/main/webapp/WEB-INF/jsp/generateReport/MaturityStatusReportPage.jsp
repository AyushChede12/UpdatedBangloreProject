<jsp:include page="../header.jsp" />
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.1/jquery.min.js"></script>
<body class="skin-blue sidebar-mini"
	onload="GetBranchNameInTheDropDown();"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<!--     <form method="post" action="http://admin:eqfi%23123@eqfinidhi.eadmin.in/Admin/MaturityStatusReport.aspx" id="form1"> -->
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
				<h5 style="margin-left: 18px;">MATURITY STATUS REPORT</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Maturity Status</li>
				</ol>
			</section>
			<section class="content">
				<div class="row">
					<div class="col-xs-12">
						<div class="box box-success form-container">
							<div class="box-header ">
								<h3 class="box-title">Search Box</h3>
							</div>
							<div class="box-body">
								<div class="col-md-4" style="margin-top: 15px;">

									<label>Branch :</label> <select name="selectbranch"
										id="selectbranch" class="form-control" style="width: 100%;">
										<option>All Branch</option>
									</select>

								</div>
								<div class="col-md-4" style="margin-top: 15px;">

									<label>From Date :</label>
									<div class="input-group date">
										<div class="input-group-addon">
											<i class="fa fa-calendar"></i>
										</div>
										<input name="fromdate" type="date" id="fromdate"
											class="form-control"
											data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
											data-mask="" />
									</div>

								</div>
								<div class="col-md-4" style="margin-top: 15px;">

									<label>To Date :</label>
									<div class="input-group date">
										<div class="input-group-addon">
											<i class="fa fa-calendar"></i>
										</div>
										<input name="todate" type="date" id="todate"
											class="form-control"
											data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
											data-mask="" />
									</div>

								</div>
								<div class="col-md-12 text-center" style="margin-top: 15px;">

									<label></label>
									<button type="submit" onclick="getmaturityStatus();"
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
							<table cellspacing="0" cellpadding="3" rules="all"
								class="display nowrap table table-hover table-striped table-bordered"
								border="1" style="width: 100%; border-collapse: collapse;">
								<h3 style="text-align: center;">
									<b>LOAN EMI OVER DUE REPORT</b>
								</h3>
								
								<tr style="color: White; background-color: #008385;">
									<th scope="col">Policy Branch</th>
									<th scope="col">Policy No.</th>
									<th scope="col">Applicant Name</th>
									<th scope="col">Mdate</th>
									<th scope="col">Application Date</th>
									<th scope="col">User Name</th>
									<th scope="col">BName</th>
									<th scope="col">Calculate Maturity</th>
									<th scope="col">NETPAY</th>
									<th scope="col">Status</th>
									<th scope="col">Due Maturity</th>
									<th scope="col">Paid Maturity</th>
									<th scope="col">PayBy</th>
								</tr>
								<tbody id="tableBody">

								</tbody>
							</table>
						</div>
						<div class="box-body">
							<div class="clearfix margin-bottom-10"></div>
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
	<!--         Fetchrecord -->
	<script src="${pageContext.request.contextPath}/js/Maturitystatusjs.js"></script>
	<script src="${pageContext.request.contextPath}/js/GetAllBranch.js"></script>
	<!--     </form> -->
</body>

<!-- Dk/Admin/MaturityStatusReport.aspx EDB D 09:27:22 GMT -->
</html>
