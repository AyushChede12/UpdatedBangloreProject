<jsp:include page="../header.jsp" />
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<form>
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
					<h5 style="margin-left: 18px;">ADD TALUKA</h5>
					<ol class="breadcrumb">
						<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
						<li><a href="#">Dashboard</a></li>
						<li class="active">Add Taluka</li>
					</ol>
				</section>
				<section class="content">
					<div class="row">
						<div class="col-xs-12">
							<div class="form-container">
								<div class="box-header ">
									<h3 class="box-title">Add New Taluka</h3>
								</div>
								<div class="box-body">
									<div class="row" style="margin-top: 15px;">
										<input type="hidden" id="id">
										<div class="col-md-4">

											<label>State :<strong style="color: Red">*</strong></label> <input
												name="state" type="text" id="state" class="form-control" />
											<span id="stateMsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												State</span><small id="vstate" style="color: red;"></small>

										</div>
										<div class="col-md-4">

											<label>District : <strong style="color: Red">*</strong></label>
											<input name="district" type="text" id="district"
												class="form-control" /> <span id="districtMsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												District</span><small id="vdistrict" style="color: red;"></small>

										</div>
										<div class="col-md-4">

											<label>New Taluka : <strong style="color: Red">*</strong></label>
											<input name="taluka" type="text" id="taluka"
												class="form-control" /> <span id="fyNameMsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												New Taluka</span><small id="vtaluka" style="color: red;"></small>
										</div>
									</div>
									<div class="row">
										<div class="col-md-12 text-center" style="margin-top: 20px;">
											<button type="button" class="btn btn-success"
												id="saveTalukaBtn">
												<i class="fa fa-save"></i> ADD
											</button>
											<button type="button" class="btn btn-success" id="updateData"
												onclick="updateTaluka()" style="display: none;">UPDATE</button>
										</div>
									</div>
								</div>
							</div>
							<div class="form-container table-responsive">
								<div class="box-body">

									<table
										class="table table-bordered table-hover table-striped custom-table datatable">
										<thead>
											<tr>
												<th>SR.NO</th>
												<th scope="col">STATE</th>
												<th scope="col">DISTRICT</th>
												<th scope="col">TALUKA</th>
												<th scope="col">EDIT</th>
												<th scope="col">DELETE</th>
											</tr>
										</thead>
										<tbody id="tableBody">
											<!-- dynamic rows -->
										</tbody>
									</table>
								</div>
							</div>
						</div>
				</section>
			</div>
			<!-- /.content-wrapper -->
			<div class="control-sidebar-bg"></div>
		</div>
		<script src="${pageContext.request.contextPath}/js/customization/addTaluka.js"></script>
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
		<script type="text/javascript">
			
		</script>
	</form>
</body>
</html>