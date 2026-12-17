<%@ page import="java.util.List"%>
<%@ page import="com.society.application.model.Member"%>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="https://code.jquery.com/jquery-3.6.4.min.js"></script>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true" onload="">
	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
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
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Accounting</li>
				</ol>
			</section>
			<form method="" action="" id="form1" modelAttribute="NewAccount"
				enctype="multipart/form-data">
				<section class="content">
					<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>
					<div class="row">
						<div class="col-md-12">
							<div class="box box-success form-container">
								<div class="box-header ">
									<h3 class="box-title">Instrument Details</h3>
								</div>
								<div class="box-body">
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
									<div class="clearfix"></div>

									<div class="col-md-3" style="margin-top: 15px;">
										<label for="bankGLHead">Voucher No.<strong
											style="color: Red">*</strong>
										</label> <input name="voucherNo" type="text" id="voucherNo"
											value="${VoucherNo}" class="form-control"
											Placeholder="Enter Voucher No. " readonly="readonly" />
									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="txtJointMemberName" class="col-sm-4 control-label">Date
										</label> <input name="entryDate" type="text" id="entryDate"
											value="${EntryDate}" class="form-control" readonly="readonly" />
									</div>

									<div class="col-md-3"style="margin-top: 15px;">
										<label>Scroll </label> <select name="scroll" id="scroll"
											class="form-control select2" style="width: 100%;">
											<option selected="selected" value="">Select</option>
										</select> <span
											id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
											Scroll</span>

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<h5 style="font-weight: bold; margin-left: 15px;">Account
											Info</h5>
										<label> <input type="radio" name="typeCashBank"
											id="typeCash" value="Cash" style="margin-left: 15px;">
											Cash
										</label> <label> <input type="radio" name="typeCashBank"
											id="typeBank" value="Bank" style="margin-left: 15px; ">
											Bank
										</label>
									</div>
									<div class="col-md-3"style="margin-top: 15px;">

										<label>Select Bank/Cash <strong style="color: Red">*</strong>
										</label> <select class="selectCashBank" name="selectBank"
											onchange="getBalanceByBranchName();" id="selectBank"
											class="form-control select2" style="width: 100%; height: 30px;">
											<option selected="selected" value=""></option>
										</select> <span
											id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
											Bank/Cash </span>

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="bankGLHead">Unique Id <strong
											style="color: Red"></strong>
										</label> <input name="uniqueId" type="text" id="uniqueIdD"
											readonly="readonly" class="form-control"
											Placeholder="Enter Unique Id" />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="balance">Balance </label> <input
											name="balanceDebit" type="text" id="balanceDebit"
											readonly="readonly" class="form-control"
											Placeholder="Enter Balance" />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label>Narration</label>

										<textarea name="narration" rows="2" cols="20" id="narration"
											class="form-control" Placeholder="Enter Narration">
                                        </textarea>

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="txtRelativeName">Branch Code <strong
											style="color: Red">*</strong>
										</label> <input name="branchCode" type="text" id="branchCode"
											value="1" readonly="readonly" class="form-control"
											Placeholder="Enter Branch Code" />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label>Select Branch<strong style="color: Red">*</strong>
										</label> <input name="branch" type="text" id="branch" value="H.O."
											readonly="readonly" class="form-control"
											Placeholder="Enter Branch" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
											Branch</span>

									</div>


									<div class="col-md-3"style="margin-top: 15px;">
										<label for="bankGLHead">G.L.Head.No. <strong
											style="color: Red">*</strong>
										</label> <input name="glHeadNo" type="text" id="glHeadNo"
											class="form-control" Placeholder="Enter G.L.Head No." />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="bankGLHead">Unique Id <strong
											style="color: Red"></strong>
										</label> <input name="uniqueId" type="text" id="uniqueId"
											readonly="readonly" class="form-control"
											Placeholder="Enter Unique Id" />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="txtJointMemberName">Select G.L.Head</label> <input
											name="glHeadName" type="text" id="glHeadName"
											class="form-control" Placeholder="Enter Select G.L.Head" />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="txtJointMemberName">Account No. </label> <input
											name="accountNo" type="text" id="accountNo"
											class="form-control" Placeholder="Enter Account No." />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label>Account Holder<strong style="color: Red">*</strong>
										</label> <input name="selectAccountHolder" type="text"
											id="selectAccountHolder" class="form-control"
											Placeholder="Enter Account Holder" /> <span
											id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
											style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
											Account Holder</span>

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="balance">Balance </label> <input name="balance"
											type="text" value="" id="balance" class="form-control"
											Placeholder="Enter Balance" />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<label for="balance">Transaction Amount(Rs.) <strong
											style="color: Red">*</strong>
										</label> <input name="transactionAmount" type="text" value=""
											id="transactionAmount" class="form-control"
											Placeholder="Enter Transaction Amount" />

									</div>
									<div class="col-md-3"style="margin-top: 15px;">
										<h5 style="font-weight: bold; margin-left: 15px;">Transaction</h5>
										<label> <input type="radio" name="transactionType"
											id="transactionTypeCredit" value="credit" checked="checked"
											style="margin-left: 15px;">Credit
										</label> <label> <input type="radio" name="transactionType"
											id="transactionTypeDebit" value="debit" style="margin-left: 15px;">
											Debit
										</label>
									</div>
									<div class="row col-md-12">
										<!-- <input type="submit" name="btnSave" value="Credit"
												id="btnSave" class="btn btn-success pull-right margin-r-5" /> -->
										<input type="button" name="btnSave" value="Save" id="btnSave"
											class="btn btn-success pull-right margin-r-5" /> <input
											type="button" name="resetBtn" value="Reset" id="resetBtn"
											class="btn btn-success pull-right margin-r-5" />
									</div>
								</div>
							</div>
						</div>
					</div>


					<div class="col-md-12">
						<div class="box box-success form-container "
							style=" overflow: auto !important;">
							<div class="box-header ">
								<div class="box-tools pull-right"></div>
							</div>
							<div class="box-body">
								<div class="clearfix margin-bottom-10"></div>
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" id="ContentPlaceHolder1_gdvData"
									style="width: 100%; border-collapse: collapse;"
									id="shareCertificate">
									<caption></caption>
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
									<tbody id="chequeTableBody">

									</tbody>
								</table>
							</div>
						</div>
					</div>
				</section>
			</form>

		</div>

	</div>
	<!-- /.content-wrapper -->
	<div class="control-sidebar-bg"></div>

	<!-- AdminLTE for demo purposes -->
	<script src="dist/js/demo.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="dist/js/manage_accounts/accountsCommon.js"></script>
	<script src="dist/js/manage_accounts/chequeClearing.js"></script>
</body>
</html>