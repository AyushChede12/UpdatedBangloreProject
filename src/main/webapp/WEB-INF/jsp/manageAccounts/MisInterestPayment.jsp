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
				<h5 style="margin-left: 18px;">MIS INTEREST PAYMENT</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Accounts</a></li>
					<li class="active">MIS Interest Payment</li>
				</ol>
			</section>

			<section class="content">
				<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<!-- MIS Policy Details -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">MIS Policy Details</h3>
							</div>
							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Voucher No.</label>
										<div class="col-sm-8">
											<input type="text" id="voucherNo" class="form-control" readonly="readonly" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Policy No. <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="policyno" type="text" id="policyno" class="form-control" placeholder="Enter Policy No." />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Applicant Name <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="applicantname" type="text" id="applicantname" class="form-control" placeholder="Applicant Name" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Member Code</label>
										<div class="col-sm-8">
											<input name="membercode" type="text" id="membercode" class="form-control" placeholder="Member Code" />
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Policy Date</label>
										<div class="col-sm-8">
											<input name="policydate" type="date" id="policydate" class="form-control" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Policy Amount</label>
										<div class="col-sm-8">
											<input name="policyamount" type="number" step="0.01" id="policyamount" class="form-control mis-calc" placeholder="0.00" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Interest Rate (% p.a.)</label>
										<div class="col-sm-8">
											<input name="interestRate" type="number" step="0.01" id="interestRate" class="form-control mis-calc" value="10" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Monthly Interest</label>
										<div class="col-sm-8">
											<input name="intrestamount" type="number" step="0.01" id="intrestamount" class="form-control" readonly="readonly" value="0.00" />
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Scheme Name</label>
										<div class="col-sm-8">
											<input name="schemename" type="text" id="schemename" class="form-control" placeholder="MIS Scheme Plan" value="MIS Monthly Income" />
										</div>
									</div>
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Policy Branch</label>
										<div class="col-sm-8">
											<select name="policybranch" id="policybranch" class="form-control"></select>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- MIS Payment Details -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">MIS Payment Details</h3>
							</div>
							<div class="box-body form-horizontal">
								<div class="row four-field-row">
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Pay Amount <strong style="color: Red">*</strong></label>
										<div class="col-sm-8">
											<input name="payamount" type="number" step="0.01" id="payamount" class="form-control" placeholder="0.00" />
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
											<input type="text" id="accountNo" class="form-control" placeholder="Customer A/C for SBAccount" />
										</div>
									</div>
									<div class="col-md-6">
										<label class="col-sm-2 control-label">Remarks</label>
										<div class="col-sm-10">
											<input type="text" id="remarks" class="form-control" placeholder="MIS interest payout remarks" />
										</div>
									</div>
								</div>

								<div class="row col-md-12">
									<button type="button" id="btnResetMis" class="btn btn-warning pull-right margin-r-5">Reset</button>
									<button type="button" id="PaySave" class="btn btn-success pull-right margin-r-5">Pay MIS Interest</button>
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
								<h3 class="box-title">MIS Interest Payment History</h3>
							</div>
							<div class="box-body">
								<table class="table table-hover table-striped table-bordered" style="width: 100%;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th>Sr No</th>
											<th>Voucher No</th>
											<th>Policy No</th>
											<th>Applicant Name</th>
											<th>Policy Amt / Rate</th>
											<th>Pay Amount</th>
											<th>Pay Date</th>
											<th>Mode &amp; Branch</th>
											<th>Action</th>
										</tr>
									</thead>
									<tbody id="misTableBody"></tbody>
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
	<script src="${pageContext.request.contextPath}/js/manage_accounts/misInterestPayment.js"></script>
</body>
</html>
