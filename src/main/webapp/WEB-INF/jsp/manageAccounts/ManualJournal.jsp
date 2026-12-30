<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<div style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
		<jsp:include page="../menu.jsp" />
		<jsp:include page="../asideMenu.jsp" />

		<div class="content-wrapper" style="min-height: 1105.75px;">
			<section class="content-header">
				<h1 id="ContentPlaceHolder1_IdHeader">
					<b>MANAGE ACCOUNT</b>
				</h1>
				<h5 style="margin-left: 18px;">MANUAL JOURNAL ENTRY</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Accounts</a></li>
					<li class="active">Manual Journal</li>
				</ol>
			</section>

			<section class="content">
				<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<!-- Search Box -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Search Box</h3>
							</div>
							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Select Branch</label>
										<div class="col-sm-8">
											<select name="selectbranch" id="selectbranch" class="form-control select2" style="width: 100%;">
												<option value="ALL">All Branches</option>
											</select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">From Date</label>
										<div class="col-sm-8">
											<input name="fromdate" type="date" id="fromdate" class="form-control" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">To Date</label>
										<div class="col-sm-8">
											<input name="todate" type="date" id="todate" class="form-control" />
										</div>
									</div>
									<div class="col-md-3">
										<button type="button" id="btnSearchJournal" class="btn btn-success pull-right">
											<i class="fa fa-search"></i> Search
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- Journal Entry Details -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Journal Voucher Entry Details</h3>
							</div>
							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Select Branch <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<select name="selectbranchs" id="selectbranchs" class="form-control select2" style="width: 100%;">
												<option value="">-- Select Branch --</option>
											</select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Receipt / Voucher No.</label>
										<div class="col-sm-8">
											<input name="receiptno" type="text" id="receiptno" readonly="readonly" class="form-control" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Txn Date <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="txndate" type="date" id="txndate" class="form-control" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Amount <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="amount" type="number" step="0.01" id="amount" class="form-control" placeholder="Enter Amount" />
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Select Cr. Ledger <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<select name="selectcrledger" id="selectcrledger" class="form-control select2" style="width: 100%;">
												<option value="">-- Select Cr. Ledger --</option>
											</select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Select Dr. Ledger <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<select name="selectdrledger" id="selectdrledger" class="form-control select2" style="width: 100%;">
												<option value="">-- Select Dr. Ledger --</option>
											</select>
										</div>
									</div>
									<div class="col-md-6">
										<label class="col-sm-2 control-label">Remarks</label>
										<div class="col-sm-10">
											<input name="remarks" type="text" id="remarks" class="form-control" placeholder="Enter Journal Narration / Remarks" />
										</div>
									</div>
								</div>

								<div class="row col-md-12">
									<button type="button" id="btnResetJournal" class="btn btn-warning pull-right margin-r-5">Reset</button>
									<button type="button" id="btnSaveJournal" class="btn btn-success pull-right margin-r-5">Save Journal</button>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- Search Result Table -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container" style="overflow:auto;">
							<div class="box-header">
								<h3 class="box-title">Journal Voucher Register</h3>
							</div>
							<div class="box-body">
								<table class="table table-hover table-striped table-bordered" style="width: 100%;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th>Sr No</th>
											<th>Voucher No</th>
											<th>Txn Date</th>
											<th>Branch</th>
											<th>Credit Ledger</th>
											<th>Debit Ledger</th>
											<th>Amount</th>
											<th>Remarks</th>
											<th>Action</th>
										</tr>
									</thead>
									<tbody id="journalTableBody"></tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</section>
		</div>
		<div class="control-sidebar-bg"></div>
	</div>

	<script src="bower_components/jquery/dist/jquery.min.js"></script>
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_accounts/accountsCommon.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_accounts/manualJournal.js"></script>
</body>
</html>
