<jsp:include page="../header.jsp" />
<body onload="getRelativeDetails()" class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<form method="post" action="SaveRelation"
		modelAttribute="Relationrelative" name="Relationrelative" id="form1">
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
						<b>CUSTOMIZATION</b>
					</h1>
					<h5 style="margin-left: 18px;">ADD RELATIVES</h5>
				</section>
				<section class="content">
					<div class="row">
						<div class="col-xs-12">
							<div class="form-container">
								<div class="box-header ">
									<h3 class="box-title">Add New Relation</h3>
								</div>
								<div class="box-body">
									<div class="row" style="margin-top: 15px;">
										<input type="hidden" id="id">
										<div class="col-md-5">

											<label>NEW RELATION :<strong style="color: Red">*</strong></label>
											<input name="relation" type="text" id="relationName"
												class="form-control" /> <span id="relationmsg"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
												Relation Name</span> <small id="vrelation" style="color: red;"></small>

										</div>
									</div>
									<div class="row">
										<div class="col-md-12 text-center" style="margin-top: 20px;">
											<button type="button" class="btn btn-success"
												id="saveRelation" onclick="addRelation()">ADD</button>
											<button type="button" class="btn btn-success"
												id="updateRelations" onclick="updateRelation()"
												style="display: none;">UPDATE</button>
										</div>
									</div>
								</div>
							</div>
							<div class="form-container" style="overflow: auto"!important;">
								<div class="box-body">
									<div class="clearfix margin-bottom-10"></div>
									<div>
										<table cellspacing="0" cellpadding="3" rules="all"
											class="display nowrap table table-hover table-striped table-bordered"
											border="1" style="width: 100%; border-collapse: collapse;">

											<tr style="color: White; background-color: #008385;">
												<th scope="col">SLNO</th>
												<th scope="col">RELATIONS</th>
												<th scope="col">Edit</th>
												<th scope="col">DELETE</th>
											</tr>
											<tbody id="RelationTable">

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

		<script src="dist/js/customization/AddRelation.js"></script>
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

	</form>
</body>
</html>