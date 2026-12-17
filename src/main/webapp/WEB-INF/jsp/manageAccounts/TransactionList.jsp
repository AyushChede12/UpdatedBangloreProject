<%@ page import="java.util.List"%>
<%@ page import="com.society.application.model.Member"%>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<jsp:include page="../header.jsp" />

<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true" onload="">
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
					<b>MANAGE ACCOUNT</b>
				</h1>
				<h5 style="margin-left: 18px;">TRANSACTION LIST</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Accounting</li>
				</ol>
			</section>
			<!-- <form method="post" action="/newAccount" id="form1" modelAttribute="NewAccount"
						enctype="multipart/form-data"> -->
			<section class="content">
				<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>
				<div class="row">
					<div class="col-md-12">
						<div class="box box-success form-container">
							<div class="box-header ">
								<h3 class="box-title">All Transaction Details</h3>
							</div>
							<div class="box-body">
								<div class="col-md-6" style="margin-top: 20px;">

									<label> <input type="radio" name="transaction"
										id="allTransaction" value="all" style="margin-left: 30px;">All
										Transaction
									</label> <label> <input type="radio" name="transaction"
										id="voucherTransaction" value="voucher"
										style="margin-left: 30px;">Voucher No.
									</label>

								</div>
								<div class="col-md-6"style="margin-top: 15px;">
									<h5 style="font-weight: bold; margin-left: 10px;">Todays
										Transaction :</h5>
									
										<label for="voucherNo" class="col-sm-4 control-label">Voucher
											No.</label>

										<div class="col-sm-8">
											<input name="voucherNo" type="text" id="voucherNo"
												class="form-control" placeholder="Enter Voucher No."
												disabled="disabled" />
										</div>
									

									<div class="row col-md-12" style="margin-top: 15px;">
										<input type="button" name="btnShow" value="Show" id="btnShow"
											class="btn btn-success pull-right margin-r-5" /> <input
											type="button" onclick="exportThePdf()" name="btnExport"
											value="Export" id="btnExport"
											class="btn btn-success pull-right margin-r-5" /> <input
											type="button" name="btnDelete" value="Delete" id="btnDelete"
											class="btn btn-success pull-right margin-r-5" />
									</div>
								</div>
							</div>
						</div>
					</div>
					<div class="col-md-2"></div>
					<div class="box box-success"
						style="box-shadow: none; overflow: auto !important;">
						<div class="box-header with-border">
							<div class="box-tools pull-right"></div>
						</div>
						<div class="box-body">
							<div class="clearfix margin-bottom-10"></div>


							<!-- Modal -->
							<div class="modal fade" id="exampleModalCenter" tabindex="-1"
								role="dialog" aria-labelledby="exampleModalCenterTitle"
								aria-hidden="true">
								<div class="modal-dialog modal-dialog-centered" role="document">
									<div class="modal-content">
										<div class="modal-header">
											<h5 class="modal-title" id="exampleModalCenterTitle">
												Denomination.. ..</h5>
											<h5 class="modal-title" id="cashierType"></h5>
											<!-- Dynamically display "OUT" -->
											<button type="button" class="close" data-dismiss="modal"
												aria-label="Close">
												<span aria-hidden="true">&times;</span>
											</button>
										</div>
										<div class="modal-body">
											<table class="table table-hover">
												<thead>
													<tr>
														<th scope="col">#</th>
														<th scope="col">NO of Denomination</th>
														<th scope="col">Value</th>
														<th scope="col">Amount</th>
													</tr>
												</thead>
												<tbody id="denominationTableBody">
													<!-- Table body will be populated dynamically using JavaScript -->
												</tbody>
											</table>
										</div>
										<div class="modal-footer">
											<button type="button" class="btn btn-secondary"
												data-dismiss="modal">Close</button>
										</div>
									</div>
								</div>
							</div>



							<table cellspacing="0" cellpadding="3" rules="all"
								class="display nowrap table table-hover table-striped table-bordered"
								border="1" style="width: 100%; border-collapse: collapse;"
								id="dataTable">
								<thead>
									<tr style="color: White; background-color: #008385;">


										<th scope="col">Select / Sr No</th>
										<th scope="col">Voucher No</th>
										<th scope="col">Type</th>
										<th scope="col">Date</th>
										<th scope="col">GL / Details</th>
										<th scope="col">Account No.</th>
										<th scope="col">Account Holder</th>
										<th scope="col">Details</th>
										<th scope="col">Debit</th>
										<th scope="col">Credit</th>
										<th scope="col">Mode / Status</th>
										<th scope="col">Branch</th>



									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>



						</div>
					</div>
					<div class="box-body">
						<div class="clearfix margin-bottom-10"></div>
					</div>
				</div>
			</section>
			<!-- </form> -->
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
	<script src="dist/js/adminlte.min.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="dist/js/demo.js"></script>
	<script src="dist/js/NewAccountInvestment.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="dist/js/manage_accounts/accountsCommon.js"></script>
	<script src="dist/js/manage_accounts/transactionList.js"></script>
</body>
</html>