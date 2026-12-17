<%@ page import="java.util.List" %>
	<%@ page import="com.society.application.model.Member" %>
		<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
		<jsp:include page="../header.jsp" />

		<body class="skin-blue sidebar-mini"
			style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);" cz-shortcut-listen="true">
			<div
				style="height: auto; min-height: 100%;  background: url(dist/img/back.jpg);">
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
						<h1 id="ContentPlaceHolder1_IdHeader">Receipt</h1>
						<ol class="breadcrumb">
							<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
							<li><a href="#">Dashboard</a></li>
							<li class="active">Accounting</li>
						</ol>
					</section>
					<section class="content">
						<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>
						<div class="row">
							<div class="col-md-12">
								<div class="box box-success">
									<div class="box-header with-border">
										<h3 class="box-title">Receipt</h3>
									</div>
									<form id="form1" modelAttribute="receiptModule" enctype="multipart/form-data">
										<div class="box-body">
											<div class="col-md-6">
												<div class="form-group row">
													<label for="bankGLHead" class="col-sm-4 control-label">Voucher
														No.<strong style="color: Red">*</strong>
													</label>
													<div class="col-sm-8">
														<input name="voucherNo" type="text" id="voucherNo"
															value="${VoucherNo}" class="form-control"
															Placeholder="Enter Voucher No. " readonly="readonly" />
													</div>

													<label for="txtJointMemberName" class="col-sm-4 control-label">Date
													</label>
													<div class="col-sm-8">
														<input name="entryDate" type="text" id="entryDate"
															value="${EntryDate}" class="form-control"
															readonly="readonly" />
													</div>
												</div>
												<div class="form-group row">
													<label class="col-sm-4 control-label">Scroll </label>
													<div class="col-sm-8">
														<select name="scroll" id="scroll" class="form-control select2"
															style="width: 100%;">

														</select> <span
															id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
															style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
															Scroll</span>
													</div>
												</div>
												<label> <input type="radio" name="typeCashBank" id="typeCash"
														value="Cash" style="margin-left: 15px;">
													Cash
												</label> <label> <input type="radio" name="typeCashBank"
														id="typeBank" value="Bank" checked="checked" style="margin-left: 15px; ">
													Bank
												</label>
												<div class="form-group row">
													<label class="col-sm-4 control-label">Select
														Bank/Cash <strong style="color: Red">*</strong>
													</label>
													<div class="col-sm-8">
														<select onchange="getTheValueInFields()" class="selectCashBank"
															name="debitBank" id="debitBank" class="form-control select2"
															style="width: 100%;">
															<option selected="selected" value=""></option>
														</select>

														<span
															id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
															style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
															Bank/Cash </span>
													</div>
												</div>


												<div class="form-group row">
													<label for="bankGLHead" class="col-sm-4 control-label">G.L.Head.No.
														<strong style="color: red;">*</strong>
													</label>
													<div class="col-sm-8">
														<input name="glHeadNodebit" type="text" id="glHeadNodebit"
															readonly="readonly" class="form-control"
															Placeholder="Enter G.L.Head No." />
													</div>
													<div>
														<input name="accountNoBank" type="hidden" id="accountNoBank"
															readonly="readonly" class="form-control"
															Placeholder="Enter G.L.Head No." />
													</div>
												</div>
												<div class="form-group row">
													<label for="bankGLHead" class="col-sm-4 control-label">Balance
														(Debit)</label>
													<div class="col-sm-8">
														<input name="debitBalance" type="text" id="debitBalance"
															class="form-control" Placeholder="Enter Balance" />
													</div>
												</div>
												<div class="form-group row">
													<label for="bankGLHead" class="col-sm-4 control-label">Details
													</label>
													<div class="col-sm-8">
														<input name="details" type="text" id="details"
															class="form-control" Placeholder="Enter Details" />
													</div>

													<div class="col-sm-8">
														<input name="uniqueID" type="text" id="uniqueID" style="display: none;"
															class="form-control" Placeholder="Enter Details" />

														<input name="scrollNO" type="text" id="scrollNO" style="display: none;"
															class="form-control" />
														<input name="glnoTransactionID" type="text" style="display: none;"
															id="glnoTransactionID" class="form-control" />
													</div>
												</div>
												<h5 style="font-weight: bold; margin-left: 15px; color: #0000FF">
													Calculate
													Charges</h5>
												<h5 style="font-weight: bold; margin-left: 15px;">Account
													to be credited</h5>
												<div class="form-group row">
													<label for="txtRelativeName" class="col-sm-4 control-label">Branch
														Code <strong style="color: Red">*</strong>
													</label>
													<div class="col-sm-8">
														<input name="branchCode" type="text" id="branchCode" value="1"
															class="form-control" Placeholder="Enter Branch Code" />
													</div>
												</div>
												<div class="form-group row">
													<label class="col-sm-4 control-label">Select Branch<strong
															style="color: Red">*</strong>
													</label>
													<div class="col-sm-8">
														<select name="creditBank" id="creditBank"
															class="form-control select2" style="width: 100%;">
															<option value="H.O" selected>H.O</option>

														</select> <span
															id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
															style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
															Branch</span>
													</div>
												</div>
												<div class="form-group row">
													<label for="bankGLHead" class="col-sm-4 control-label">G.L.Head.No.
														<strong style="color: red;">*</strong>
													</label>
													<div class="col-sm-8">
														<input name="glHeadNo" type="text" id="glHeadNo"
															onchange="getTheValueInFields2()" class="form-control"
															Placeholder="Enter G.L.Head No." />

														<input name="denominationCash" type="text" id="denominationCash" style="display: none;"
															class="form-control" Placeholder="Enter G.L.Head No." />
													</div>
												</div>
											</div>
											<div class="col-md-6">
												<div class="form-group row">
													<label for="txtJointMemberName"
														class="col-sm-4 control-label">Select G.L.Head</label>
													<div class="col-sm-8">
														<input name="selectGlHead" type="text" id="selectGlHead"
															readonly="readonly" class="form-control"
															Placeholder="Enter Select G.L.Head" />
													</div>
												</div>
												<div class="form-group row">
													<label for="accountNo"
														class="col-sm-4 control-label">Account No.<strong
															style="color: Red">*</strong>
													</label>
													<div class="col-sm-8">
														<input onchange="setthroughAccountNo();" name="accountNo"
															type="text" id="accountNo"
															class="form-control" Placeholder="Enter or Select Account No." />
													</div>
												</div>
												<div class="form-group row">
													<label for="searchAccountHolder"
														class="col-sm-4 control-label">Search Account Holder<strong
															style="color: Red">*</strong>
													</label>
													<div class="col-sm-8">
														<input name="searchAccountHolder" type="text"
															id="searchAccountHolder"
															class="form-control" Placeholder="Enter Account Holder" />
													</div>
												</div>
												<div class="form-group row">
													<label class="col-sm-4 control-label">Select Account
														Holder<strong style="color: Red">*</strong>
													</label>
													<div class="col-sm-8">
														<!-- <select name="selectAccountHolder" id="selectAccountHolder"
													class="form-control select2" style="width: 100%;" readonly="readonly">
													<option selected="selected" value=""></option>
												</select> -->
														<input name="selectAccountHolder" type="text"
															id="selectAccountHolder" readonly="readonly"
															class="form-control" Placeholder="Enter Account Holder" />
														<span
															id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
															style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
															Account Holder</span>
													</div>
												</div>
												<div class="form-group row">
													<label for="balance" class="col-sm-4 control-label">Balance (Credit)
													</label>
													<div class="col-sm-8">
														<input name="balance" type="text" value="" id="balance"
															readonly="readonly" class="form-control"
															Placeholder="Enter Balance" />
													</div>
												</div>
												<div class="form-group row">
													<label for="balance" class="col-sm-4 control-label">Unclear
														Balance </label>
													<div class="col-sm-8">
														<input name="unclearBalance" type="text" value=""
															id="unclearBalance" class="form-control" readonly="readonly"
															Placeholder="Enter Unclear Balance" />
													</div>
												</div>
												<div class="form-group row">
													<label for="balance" class="col-sm-4 control-label">Transaction
														Amount(Rs.) </label>
													<div class="col-sm-8">
														<input onchange="setTheintrumentDetails()" name="amount"
															type="text" value="" id="amount" class="form-control"
															Placeholder="Enter Transaction Amount" />
													</div>
												</div>
												<h5 style="font-weight: bold; margin-left: 15px;">Transaction</h5>
												<label> <input type="radio" name="transactionType" id="transactionTypeDebit"
														value="debit" style="margin-left: 15px;">
													Debit
												</label> <label> <input type="radio" name="transactionType"
														id="transactionTypeCredit" value="credit" style="margin-left: 15px;"
														checked="checked">
													<label for="transactionTypeCredit">Credit</label>
													<!-- <div class="row col-md-12">
											<input type="submit" name="btnSave" value="Credit"
												id="btnSave" class="btn btn-success pull-right margin-r-5" />
											<input type="submit" name="btnSave" value="Delete"
												id="btnDelete" class="btn btn-success pull-right margin-r-5" />
										</div> -->
											</div>
										</div>
								</div>
							</div>
							<div class="col-md-12">
								<div class="box box-success">
									<div class="box-header with-border">
										<h3 class="box-title">Instrument Details</h3>
									</div>
									<div class="box-body">
										<div class="col-md-6">
											<div class="form-group row">
												<label class="col-sm-4 control-label">Select
													Instrument Type</label>
												<div class="col-sm-8">
													<select name="instrumentType" id="instrumentType"
														class="form-control select2" style="width: 100%;">
														<option value="Cheque">Cheque</option>
													</select>
												</div>
											</div>
											<div class="form-group row">
												<label for="bankGLHead" class="col-sm-4 control-label">Instrument
													Amount (Rs.)</label>
												<div class="col-sm-8">
													<input name="instrumentAmount" type="text" id="instrumentAmount"
														class="form-control" Placeholder="Enter Instrument Amount"
														readonly="readonly" />
												</div>
											</div>
											<div class="form-group row">
												<label for="bankGLHead" class="col-sm-4 control-label">Amount
													In Words </label>
												<div class="col-sm-8">
													<input name="amountInWords" type="text" id="amountInWords"
														class="form-control" Placeholder="Enter Amount In Words"
														readonly="readonly" />
												</div>
											</div>
											<div class="form-group row">
												<label for="instrumentDate" class="col-sm-4 control-label">Instrument
													Date <strong style="color: Red">*</strong>
												</label>
												<div class="col-sm-8">
													<input name="instrumentDate" type="date" id="instrumentDate"
														class="form-control" />
												</div>
											</div>
											<div class="form-group row">
												<label class="col-sm-4 control-label">Instrument No.<strong
														style="color: Red">*</strong>
												</label>
												<div class="col-sm-8">
													<input name="instrumentNo" id="instrumentNo"
														class="form-control select2" style="width: 100%;"
														placeholder="Enter Instrument No.">
												</div>
											</div>
										</div>
										<div class="col-md-6">
											<div class="form-group row">
												<label for="bankGLHead" class="col-sm-4 control-label">In
													Favour Of <strong style="color: red;">*</strong>
												</label>
												<div class="col-sm-8">
													<input name="inFavourOf" type="text" id="inFavourOf"
														class="form-control" Placeholder="Enter In Favour Of"
														readonly="readonly" />
												</div>
											</div>
											<div class="form-group row">
												<label class="col-sm-4 control-label">Select Bank Name<strong
														style="color: Red">*</strong>
												</label>
												<div class="col-sm-8">


													<input name="bankName" type="text" value="" id="bankName"
														class="form-control" Placeholder="Enter Bank Name" />
												</div>
											</div>
											<div class="form-group row">
												<label for="balance" class="col-sm-4 control-label">Bank
													Branch </label>
												<div class="col-sm-8">
													<input name="bankBranch" type="text" value="" id="bankBranch"
														class="form-control" Placeholder="Enter Bank Branch" />
												</div>
											</div>
											<div class="form-group row">
												<label for="balance" class="col-sm-4 control-label">Drawn
													On Bank </label>
												<div class="col-sm-8">
													<input name="drawnOnBank" type="text" id="drawnOnBank"
														class="form-control" Placeholder="Enter Drawn On Bank" />
												</div>
											</div>
											<div class="form-group row">
												<label for="balance" class="col-sm-4 control-label">Drawn
													On Branch </label>
												<div class="col-sm-8">
													<input name="drawnOnBranch" type="text" id="drawnOnBranch"
														class="form-control" Placeholder="Enter Drawn On Bank" />
												</div>
											</div>
											<div class="row col-md-12">
												<input type="button" name="btnSave" id="btnSave" value="Credit"
													class="btn btn-success pull-right margin-r-5" />
												<!-- <input type="submit" name="btnSave" value="Delete"
												id="btnDelete" class="btn btn-success pull-right margin-r-5" /> -->
												<input type="reset" name="btnReset" value="Reset" id="btnReset"
													class="btn btn-success pull-right margin-r-5" />
											</div>
										</div>
									</div>
								</div>
							</div>
					</section>
					</form>
					<div class="col-md-12">
						<div class="box box-success" style="box-shadow: none; overflow: auto !important;">
							<div class="box-header with-border">
								<div class="box-tools pull-right"></div>
							</div>
							<div class="box-body">
								<div class="clearfix margin-bottom-10"></div>
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered" border="1"
									id="ContentPlaceHolder1_gdvData" style="width: 100%; border-collapse: collapse;"
									id="shareCertificate">
									<caption></caption>
									<tr style="color: White; background-color: #008385;">
										<th scope="col">Sr No.</th>
										<th scope="col">Voucher No</th>
										<th scope="col">G L Head</th>
										<th scope="col">Account No</th>
										<th scope="col">Account Holder</th>
										<th scope="col">Updated Balance</th>
										<th scope="col">Amount / Mode</th>
										<th scope="col">Status</th>
										<th scope="col">Delete</th>
									</tr>
									<tbody id="tboady">

									</tbody>
								</table>
							</div>
						</div>
					</div>
					<div class="box-body">
						<div class="clearfix margin-bottom-10"></div>
					</div>
				</div>
				<!-- </section>
			</form> -->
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
			<script src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>
			<!-- bootstrap datepicker -->
			<script src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>
			<!-- bootstrap color picker -->
			<script src="bower_components/bootstrap-colorpicker/dist/js/bootstrap-colorpicker.min.js"></script>
			<!-- bootstrap time picker -->
			<script src="plugins/timepicker/bootstrap-timepicker.min.js"></script>
			<!-- SlimScroll -->
			<script src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
			<!-- iCheck 1.0.1 -->
			<script src="plugins/iCheck/icheck.min.js"></script>
			<!-- FastClick -->
			<script src="bower_components/fastclick/lib/fastclick.js"></script>
			<!-- AdminLTE App -->
			<script src="dist/js/adminlte.min.js"></script>
			<!-- AdminLTE for demo purposes -->
			<script src="dist/js/demo.js"></script>
			<!-- Select2 -->
			<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="dist/js/manage_accounts/accountsCommon.js"></script>
	<script src="dist/js/manage_accounts/incomingReceipt.js"></script>
</body>
</html>
