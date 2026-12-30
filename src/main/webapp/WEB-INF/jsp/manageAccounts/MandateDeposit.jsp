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
				<h5 style="margin-left: 18px;">MANDATE DEPOSIT TO BANK</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Accounts</a></li>
					<li class="active">Mandate Deposit To Bank</li>
				</ol>
			</section>

			<section class="content">
				<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<!-- Collection & Withdrawal Summary -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Mandate Reserve Summary (Deposits vs Withdrawals)</h3>
							</div>
							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">From Date</label>
										<div class="col-sm-8"><input type="date" id="fromdate" class="form-control" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">To Date</label>
										<div class="col-sm-8"><input type="date" id="todate" class="form-control" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">FD Deposit</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="fddeposit" class="form-control mnd-calc" value="0" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">MIS Deposit</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="misdeposit" class="form-control mnd-calc" value="0" /></div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">RD Deposit</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="rddeposit" class="form-control mnd-calc" value="0" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Savings Deposit</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="savingsdeposit" class="form-control mnd-calc" value="0" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Flexi Deposit</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="flexideposit" class="form-control mnd-calc" value="0" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Total Deposit</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="totaldeposit" class="form-control" readonly="readonly" value="0.00" /></div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Savings Withdrawal</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="savingswithdrawal" class="form-control mnd-calc" value="0" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Flexi Withdrawal</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="flexiwithdrawal" class="form-control mnd-calc" value="0" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Maturity Principal</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="maturityprincipal" class="form-control mnd-calc" value="0" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Total Withdrawal</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="totalwithdrawal" class="form-control" readonly="readonly" value="0.00" /></div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Net Balance</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="totalbalance" class="form-control" readonly="readonly" value="0.00" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Prev FD Deposited</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="previousfddeposited" class="form-control" value="0" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Unencumbered (%)</label>
										<div class="col-sm-8"><input type="text" id="unencumbered" class="form-control" value="10%" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Unencumbered Amt</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="unencumberedamount" class="form-control" value="0" /></div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- Bank FD Deposit Entry -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Bank Fixed Deposit Details</h3>
							</div>
							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Bank Name <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<select id="bankname" class="form-control"></select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Bank Address</label>
										<div class="col-sm-8"><input type="text" id="bankaddress" class="form-control" placeholder="Branch / City" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">FD No.</label>
										<div class="col-sm-8"><input type="text" id="fdno" class="form-control" placeholder="Bank FD Receipt No." /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">FD Amount <strong style="color: Red">*</strong></label>
										<div class="col-sm-8"><input type="number" step="0.01" id="fdamt" class="form-control" placeholder="0.00" /></div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Maturity Amount</label>
										<div class="col-sm-8"><input type="number" step="0.01" id="maturityamt" class="form-control" placeholder="0.00" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">FD Date</label>
										<div class="col-sm-8"><input type="date" id="fddate" class="form-control" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Maturity Date</label>
										<div class="col-sm-8"><input type="date" id="maturitydate" class="form-control" /></div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Payment Mode</label>
										<div class="col-sm-8">
											<select id="paymentby" class="form-control">
												<option value="NEFT">NEFT</option>
												<option value="RTGS">RTGS</option>
												<option value="Cheque">Cheque</option>
												<option value="Cash">Cash</option>
											</select>
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-12">
										<label class="col-sm-1 control-label">Remarks</label>
										<div class="col-sm-11"><input type="text" id="remarks" class="form-control" placeholder="Mandate deposit details / notes" /></div>
									</div>
								</div>

								<div class="row col-md-12">
									<button type="button" id="btnResetMandate" class="btn btn-warning pull-right margin-r-5">Reset</button>
									<button type="button" id="btnSaveMandate" class="btn btn-success pull-right margin-r-5">Save Mandate Deposit</button>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- History Table -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container" style="overflow:auto;">
							<div class="box-header">
								<h3 class="box-title">Mandate Deposit Register</h3>
							</div>
							<div class="box-body">
								<table class="table table-hover table-striped table-bordered" style="width: 100%;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th>Sr No</th>
											<th>Bank Name</th>
											<th>FD No</th>
											<th>FD Date &rarr; Maturity</th>
											<th>Total Deposit / Wd</th>
											<th>Net Balance</th>
											<th>FD Amount</th>
											<th>Maturity Amt</th>
											<th>Action</th>
										</tr>
									</thead>
									<tbody id="mandateTableBody"></tbody>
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
	<script src="${pageContext.request.contextPath}/js/manage_accounts/mandateDeposit.js"></script>
</body>
</html>
