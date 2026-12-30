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
				<h5>TRANSFER SHARE (BANK TO CUSTOMER &amp; CUSTOMER TO CUSTOMER)</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Shares</a></li>
					<li class="active">Transfer Share</li>
				</ol>
			</section>

			<form id="transferShareForm" onsubmit="return false;">
				<div class="wizard-steps">
					<div class="wizard-step active" id="step1">
						<div class="step-circle">1</div>
						<div class="step-title">SHARE TRANSFER DETAILS</div>
						<div class="wizard-line"></div>
					</div>
					<div class="wizard-step inactive" id="step2">
						<div class="step-circle">2</div>
						<div class="step-title">PAYMENT &amp; SETTLEMENT</div>
					</div>
				</div>

				<section class="content">
					<div id="shareAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

					<!-- STEP 1: SHARE TRANSFER DETAILS -->
					<div id="shareDetailsSection" class="form-container">
						<div class="box-header with-border">
							<h3 class="box-title"><b>1. SHARE TRANSFER DETAILS</b></h3>
							<span class="pull-right text-muted" id="capitalStatusBadge" style="font-size:12px;"></span>
						</div>

						<div class="box-body">
							<!-- Transfer Mode Switcher -->
							<div class="row" style="margin-top: 10px;">
								<div class="col-md-12">
									<div style="background:#eef8f8;padding:12px 15px;border-radius:6px;border:1px solid #cce6e6;">
										<label style="margin-right:20px;font-weight:bold;">TRANSFER TYPE <span style="color:red">*</span> :</label>
										<label style="margin-right:25px;cursor:pointer;">
											<input type="radio" name="transferType" id="modeBankToCust" value="BANK_TO_CUSTOMER" checked="checked" />
											<strong>Bank to Customer</strong> (Primary Issue / Promoter Allotment)
										</label>
										<label style="cursor:pointer;">
											<input type="radio" name="transferType" id="modeCustToCust" value="CUSTOMER_TO_CUSTOMER" />
											<strong>Customer to Customer</strong> (Secondary Member Share Transfer)
										</label>
									</div>
								</div>
							</div>
							<br>

							<!-- Source Panel: BankMaster/Founder OR From Customer (ClientMaster) -->
							<div id="bankSourcePanel" class="row">
								<div class="col-md-4">
									<label>FROM BANK (BANK MASTER) / CAPITAL POOL <span style="color:red">*</span></label>
									<select id="bankSourceSelect" class="form-control">
										<option value="BANK_CAPITAL">Bank Authorized Share Capital</option>
									</select>
								</div>
								<div class="col-md-4">
									<label>BANK / SOURCE NAME</label>
									<input type="text" id="bankSourceName" class="form-control" value="Bank Authorized Share Capital" />
								</div>
								<div class="col-md-4">
									<label>BANK A/C &amp; BALANCE / AVAILABLE SHARES</label>
									<input type="text" id="bankSourceAvailable" class="form-control" readonly="readonly" value="Authorized Pool" />
								</div>
							</div>

							<div id="customerSourcePanel" class="row" style="display:none;">
								<div class="col-md-4">
									<label>FROM CUSTOMER (SELLER) <span style="color:red">*</span></label>
									<select id="fromCustomerSelect" class="form-control select2" style="width:100%;">
										<option value="">-- Select Seller Customer --</option>
									</select>
								</div>
								<div class="col-md-2">
									<label>SELLER ID / NO.</label>
									<input type="text" id="fromMemberNo" class="form-control" placeholder="Seller Code" />
								</div>
								<div class="col-md-2">
									<label>SELLER SHARES</label>
									<input type="text" id="fromPrevShares" class="form-control" readonly="readonly" value="0" />
								</div>
								<div class="col-md-2">
									<label>SELLER AMOUNT (RS.)</label>
									<input type="text" id="fromPrevAmount" class="form-control" readonly="readonly" value="0.00" />
								</div>
								<div class="col-md-2">
									<label>REMAINING AFTER</label>
									<input type="text" id="fromRemainingShares" class="form-control" readonly="readonly" value="0" />
								</div>
							</div>
							<br>

							<!-- Destination Customer Row 1 -->
							<div class="row">
								<div class="col-md-4">
									<label>BRANCH <span style="color:red">*</span></label>
									<select name="branchName" id="branchName" class="form-control">
										<option value="">-- Select Branch --</option>
									</select>
								</div>
								<div class="col-md-4">
									<label>TO CUSTOMER (SEARCH BY ID / NAME) <span style="color:red">*</span></label>
									<select name="clientNo" id="clientNo" class="form-control select2" style="width:100%;">
										<option value="">-- Select Destination Customer --</option>
									</select>
								</div>
								<div class="col-md-4">
									<label>TO CUSTOMER NAME <span style="color:red">*</span></label>
									<input style="text-transform: uppercase;" type="text" id="memberName" name="memberName" class="form-control" placeholder="Customer Name" />
								</div>
							</div>
							<br>

							<!-- Destination Customer Row 2 -->
							<div class="row">
								<div class="col-md-3">
									<label>TO CUSTOMER NO / ID <span style="color:red">*</span></label>
									<input type="text" id="memberNoInput" name="memberNo" class="form-control" placeholder="Customer ID / No" />
								</div>
								<div class="col-md-3">
									<label>MEMBERSHIP DATE</label>
									<input type="date" id="doj" name="doj" class="form-control" />
								</div>
								<div class="col-md-3">
									<label>PREVIOUS NO OF SHARE</label>
									<input type="text" id="previousShareNo" class="form-control" value="0" readonly="readonly" />
								</div>
								<div class="col-md-3">
									<label>PREVIOUS SHARE BALANCE (RS.)</label>
									<input type="text" id="previousBalance" class="form-control" value="0.00" readonly="readonly" />
								</div>
							</div>
							<br>

							<!-- Calculation Row 3 -->
							<div class="row">
								<div class="col-md-3">
									<label>VOUCHER NO.</label>
									<input type="text" id="voucherNo" class="form-control" placeholder="Auto Voucher No." />
								</div>
								<div class="col-md-3">
									<label>FACE VALUE (RS./SHARE) <span style="color:red">*</span></label>
									<input type="number" step="0.01" id="faceValue" value="10.00" class="form-control share-calc" />
								</div>
								<div class="col-md-3">
									<label>NO. OF SHARE TO TRANSFER <span style="color:red">*</span></label>
									<input type="number" step="1" min="1" id="noOfShare" name="noOfShare" class="form-control share-calc" placeholder="Enter Share Quantity" />
								</div>
								<div class="col-md-3">
									<label>TRANSFER AMOUNT (RS.) <span style="color:red">*</span></label>
									<input type="text" id="transferAmount" class="form-control" value="0.00" readonly="readonly" />
								</div>
							</div>
							<br>

							<!-- Serial / Updated Totals Row 4 -->
							<div class="row">
								<div class="col-md-3">
									<label>SHARE SERIAL NO. <span style="color:red">*</span></label>
									<input type="text" id="shareSerialNo" class="form-control" placeholder="e.g. 1 - 10" />
								</div>
								<div class="col-md-3">
									<label>CERTIFICATE NO.</label>
									<input type="text" id="certificateNoTo" class="form-control" placeholder="e.g. SH-0001" />
								</div>
								<div class="col-md-3">
									<label>NEW TOTAL SHARES (TO)</label>
									<input type="text" id="newTotalShares" class="form-control" value="0" readonly="readonly" />
								</div>
								<div class="col-md-3">
									<label>NEW SHARE BALANCE (RS.)</label>
									<input type="text" id="sharebalance" class="form-control" value="0.00" readonly="readonly" />
								</div>
							</div>
							<br>

							<!-- Customer Photo Preview -->
							<div class="row">
								<div class="col-md-6">
									<label>CUSTOMER PHOTO</label><br>
									<img id="preview" class="img-thumbnail" src="dist/img/avatar5.png" alt="Customer Photo" style="width: 110px; height: 110px; object-fit: cover;">
								</div>
							</div>
						</div>

						<div class="box-footer">
							<button type="button" id="btnResetTransfer" class="btn btn-warning">RESET</button>
							<button type="button" id="btnNextStep" class="btn btn-success pull-right">NEXT: PAYMENT DETAILS &rarr;</button>
						</div>
					</div>

					<!-- STEP 2: PAYMENT & SETTLEMENT DETAILS -->
					<div id="paymentDetailsSection" class="form-container" style="display: none;">
						<div class="box-header with-border">
							<h3 class="box-title"><b>2. PAYMENT &amp; SETTLEMENT DETAILS</b></h3>
						</div>

						<div class="box-body">
							<div class="row" style="margin-top: 10px;">
								<div class="col-md-3">
									<label>TRANSFER DATE <span style="color:red">*</span></label>
									<input type="date" id="transferDate" name="transferDate" class="form-control" />
								</div>
								<div class="col-md-3">
									<label>PAYMENT MODE <span style="color:red">*</span></label>
									<select id="paymode" name="paymode" class="form-control">
										<option value="Cash">CASH</option>
										<option value="Cheque">CHEQUE</option>
										<option value="Online">ONLINE</option>
										<option value="NEFT">NEFT</option>
										<option value="RTGS">RTGS</option>
										<option value="UPI">UPI</option>
										<option value="SBAccount">SB ACCOUNT (DEBIT A/C)</option>
										<option value="Transfer">BOOK TRANSFER</option>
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
									<input type="text" id="sbAccountNo" class="form-control" placeholder="Enter / Pick SB Account No." />
									<small id="sbBalanceHint" class="text-info"></small>
								</div>
							</div>
							<br>

							<div class="row">
								<div class="col-md-12">
									<label>REMARKS / NARRATION</label>
									<textarea id="remarks" name="remarks" rows="2" class="form-control" placeholder="Enter share transfer remarks or cheque/UTR details"></textarea>
								</div>
							</div>
						</div>

						<div class="box-footer">
							<button type="button" id="btnPrevStep" class="btn btn-default">&larr; PREVIOUS</button>
							<button type="button" id="btnCancelEdit" class="btn btn-warning pull-right" style="display:none;margin-left:8px;">CANCEL EDIT</button>
							<button type="button" id="btnSave" class="btn btn-success pull-right">SAVE TRANSFER</button>
						</div>
					</div>

					<!-- SEARCHABLE SHARE TRANSFER REGISTER -->
					<div class="form-container" style="margin-top: 16px;">
						<div class="box-header with-border">
							<h3 class="box-title"><b>SHARE TRANSFER REGISTER</b></h3>
						</div>
						<div class="box-body">
							<div class="row" style="margin-bottom: 12px;">
								<div class="col-md-2">
									<label>Transfer Type</label>
									<select id="filterTransferType" class="form-control">
										<option value="ALL">All Transfers</option>
										<option value="BANK_TO_CUSTOMER">Bank to Customer</option>
										<option value="CUSTOMER_TO_CUSTOMER">Customer to Customer</option>
									</select>
								</div>
								<div class="col-md-2">
									<label>Branch</label>
									<select id="filterBranch" class="form-control">
										<option value="ALL">All Branches</option>
									</select>
								</div>
								<div class="col-md-2">
									<label>From Date</label>
									<input type="date" id="filterFromDate" class="form-control" />
								</div>
								<div class="col-md-2">
									<label>To Date</label>
									<input type="date" id="filterToDate" class="form-control" />
								</div>
								<div class="col-md-2">
									<label>Search</label>
									<input type="text" id="filterSearch" class="form-control" placeholder="Voucher / Member / Cert" />
								</div>
								<div class="col-md-2" style="padding-top:25px;">
									<button type="button" id="btnFilterTransfers" class="btn btn-success btn-sm"><i class="fa fa-search"></i> Search</button>
									<button type="button" id="btnClearFilters" class="btn btn-default btn-sm">Clear</button>
								</div>
							</div>

							<div class="row" style="background:#eef8f8;padding:10px;border-radius:6px;border:1px solid #cce6e6;margin:0 0 14px 0;">
								<div class="col-md-3"><strong>Total Transfers:</strong> <span id="sumTransfers" class="text-primary">0</span></div>
								<div class="col-md-3"><strong>Bank &rarr; Customer:</strong> <span id="sumBankToCust" class="text-info">0</span></div>
								<div class="col-md-3"><strong>Customer &rarr; Customer:</strong> <span id="sumCustToCust" class="text-warning">0</span></div>
								<div class="col-md-3"><strong>Total Shares / Value:</strong> <span id="sumTotalSharesAmt" class="text-success">0 (Rs. 0.00)</span></div>
							</div>

							<div style="overflow: auto !important;">
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" style="width: 100%; border-collapse: collapse;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th>Sr No</th>
											<th>Voucher / Date</th>
											<th>Type</th>
											<th>From (Source)</th>
											<th>To (Customer)</th>
											<th>Branch</th>
											<th>Shares</th>
											<th>Amount (Rs.)</th>
											<th>Serial / Cert No</th>
											<th>Pay Mode</th>
											<th>Action</th>
										</tr>
									</thead>
									<tbody id="shareTableBody"></tbody>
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
	<script src="${pageContext.request.contextPath}/js/manage_share/transferShare.js"></script>
</body>
</html>
