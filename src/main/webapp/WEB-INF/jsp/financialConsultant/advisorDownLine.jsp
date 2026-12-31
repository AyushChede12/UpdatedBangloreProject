<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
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
			<!-- Content Wrapper. Contains page content -->
			<div class="content-wrapper" style="min-height: 1105.75px;">

				<section class="content-header">
					<h1 id="ContentPlaceHolder1_IdHeader">
						<b>FINANCIAL/CONSULTANT</b>
					</h1>
					<h5 style="margin-left: 18px;">VIEW DOWNLINE</h5>
					<ol class="breadcrumb">
						<li><a href="Home.html"><i class="fa fa-dashboard"></i>
								Home</a></li>
						<li><a href="#">Dashboard</a></li>
						<li class="active">Tree</li>
					</ol>
				</section>
				<section class="content">
					<div class="row">
						<div class="col-md-12">
							<div class="form-container">
								<div class="box-header ">
									<h3 class="box-title">Search Box</h3>
								</div>
								<div class="box-body">
									<!-- <div class="clearfix"></div> -->
									<div class="col-md-12" style="margin-top: 15px;">
										<div class="col-md-4">

											<label>Financial Code :</label> <input
												name="advisorSearchbyCode" type="text"
												id="advisorSearchbyCode"
												class="form-control" Placeholder="Enter Advisor Code"
												autocomplete="off" style="text-transform: uppercase;" />

										</div>
										<div style="margin-top: 25px;">
											<button type="button" id="ContentPlaceHolder1_btnSearch"
												class="btn btn-success " onclick="ShowDetails();">SEARCH</button>
										</div>




										<!-- <div class="col-md-4">

											<label>Advisor Name :</label> <input name="advisorName"
												type="text" readonly="readonly" id="advisorName"
												class="form-control" autocomplete="off" />

										</div>
										<div class="col-md-4">

											<label>Position :</label> <input name="position" type="text"
												readonly="readonly" id="position" class="form-control"
												autocomplete="off" />

										</div> -->
									</div>
									<!-- <div class="col-md-12">
										<div class="col-md-12">

											<label></label>
											                                    <a id="ContentPlaceHolder1_btnSearch" 
											                                    	class="btn btn-success margin-20" 
											                                    		href="javascript:getByAdvisorCode();gettableAdvisor()">
											                                    		<span class="fa fa-search"></span> SEARCH</a>


										</div>
									</div> -->
								</div>

							</div>


							<div class="form-container" style="overflow: auto !important;">
								<!-- <div class="box-body">

									 <a href="#ContentPlaceHolder1_tvChain_SkipLink"><img alt="Skip Navigation Links." src="../WebResource36b9.gif?d=n6roid9SKBH96J-M01DIwXu8AFTlJ0NKCwSCBAM-p8e2lSHer2vgGuJjw3jVuvLHAQmmzlIaZuZsC-ewAFbHN546Bjo9RqSioCmd2B2TAq01&amp;t=637290976998988531" width="0" height="0" style="border-width:0px;" /></a><div id="ContentPlaceHolder1_tvChain" style="font-size:Medium;">
								</div> -->
								<a id="ContentPlaceHolder1_tvChain_SkipLink"></a>
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" id="ContentPlaceHolder1_gdvData"
									class="display nowrap table table-hover table-striped table-bordered"
									id="shareCertificate"
									style="min-width: 2000px; border-radius: 8px;">
									<caption></caption>
									<tr style="color: White; background-color: #FF5349;">
										<th style="border-radius: 8px 0 0">SLNO</th>
										<th>FINANCIAL CODE</th>
										<th>FINANCIAL NAME</th>
										<th>JOINING DATE</th>
										<th>DOB</th>
										<th>CONTACT NO</th>
										<th>BRANCH</th>
										<th>ADDRESS</th>
										<th>DISTRICT</th>
										<th>STATE</th>
										<th>PIN CODE</th>
										<th>PROFESSION</th>
										<th>ACADEMIC BACKGROUND</th>
										<th>STATUS</th>
										<th>EDIT</th>
										<th style="border-radius: 0 8px 0 0">DELETE</th>
									</tr>

									<tbody id="tableBodyAdvisor">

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
		<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
		<!-- AdminLTE App -->
		<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
		<script>
			var contextPath = "${pageContext.request.contextPath}";
		</script>
		<script src="${pageContext.request.contextPath}/js/financialConsultant/AddNewConsultant.js"></script>



		<!-- <script src="bower_components/jquery/dist/jquery.min.js"></script>
		Bootstrap 3.3.7
		<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
		InputMask
		<script src="plugins/input-mask/jquery.inputmask.js"></script>
		<script src="plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
		<script src="plugins/input-mask/jquery.inputmask.extensions.js"></script>
		date-range-picker
		<script src="bower_components/moment/min/moment.min.js"></script>
		<script
			src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>
		bootstrap datepicker
		<script
			src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>
		bootstrap color picker
		<script
			src="bower_components/bootstrap-colorpicker/dist/js/bootstrap-colorpicker.min.js"></script>
		bootstrap time picker
		<script src="plugins/timepicker/bootstrap-timepicker.min.js"></script>
		SlimScroll
		<script
			src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
		iCheck 1.0.1
		<script src="plugins/iCheck/icheck.min.js"></script>
		FastClick
		<script src="bower_components/fastclick/lib/fastclick.js"></script>
		
		AdminLTE for demo purposes
		<script src="${pageContext.request.contextPath}/js/demo.js"></script>
		Select2
		<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
 -->
	</form>
</body>
</html>
