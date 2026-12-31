<jsp:include page="../header.jsp" />
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.1/jquery.min.js"></script>
<body class="skin-blue sidebar-mini"
	onload="GetBranchNameInTheDropDown();"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<!--     <form method="post" action="http://admin:eqfi%23123@eqfinidhi.eadmin.in/Admin/LoanEMIDueReport.aspx" id="form1"> -->

	<div
		style="height: auto; min-height: 100%;  background: url(dist/img/back.jpg);">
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
				<h5 style="margin-left: 18px;">OVERDUE REPAYMENT ANALYSIS</h5>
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

									<label>Branch</label> <select name="selectbranch"
										id="selectbranch" class="form-control" style="width: 100%;">
										<option>All Branch</option>
									</select>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">

									<label>Plan</label> <select name="selectplan" id="selectplan"
										class="form-control" style="width: 100%;">
										<option value="All">All</option>
										<option value="pension">pension</option>
										<option value="insuarance">insuarance</option>
										<option value="retirement">retirement</option>
									</select>

								</div>
								<div class="col-md-3" style="margin-top: 15px;">

									<label>Advisor Code</label> <input name="typeadvisorcode"
										type="text" id="typeadvisorcode" class="form-control" />

								</div>
								<div class="col-md-3" style="margin-top: 15px;">

									<label>Till Date :</label>
									<div class="input-group date">
										<div class="input-group-addon">
											<i class="fa fa-calendar"></i>
										</div>
										<input name="tilldate" type="date" id="tilldate"
											class="form-control"
											data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
											data-mask="" />
									</div>

								</div>
								<div class="col-md-12 text-center" style="margin-top: 15px;">

									<label></label>
									<button type="submit" onclick="getemioverdue();"
										class="btn btn-success  margin-20">Search</button>

								</div>

							</div>
						</div>
						<div class="box box-success form-container"
							style="box-shadow: none; overflow: auto !important;">
							<div class="box-header ">
								<h3 class="box-title">Search Result</h3>
							</div>
							<div class="box-tools pull-right"></div>

							<table cellspacing="0" cellpadding="3" rules="all"
								class="display nowrap table table-hover table-striped table-bordered"
								border="1" style="width: 100%; border-collapse: collapse;">
								<h3 style="text-align: center; margin-top: 15px;">
									<b>LOAN EMI OVER DUE REPORT</b>
								</h3>

								<tr style="color: White; background-color: #008385;">
									<th scope="col">Slno.</th>
									<th scope="col">Loan ID</th>
									<th scope="col">Member Code</th>
									<th scope="col">Memeber Name</th>
									<th scope="col">Loan Date</th>
									<th scope="col">Branch</th>
									<th scope="col">Mobile no.</th>
									<th scope="col">Loan Name</th>
									<th scope="col">Total Paid</th>
									<th scope="col">Over Due</th>
									<th scope="col">Current Due</th>
									<th scope="col">Total Due</th>
									<th scope="col">Total Due</th>
									<th scope="col">Advance Amt.</th>
								</tr>
								<tbody id="tableBody">

								</tbody>
							</table>

						</div>
						<div class="box-body"></div>
					</div>
				</div>
			</section>
		</div>


	</div>
	<!-- /.content-wrapper -->
	<div class="control-sidebar-bg"></div>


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
	<script src="${pageContext.request.contextPath}/js/emoiverduejs.js"></script>
	<script src="${pageContext.request.contextPath}/js/GetAllBranch.js"></script>

	<!--     </form> -->
</body>

<!-- Dk/Admin/LoanEMIDueReport.aspx EDB D 09:27:21 GMT -->
</html>
