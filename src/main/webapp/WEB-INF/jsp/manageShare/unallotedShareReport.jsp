<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
				<h1 id="ContentPlaceHolder1_IdHeader"><b>MANAGE SHARES</b></h1>
				<h5>UNALLOTED SHARES &amp; EXTRA SHARE ALLOTMENT</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Shares</a></li>
					<li class="active">Unalloted Shares</li>
				</ol>
			</section>

			<form id="unallotedShareForm" onsubmit="return false;">
				<div class="wizard-steps">
					<div class="wizard-step active" id="step1">
						<div class="step-circle">1</div>
						<div class="step-title">ALLOTMENT DETAILS</div>
						<div class="wizard-line"></div>
					</div>
					<div class="wizard-step inactive" id="step2">
						<div class="step-circle">2</div>
						<div class="step-title">PAYMENT &amp; SETTLEMENT</div>
					</div>
				</div>

				<section class="content">
					<div id="shareAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

					<!-- Capital Summary Banner -->
					<div class="row" style="margin-bottom: 12px;">
						<div class="col-md-12">
							<div class="form-container" style="padding:14px;">
								<div class="row">
									<div class="col-md-3"><strong>Authorized Capital / Shares:</strong><br><span id="kpiAuthCap" class="text-primary">0.00 (0)</span></div>
									<div class="col-md-3"><strong>Allotted Paid-Up / Shares:</strong><br><span id="kpiPaidUp" class="text-success">0.00 (0)</span></div>
									<div class="col-md-3"><strong>Unallotted Capital / Shares:</strong><br><span id="kpiUnallotted" class="text-info">0.00 (0)</span></div>
									<div class="col-md-3"><strong>Customers with 0 Shares:</strong><br><span id="kpiZeroShare" class="text-danger">0</span></div>
								</div>
							</div>
						</div>
					</div>

					<!-- STEP 1: ALLOTMENT DETAILS -->
					<div id="shareDetailsSection" class="form-container">
						<div class="box-header with-border">
							<h3 class="box-title"><b>1. UNALLOTED SHARE ALLOTMENT DETAILS</b></h3>
						</div>

						<div class="box-body">
							<h4 style="color: #008385; margin: 10px 0 15px; text-decoration: underline;">BANK SOURCE &amp; MEMBER DETAILS</h4>
							<div class="row">
								<div class="col-md-3">
									<label>ALLOTMENT SOURCE (BANK MASTER / CAPITAL) <span style="color:red">*</span></label>
									<select id="bankSourceSelect" class="form-control"></select>
								</div>
								<div class="col-md-3">
									<label>BRANCH <span style="color:red">*</span></label>
									<select id="branchName" class="form-control"></select>
								</div>
								<div class="col-md-3">
									<label>SELECT CUSTOMER / MEMBER <span style="color:red">*</span></label>
									<select id="memberNo" class="form-control select2" style="width:100%;"></select>
								</div>
								<div class="col-md-3">
									<label>CLIENT NO / ID</label>
									<input id="clientNo" class="form-control" placeholder="Customer ID" />
								</div>
							</div>

							<div class="row" style="margin-top: 15px;">
								<div class="col-md-3">
									<label>MEMBER NAME <span style="color:red">*</span></label>
									<input id="memberName" class="form-control" style="text-transform: uppercase;" placeholder="Member Name" />
								</div>
								<div class="col-md-3">
									<label>ALLOTMENT DATE <span style="color:red">*</span></label>
									<input type="date" id="doj" class="form-control" />
								</div>
								<div class="col-md-3">
									<label>VOUCHER NO.</label>
									<input type="text" id="voucherNo" class="form-control" placeholder="Auto Voucher No." />
								</div>
								<div class="col-md-3">
									<label>CERTIFICATE NO.</label>
									<input type="text" id="certificateNoTo" class="form-control" placeholder="Auto Certificate No." />
								</div>
							</div>

							<h4 style="color: #008385; margin: 25px 0 15px; text-decoration: underline;">PREVIOUS SHARE HOLDING</h4>
							<div class="row">
								<div class="col-md-4">
									<label>PREVIOUS BALANCE (RS.)</label>
									<input id="previousBalance" class="form-control" readonly="readonly" value="0.00" />
								</div>
								<div class="col-md-4">
									<label>PREVIOUS NO. OF SHARES</label>
									<input id="previousShareNo" class="form-control" readonly="readonly" value="0" />
								</div>
								<div class="col-md-4">
									<label>PREVIOUS SHARE SERIAL NO.</label>
									<input id="previousShareSerialNo" class="form-control" readonly="readonly" value="-" />
								</div>
							</div>

							<h4 style="color: #008385; margin: 25px 0 15px; text-decoration: underline;">NEW SHARE ALLOTMENT CALCULATION</h4>
							<div class="row">
								<div class="col-md-2">
									<label>FACE VALUE (RS.) <span style="color:red">*</span></label>
									<input type="number" step="0.01" id="faceValue" value="10.00" class="form-control unallot-calc" />
								</div>
								<div class="col-md-2">
									<label>NO. OF SHARE <span style="color:red">*</span></label>
									<input type="number" step="1" min="1" id="noOfShare" class="form-control unallot-calc" placeholder="Qty" />
								</div>
								<div class="col-md-2">
									<label>ALLOTMENT AMT (RS.)</label>
									<input id="allotmentAmount" class="form-control" readonly="readonly" value="0.00" />
								</div>
								<div class="col-md-2">
									<label>SHARE SERIAL NO.</label>
									<input id="shareSerialNo" class="form-control" placeholder="e.g. 1 - 10" />
								</div>
								<div class="col-md-2">
									<label>NEW TOTAL SHARES</label>
									<input id="totalNoOfShare" class="form-control" readonly="readonly" value="0" />
								</div>
								<div class="col-md-2">
									<label>NEW BALANCE (RS.)</label>
									<input id="sharebalance" class="form-control" readonly="readonly" value="0.00" />
								</div>
							</div>

							<div class="row" style="margin-top: 20px;">
								<div class="col-md-6">
									<label>CUSTOMER PHOTO</label><br>
									<img id="preview" class="img-thumbnail" src="dist/img/avatar5.png" alt="Customer Photo" style="width: 110px; height: 110px; object-fit: cover;">
								</div>
							</div>
						</div>

						<div class="box-footer">
							<button type="button" id="btnResetUnallot" class="btn btn-warning">RESET</button>
							<button type="button" id="btnNextStep" class="btn btn-success pull-right">NEXT: PAYMENT DETAILS &rarr;</button>
						</div>
					</div>

					<!-- STEP 2: PAYMENT DETAILS -->
					<div id="paymentDetailsSection" class="form-container" style="display: none;">
						<div class="box-header with-border">
							<h3 class="box-title"><b>2. PAYMENT &amp; SETTLEMENT DETAILS</b></h3>
						</div>

						<div class="box-body" style="margin-top: 10px;">
							<div class="row">
								<div class="col-md-3">
									<label>TRANSFER DATE <span style="color:red">*</span></label>
									<input type="date" id="transferDate" class="form-control" />
								</div>
								<div class="col-md-3">
									<label>PAYMENT MODE <span style="color:red">*</span></label>
									<select id="paymode" class="form-control">
										<option value="Cash">CASH</option>
										<option value="Cheque">CHEQUE</option>
										<option value="Online">ONLINE</option>
										<option value="NEFT">NEFT</option>
										<option value="RTGS">RTGS</option>
										<option value="UPI">UPI</option>
										<option value="SBAccount">SB ACCOUNT</option>
										<option value="Transfer">TRANSFER</option>
									</select>
								</div>
								<div class="col-md-3">
									<label>SETTLEMENT BANK / CASH COUNTER</label>
									<select id="bankOrCash" class="form-control">
										<option value="Cash">Cash Counter</option>
									</select>
								</div>
								<div class="col-md-3">
									<label>CUSTOMER SB ACCOUNT NO. (IF SB MODE)</label>
									<input type="text" id="sbAccountNo" class="form-control" placeholder="Enter / Pick SB Account" />
									<small id="sbBalanceHint" class="text-info"></small>
								</div>
							</div>
							<br>
							<div class="row">
								<div class="col-md-12">
									<label>REMARKS</label>
									<textarea id="remarks" rows="2" class="form-control" placeholder="Enter remarks if any"></textarea>
								</div>
							</div>
						</div>

						<div class="box-footer">
							<button type="button" id="btnPrevStep" class="btn btn-default">&larr; PREVIOUS</button>
							<button type="button" id="btnCancelEdit" class="btn btn-warning pull-right" style="display:none;margin-left:8px;">CANCEL EDIT</button>
							<button type="button" id="btnSave" class="btn btn-success pull-right">SAVE ALLOTMENT</button>
						</div>
					</div>

					<!-- UNALLOTTED CUSTOMERS & REPORT TABLE -->
					<div class="form-container" style="margin-top: 16px;">
						<div class="box-header with-border">
							<h3 class="box-title"><b>UNALLOTED SHARE REPORT &amp; CUSTOMER HOLDINGS</b></h3>
						</div>
						<div class="box-body">
							<div class="row" style="margin-bottom: 12px;">
								<div class="col-md-3">
									<label>Branch</label>
									<select id="filterBranch" class="form-control">
										<option value="ALL">All Branches</option>
									</select>
								</div>
								<div class="col-md-3">
									<label>View Filter</label>
									<select id="filterOnlyZero" class="form-control">
										<option value="true">Unallotted Only (0 Shares)</option>
										<option value="false">All Customers (With &amp; Without Shares)</option>
									</select>
								</div>
								<div class="col-md-4">
									<label>Search Customer</label>
									<input type="text" id="filterSearch" class="form-control" placeholder="Search Client ID, Name or Mobile" />
								</div>
								<div class="col-md-2" style="padding-top:25px;">
									<button type="button" id="btnSearchUnalloted" class="btn btn-success btn-sm"><i class="fa fa-search"></i> Search</button>
								</div>
							</div>

							<div style="overflow: auto !important;">
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" style="width: 100%; border-collapse: collapse;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th>Sr No</th>
											<th>Customer ID / No</th>
											<th>Customer Name</th>
											<th>Branch</th>
											<th>Reg. Date</th>
											<th>Current Shares</th>
											<th>Share Balance (Rs.)</th>
											<th>Latest Serial</th>
											<th>Action</th>
										</tr>
									</thead>
									<tbody id="unallotedTableBody"></tbody>
								</table>
							</div>
						</div>
					</div>
				</section>
			</form>
		</div>
		<div class="control-sidebar-bg"></div>
	</div>

	<script src="bower_components/jquery/dist/jquery.min.js"></script>
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	<script src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_share/unallotedShares.js"></script>
</body>
</html>
