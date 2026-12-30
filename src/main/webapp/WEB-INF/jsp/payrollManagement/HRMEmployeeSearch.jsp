<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true"
	onload="getAllBranchEmployeeSearch(); getAllDepartments(); getAllDesignation();">
	<form method="post" action="" id="form1">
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
				Sys.WebForms.PageRequestManager._initialize(
						'ctl00$ScriptManager1', 'form1', [], [], [], 90,
						'ctl00');
				//]]>
			</script>
			<!-- Content Wrapper. Contains page content -->
			<div class="content-wrapper" style="min-height: 1105.75px;">
				<section class="content-header">
					<h1 id="ContentPlaceHolder1_IdHeader">
						<b>PAYROLL MANAGEMENT</b>
					</h1>
					<h5 style="margin-left: 18px;">TEAM MEMBER SEARCH</h5>
					<ol class="breadcrumb">
						<li><a href="Home.html"><i class="fa fa-dashboard"></i>
								Home</a></li>
						<li><a href="#">Dashboard</a></li>
						<li class="active">Search Employee</li>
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
										<div class="col-md-3">
											<label>Branch :</label> <select name="branch" id="branch"
												class="form-control select2" style="width: 100%;">
												<option value="All">All Branch</option>

											</select>
										</div>
										<div class="col-md-3">
											<label>From Date :</label>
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
										<div class="col-md-3">
											<label>To Date :</label>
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
										<div class="col-md-3">
											<label>Employee Name :</label> <input name="empName"
												type="text" id="empName" class="form-control"
												Placeholder="Enter Employee Name" autocomplete="off" />
										</div>
									</div>
									<div class="row four-field-row">
										<div class="col-md-3">
											<label>Employee Code :</label> <input name="empCode"
												type="text" id="empCode" class="form-control"
												Placeholder="Enter Employee Code" autocomplete="off" />
										</div>
										<div class="col-md-3">
											<label>Mobile No. :</label> <input name="phoneNo" type="text"
												id="phoneNo" class="form-control"
												Placeholder="Enter Mobile No." autocomplete="off" />
										</div>
										<div class="col-md-3">
											<label>Designation :</label> <select name="designation"
												id="designation" class="form-control" style="width: 100%;">
												<option>Select</option>
											</select>
										</div>
										<div class="col-md-3">
											<label>Department :</label> <select name="department"
												id="department" class="form-control" style="width: 100%;">
												<option>Select</option>
											</select>
										</div>
									</div>
									<div class="text-center">
										<a id="ContentPlaceHolder1_btnSearch" class="btn btn-success"
											onclick="showTableDataOfEmployeeSearch();"><span
											class="fa fa-search"></span> SEARCH</a> <a
											id="ContentPlaceHolder1_btnPrint" class="btn btn-warning"><span
											class="fa fa-print"></span> PRINT</a>
									</div>
								</div>
							</div>
							<div class="form-container"
								style="box-shadow: none; overflow: auto !important;">
								<div class="box-header">
									<h3 class="box-title">Search Result</h3>
								</div>
								<div class="box-body">
									<table cellspacing="0" cellpadding="3" rules="all"
										class="display nowrap table table-hover table-striped table-bordered"
										border="1" style="width: 100%; border-collapse: collapse;">
										<caption>Search</caption>
										<tr style="color: White; background-color: #008385;">
											<th scope="col">ID</th>
											<th scope="col">DOJ</th>
											<th scope="col">CSP NAME</th>
											<th scope="col">EMPLOYEE NAME</th>
											<th scope="col">AGE</th>
											<th scope="col">PHONE NO</th>
											<th scope="col">NOMINEE NAME</th>
											<th scope="col">ADDRESS</th>
											<th scope="col">BANK ACCOUNT</th>
											<th scope="col">DESIGNATION</th>
											<th scope="col">DEPARTMENT</th>
										</tr>
										<tbody id="table">

										</tbody>
									</table>

									<div></div>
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

		<script src="${pageContext.request.contextPath}/js/payroll.js"></script>
		<!-- Select2 -->
		<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
		<script>
			$(function() {
				//Initialize Select2 Elements
				$('.select2').select2();
				//Datemask dd/mm/yyyy
				$('#datemask').inputmask('dd/mm/yyyy', {
					'placeholder' : 'dd/mm/yyyy'
				})
				//Datemask2 mm/dd/yyyy
				$('#datemask2').inputmask('mm/dd/yyyy', {
					'placeholder' : 'mm/dd/yyyy'
				})
				//Date range picker
				$('#reservation').daterangepicker()
				//Date range picker with time picker
				$('#reservationtime').daterangepicker({
					timePicker : true,
					timePickerIncrement : 30,
					locale : {
						format : 'MM/DD/YYYY hh:mm A'
					}
				})
				$('#daterange-btn')
						.daterangepicker(
								{
									ranges : {
										'Today' : [ moment(), moment() ],
										'Yesterday' : [
												moment().subtract(1, 'days'),
												moment().subtract(1, 'days') ],
										'Last 7 Days' : [
												moment().subtract(6, 'days'),
												moment() ],
										'Last 30 Days' : [
												moment().subtract(29, 'days'),
												moment() ],
										'This Month' : [
												moment().startOf('month'),
												moment().endOf('month') ],
										'Last Month' : [
												moment().subtract(1, 'month')
														.startOf('month'),
												moment().subtract(1, 'month')
														.endOf('month') ]
									},
									startDate : moment().subtract(29, 'days'),
									endDate : moment()
								},
								function(start, end) {
									$('#daterange-btn span').html(
											start.format('DD/MM/YYYY') + ' - '
													+ end.format('DD/MM/YYYY'))
								})
				//Date picker
				$('#datepicker').datepicker({
					autoclose : true
				})
				//Money Euro
				$('[data-mask]').inputmask()

				//iCheck for checkbox and radio inputs
				$('span[type="checkbox"].minimal').iCheck({
					checkboxClass : 'icheckbox_minimal-blue',
					radioClass : 'iradio_minimal-blue'
				})
			})
		</script>
	</form>
</body>
<!-- Dk/Admin/HRMEmployeeSearch.aspx EDB D 09:27:24 GMT -->
</html>