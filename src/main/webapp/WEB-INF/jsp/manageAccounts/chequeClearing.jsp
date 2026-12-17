<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<div style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
		<!-- Header Start-->
		<jsp:include page="../menu.jsp" />
		<jsp:include page="../asideMenu.jsp" />
		<!-- Aside Menu end -->

		<!-- Content Wrapper. Contains page content -->
		<div class="content-wrapper" style="min-height: 1105.75px;">
			<section class="content-header">
				<h1 id="ContentPlaceHolder1_IdHeader">
					<b>MANAGE ACCOUNT</b>
				</h1>
				<h5 style="margin-left: 18px;">CHEQUE CLEARING PROCESSING</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Accounts</a></li>
					<li class="active">Cheque Clearing</li>
				</ol>
			</section>

			<section class="content">
				<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<div class="row">
					<div class="col-md-12">
						<div class="box box-success form-container">
							<div class="box-header">
								<h3 class="box-title">Instrument &amp; Cheque Clearing Details</h3>
							</div>
							<div class="box-body">
								<form id="form1" onsubmit="return false;">
									<div class="row">
										<div class="col-md-6" style="margin-top: 10px;">
											<label>Pending Uncleared Cheque Receipts (Quick Load)</label>
											<select id="pendingChequeSelect" class="form-control select2" style="width:100%;"></select>
										</div>
										<div class="col-md-3" style="margin-top: 10px;">
											<label>Cheque No.</label>
											<input name="chequeNo" type="text" id="chequeNo" class="form-control" placeholder="Enter Cheque No." />
										</div>
										<div class="col-md-3" style="margin-top: 10px;">
											<label>Clearing Status</label>
											<select id="chequeStatus" class="form-control">
												<option value="CLEARED">CLEARED</option>
												<option value="PENDING">PENDING</option>
												<option value="BOUNCED">BOUNCED</option>
											</select>
										</div>
									</div>

									<div class="row">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="voucherNo">Voucher No. <strong style="color: Red">*</strong></label>
											<input name="voucherNo" type="text" id="voucherNo" class="form-control" placeholder="Auto Voucher No." readonly="readonly" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="entryDate">Date</label>
											<input name="entryDate" type="text" id="entryDate" class="form-control" readonly="readonly" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="scroll">Scroll</label>
											<select name="scroll" id="scroll" class="form-control select2" style="width: 100%;">
												<option selected="selected" value="">Select</option>
											</select>
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label style="display:block;font-weight:bold;">Account Info</label>
											<label style="margin-right: 15px;">
												<input type="radio" name="typeCashBank" id="typeCash" value="Cash" /> Cash
											</label>
											<label>
												<input type="radio" name="typeCashBank" id="typeBank" value="Bank" checked="checked" /> Bank
											</label>
										</div>
									</div>

									<div class="row">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="selectBank">Select Bank/Cash <strong style="color: Red">*</strong></label>
											<select name="selectBank" onchange="getBalanceByBranchName();" id="selectBank"
												class="form-control select2 selectCashBank" style="width: 100%;">
												<option selected="selected" value="">-- Select Bank / Cash --</option>
											</select>
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="uniqueIdD">Bank / Source ID</label>
											<input name="uniqueId" type="text" id="uniqueIdD" readonly="readonly" class="form-control" placeholder="Auto Source ID" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="balanceDebit">Source Balance</label>
											<input name="balanceDebit" type="text" id="balanceDebit" readonly="readonly" class="form-control" placeholder="0.00" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="narration">Narration</label>
											<textarea name="narration" rows="1" cols="20" id="narration" class="form-control" placeholder="Enter Narration"></textarea>
										</div>
									</div>

									<div class="row">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="branchCode">Branch Code <strong style="color: Red">*</strong></label>
											<input name="branchCode" type="text" id="branchCode" value="1" readonly="readonly" class="form-control" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="branch">Select Branch <strong style="color: Red">*</strong></label>
											<input name="branch" type="text" id="branch" value="H.O." readonly="readonly" class="form-control" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="glHeadNo">G.L.Head.No. <strong style="color: Red">*</strong></label>
											<input name="glHeadNo" type="text" id="glHeadNo" class="form-control" placeholder="Enter G.L.Head No." />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="uniqueId">GL Unique Id</label>
											<input name="uniqueIdGl" type="text" id="uniqueId" readonly="readonly" class="form-control" placeholder="Auto GL ID" />
										</div>
									</div>

									<div class="row">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="glHeadName">Select G.L.Head</label>
											<input name="glHeadName" type="text" id="glHeadName" class="form-control" placeholder="G.L. Head Name" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="accountNo">Account No.</label>
											<input name="accountNo" type="text" id="accountNo" class="form-control" placeholder="Enter or Pick Account No." />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="selectAccountHolder">Account Holder <strong style="color: Red">*</strong></label>
											<input name="selectAccountHolder" type="text" id="selectAccountHolder" class="form-control" placeholder="Enter Account Holder" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="balance">Account Balance</label>
											<input name="balance" type="text" id="balance" class="form-control" readonly="readonly" placeholder="0.00" />
										</div>
									</div>

									<div class="row">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="transactionAmount">Transaction Amount (Rs.) <strong style="color: Red">*</strong></label>
											<input name="transactionAmount" type="number" step="0.01" id="transactionAmount" class="form-control" placeholder="Enter Transaction Amount" />
										</div>
										<div class="col-md-3" style="margin-top: 15px;">
											<label style="display:block;font-weight:bold;">Transaction Type</label>
											<label style="margin-right: 15px;">
												<input type="radio" name="transactionType" id="transactionTypeCredit" value="credit" checked="checked" /> Credit
											</label>
											<label>
												<input type="radio" name="transactionType" id="transactionTypeDebit" value="debit" /> Debit
											</label>
										</div>
										<div class="col-md-6" style="margin-top: 35px;">
											<input type="button" name="btnSave" value="Save" id="btnSave" class="btn btn-success pull-right margin-r-5" />
											<input type="button" name="resetBtn" value="Reset" id="resetBtn" class="btn btn-warning pull-right margin-r-5" />
										</div>
									</div>
								</form>
							</div>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-12">
						<div class="box box-success form-container" style="overflow: auto !important;">
							<div class="box-header">
								<h3 class="box-title">Cheque Clearing Register</h3>
							</div>
							<div class="box-body">
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" id="ContentPlaceHolder1_gdvData"
									style="width: 100%; border-collapse: collapse;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th scope="col">Sr No.</th>
											<th scope="col">Voucher / Cheque</th>
											<th scope="col">G L Head</th>
											<th scope="col">Account No</th>
											<th scope="col">Account Holder</th>
											<th scope="col">Updated Balance</th>
											<th scope="col">Transaction Amount(Rs.)</th>
											<th scope="col">Status</th>
											<th scope="col">Actions</th>
										</tr>
									</thead>
									<tbody id="chequeTableBody"></tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</section>
		</div>
	</div>
	<div class="control-sidebar-bg"></div>

	<script src="bower_components/jquery/dist/jquery.min.js"></script>
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	<script src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<script src="dist/js/adminlte.min.js"></script>
	<script src="dist/js/demo.js"></script>
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="dist/js/manage_accounts/accountsCommon.js"></script>
	<script src="dist/js/manage_accounts/chequeClearing.js"></script>
</body>
</html>
