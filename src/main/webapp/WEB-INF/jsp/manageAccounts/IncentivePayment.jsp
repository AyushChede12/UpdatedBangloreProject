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
				<h5 style="margin-left: 18px;">INCENTIVE PAYMENT</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Accounts</a></li>
					<li class="active">Incentive Payment</li>
				</ol>
			</section>

			<section class="content">
				<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<!-- Search Box -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Search Advisor / Incentive History</h3>
							</div>
							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Manage Team Member</label>
										<div class="col-sm-8">
											<select id="teamMemberSelect" class="form-control select2" style="width:100%;">
												<option value="">-- Pick Team Member --</option>
											</select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Month Name</label>
										<div class="col-sm-8">
											<select name="searchMonth" id="searchMonth" class="form-control">
												<option value="ALL">All Months</option>
												<option value="January">January</option>
												<option value="February">February</option>
												<option value="March">March</option>
												<option value="April">April</option>
												<option value="May">May</option>
												<option value="June">June</option>
												<option value="July">July</option>
												<option value="August">August</option>
												<option value="September">September</option>
												<option value="October">October</option>
												<option value="November">November</option>
												<option value="December">December</option>
											</select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Code / Name</label>
										<div class="col-sm-8">
											<input type="text" id="searchCode" class="form-control" placeholder="Search by Code or Name" />
										</div>
									</div>
									<div class="col-md-3">
										<button type="button" id="btnSearchIncentive" class="btn btn-success pull-right">
											<i class="fa fa-search"></i> Search
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- Incentive Details -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Incentive Calculation &amp; Payment Details</h3>
							</div>
							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Voucher No.</label>
										<div class="col-sm-8">
											<input name="voucherNo" type="text" id="voucherNo" class="form-control" readonly="readonly" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Month <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<select name="monthname" id="monthname" class="form-control">
												<option value="January">January</option>
												<option value="February">February</option>
												<option value="March">March</option>
												<option value="April">April</option>
												<option value="May">May</option>
												<option value="June">June</option>
												<option value="July">July</option>
												<option value="August">August</option>
												<option value="September">September</option>
												<option value="October">October</option>
												<option value="November">November</option>
												<option value="December">December</option>
											</select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Team Member Code</label>
										<div class="col-sm-8">
											<input name="code" type="text" id="code" class="form-control" placeholder="Team Member Code" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Member Name <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="name" type="text" id="name" class="form-control" placeholder="Team Member Name" />
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Position</label>
										<div class="col-sm-8">
											<input name="position" type="text" id="position" class="form-control" placeholder="Designation / Position" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Self Business</label>
										<div class="col-sm-8">
											<input name="selfbusiness" type="number" step="0.01" id="selfbusiness" class="form-control inc-calc" value="0" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Team Business</label>
										<div class="col-sm-8">
											<input name="teambusiness" type="number" step="0.01" id="teambusiness" class="form-control inc-calc" value="0" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Total Business</label>
										<div class="col-sm-8">
											<input name="totalbusiness" type="number" step="0.01" id="totalbusiness" class="form-control" readonly="readonly" value="0.00" />
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Total Incentive <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="totalincentive" type="number" step="0.01" id="totalincentive" class="form-control inc-calc" placeholder="0.00" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">TDS (-)</label>
										<div class="col-sm-8">
											<input name="tds" type="number" step="0.01" id="tds" class="form-control inc-calc" value="0" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Service Charge (-)</label>
										<div class="col-sm-8">
											<input name="servicecharge" type="number" step="0.01" id="servicecharge" class="form-control inc-calc" value="0" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Allowance (+)</label>
										<div class="col-sm-8">
											<input name="allowance" type="number" step="0.01" id="allowance" class="form-control inc-calc" value="0" />
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Net Payable <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="netpayable" type="number" step="0.01" id="netpayable" class="form-control" readonly="readonly" value="0.00" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Pay Branch <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<select name="paybranch" id="paybranch" class="form-control"></select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Pay Date <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="paydate" type="date" id="paydate" class="form-control" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Payment By <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<select name="paymentby" id="paymentby" class="form-control">
												<option value="Cash">Cash</option>
												<option value="Cheque">Cheque</option>
												<option value="NEFT">NEFT</option>
												<option value="Online">Online / UPI</option>
												<option value="SBAccount">SBAccount (Credit A/C)</option>
											</select>
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Source Bank / Cash</label>
										<div class="col-sm-8">
											<select id="bankOrCash" class="form-control"></select>
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">SB Account No.</label>
										<div class="col-sm-8">
											<input type="text" id="accountNo" class="form-control" placeholder="If SBAccount mode" />
										</div>
									</div>
									<div class="col-md-6">
										<label class="col-sm-2 control-label">Remarks</label>
										<div class="col-sm-10">
											<input type="text" id="remarks" class="form-control" placeholder="Incentive payout remarks" />
										</div>
									</div>
								</div>

								<div class="row col-md-12">
									<button type="button" id="btnResetIncentive" class="btn btn-warning pull-right margin-r-5">Reset</button>
									<button type="button" id="btnPayIncentive" class="btn btn-success pull-right margin-r-5">Pay Incentive</button>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- Register Table -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container" style="overflow:auto;">
							<div class="box-header">
								<h3 class="box-title">Incentive Payment Register</h3>
							</div>
							<div class="box-body">
								<table class="table table-hover table-striped table-bordered" style="width: 100%;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th>Sr No</th>
											<th>Voucher No</th>
											<th>Month / Date</th>
											<th>Code &amp; Name</th>
											<th>Total Business</th>
											<th>Gross Incentive</th>
											<th>Deductions (TDS+Chg)</th>
											<th>Net Payable</th>
											<th>Mode &amp; Branch</th>
											<th>Action</th>
										</tr>
									</thead>
									<tbody id="incentiveTableBody"></tbody>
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
	<script src="${pageContext.request.contextPath}/js/manage_accounts/incentivePayment.js"></script>
</body>
</html>
