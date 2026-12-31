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
								<div class="col-md-12" style="margin-bottom:12px;">
									<div class="btn-group">
										<button type="button" id="tabAccountTxn" class="btn btn-primary">
											<i class="fa fa-book"></i> Account Transactions (AccountTransaction)
										</button>
										<button type="button" id="tabBankTxn" class="btn btn-default">
											<i class="fa fa-bank"></i> Bank Transactions (BankTransaction)
										</button>
									</div>
									<button type="button" id="btnAddNewTxn" class="btn btn-success pull-right">
										<i class="fa fa-plus"></i> Add New Entry
									</button>
								</div>

								<div class="col-md-4" style="margin-top: 10px;">
									<label> <input type="radio" name="transaction"
										id="allTransaction" value="all" checked="checked" style="margin-left: 10px;"> All
										Transaction
									</label> <label> <input type="radio" name="transaction"
										id="voucherTransaction" value="voucher"
										style="margin-left: 20px;"> Voucher No.
									</label>
									<div style="margin-top:10px;">
										<select id="moduleFilter" class="form-control">
											<option value="ALL">All Modules</option>
											<option value="LEDGER_ENTRY">Cashier / New Ledger</option>
											<option value="PAYMENT">Outgoing Payment</option>
											<option value="RECEIPT">Incoming Receipt</option>
											<option value="TRANSFER">Account Transfer</option>
											<option value="MANUAL">Direct Account Txn</option>
											<option value="MANUAL_BANK">Direct Bank Txn</option>
											<option value="JOURNAL">Manual Journal</option>
											<option value="CHEQUE">Cheque Clearing</option>
											<option value="CONTRA">Contra Entry</option>
											<option value="INCENTIVE">Incentive Payment</option>
											<option value="MIS_INTEREST">MIS Interest Payment</option>
											<option value="MANDATE">Mandate Deposit</option>
										</select>
									</div>
								</div>
								<div class="col-md-8" style="margin-top: 10px;">
									<div class="row">
										<div class="col-md-6">
											<label for="voucherNo" class="control-label">Voucher No.</label>
											<input name="voucherNo" type="text" id="voucherNo"
												class="form-control" placeholder="Search by Voucher No." />
										</div>
										<div class="col-md-6">
											<label for="accountOrBankFilter" class="control-label">Account / Bank / Party</label>
											<input type="text" id="accountOrBankFilter"
												class="form-control" placeholder="Search A/C No, Bank Name or Party" />
										</div>
									</div>
									<div class="row" style="margin-top:8px;">
										<div class="col-md-4">
											<label for="branchFilter" class="control-label">Branch</label>
											<select id="branchFilter" class="form-control">
												<option value="ALL">All Branches</option>
											</select>
										</div>
										<div class="col-md-4">
											<label for="fromDateFilter" class="control-label">From Date</label>
											<input type="date" id="fromDateFilter" class="form-control" />
										</div>
										<div class="col-md-4">
											<label for="toDateFilter" class="control-label">To Date</label>
											<input type="date" id="toDateFilter" class="form-control" />
										</div>
									</div>

									<div class="row col-md-12" style="margin-top: 12px;">
										<input type="button" name="btnShow" value="Show" id="btnShow"
											class="btn btn-success pull-right margin-r-5" /> <input
											type="button" onclick="exportThePdf()" name="btnExport"
											value="Export CSV" id="btnExport"
											class="btn btn-info pull-right margin-r-5" /> <input
											type="button" name="btnDelete" value="Delete Selected" id="btnDelete"
											class="btn btn-danger pull-right margin-r-5" />
									</div>
								</div>

								<div class="col-md-12" style="margin-top:14px;">
									<div class="row" style="background:#eef8f8;padding:10px;border-radius:6px;border:1px solid #cce6e6;">
										<div class="col-md-3"><strong>Total Credit:</strong> <span id="sumCredit" class="text-success">0.00</span></div>
										<div class="col-md-3"><strong>Total Debit:</strong> <span id="sumDebit" class="text-danger">0.00</span></div>
										<div class="col-md-3"><strong>Net Balance:</strong> <span id="sumNet" class="text-primary">0.00</span></div>
										<div class="col-md-3"><strong>Uncleared (Pending):</strong> <span id="sumUnclear" class="text-warning">0.00</span></div>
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



							<!-- CRUD Modal for AccountTransaction & BankTransaction -->
							<div class="modal fade" id="txnCrudModal" tabindex="-1" role="dialog" aria-hidden="true">
								<div class="modal-dialog modal-lg" role="document">
									<div class="modal-content">
										<div class="modal-header" style="background:#008385;color:#fff;">
											<button type="button" class="close" data-dismiss="modal" style="color:#fff;"><span>&times;</span></button>
											<h4 class="modal-title" id="crudModalTitle">Account / Bank Transaction</h4>
										</div>
										<div class="modal-body">
											<input type="hidden" id="crudTxnId" />
											<input type="hidden" id="crudModeTarget" />
											<div class="row">
												<div class="col-md-3 form-group">
													<label>Voucher No. (Auto/Opt)</label>
													<input type="text" id="crudVoucherNo" class="form-control" placeholder="Auto-generated if blank" />
												</div>
												<div class="col-md-3 form-group">
													<label>Transaction Date</label>
													<input type="date" id="crudTxnDate" class="form-control" />
												</div>
												<div class="col-md-3 form-group">
													<label>Branch Name</label>
													<select id="crudBranchName" class="form-control"></select>
												</div>
												<div class="col-md-3 form-group">
													<label id="lblCrudGlOrBank">GL Head / Bank Name *</label>
													<input type="text" id="crudGlOrBank" class="form-control" placeholder="Select or type GL / Bank" />
												</div>
											</div>
											<div class="row">
												<div class="col-md-3 form-group">
													<label id="lblCrudContraOrBankAcc">Contra GL / Bank A/C No.</label>
													<input type="text" id="crudContraOrBankAcc" class="form-control" placeholder="Contra GL or Bank A/C No." />
												</div>
												<div class="col-md-3 form-group">
													<label>Customer A/C No. (Opt)</label>
													<input type="text" id="crudAccountNo" class="form-control" placeholder="Customer A/C No" />
												</div>
												<div class="col-md-3 form-group">
													<label>Account Holder / Party</label>
													<input type="text" id="crudHolderName" class="form-control" placeholder="Account Holder Name" />
												</div>
												<div class="col-md-3 form-group">
													<label>Type (Cr / Dr) *</label>
													<select id="crudTxnType" class="form-control">
														<option value="CREDIT">CREDIT (+)</option>
														<option value="DEBIT">DEBIT (-)</option>
													</select>
												</div>
											</div>
											<div class="row">
												<div class="col-md-3 form-group">
													<label>Amount (Rs.) *</label>
													<input type="number" step="0.01" id="crudAmount" class="form-control" placeholder="0.00" />
												</div>
												<div class="col-md-3 form-group">
													<label>Mode / Instrument</label>
													<select id="crudInstMode" class="form-control">
														<option value="CASH">CASH</option>
														<option value="NEFT">NEFT</option>
														<option value="RTGS">RTGS</option>
														<option value="IMPS">IMPS</option>
														<option value="UPI">UPI</option>
														<option value="CHEQUE">CHEQUE</option>
														<option value="DD">DD</option>
														<option value="TRANSFER">TRANSFER</option>
													</select>
												</div>
												<div class="col-md-3 form-group">
													<label>Cheque / UTR / Ref No.</label>
													<input type="text" id="crudInstrumentNo" class="form-control" placeholder="Instrument / Ref No." />
												</div>
												<div class="col-md-3 form-group">
													<label>Status</label>
													<select id="crudStatus" class="form-control">
														<option value="CLEARED">CLEARED</option>
														<option value="POSTED">POSTED</option>
														<option value="PENDING">PENDING</option>
														<option value="BOUNCED">BOUNCED</option>
													</select>
												</div>
											</div>
											<div class="row">
												<div class="col-md-3 form-group">
													<label>Instrument Date</label>
													<input type="date" id="crudInstrumentDate" class="form-control" />
												</div>
												<div class="col-md-9 form-group">
													<label>Narration / Remarks</label>
													<input type="text" id="crudNarration" class="form-control" placeholder="Transaction details" />
												</div>
											</div>
										</div>
										<div class="modal-footer">
											<button type="button" class="btn btn-default" data-dismiss="modal">Cancel</button>
											<button type="button" id="btnSaveCrudModal" class="btn btn-success">Save Record</button>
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
										<th scope="col">Mode / Status & Balance</th>
										<th scope="col">Action</th>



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
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_accounts/accountsCommon.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_accounts/transactionList.js"></script>
</body>
</html>