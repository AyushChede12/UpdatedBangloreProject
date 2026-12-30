<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<jsp:include page="../header.jsp" />

<body class="skin-blue sidebar-mini" style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true" onload="">
	<div style="height: auto; min-height: 100%;  background: url(dist/img/back.jpg);">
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
				<h5 style="margin-left: 18px;">OUTGOING PAYMENT</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Accounting</li>
				</ol>
			</section>

			<%-- <form id="form1">
				<section class="content">
				
					<div class="row">
						<div class="col-md-12">
							<div class="form-container">
								<div class="box-header">
									<h3 class="box-title">Instrument Details</h3>
								</div>
								
								<div class="box-body form-horizontal">
									<div class="col-md-6">
										<div class="form-group row">
											<label for="bankGLHead" class="col-sm-4 control-label">Voucher
												No.</label>

											<div class="col-sm-8">
												<input name="voucherNo" type="text" id="voucherNo" class="form-control"
													Placeholder="Enter Voucher No." value="${VoucherNo}" readonly />
											</div>
										</div>

										<label for="txtJointMemberName" class="col-sm-4 control-label">Date
										</label>
										<div class="col-sm-8">
											<input name="entryDate" type="text" id="entryDate" value="${EntryDate}"
												class="form-control" readonly="readonly" />
										</div>
										<label>
											<input type="radio" name="typeCashBank" id="typeCashBank" value="Cash"
												style="margin-left: 15px;"> Cash
										</label>
										<label>
											<input type="radio" name="typeCashBank" id="typeCashBank" value="Bank"
												style="margin-left: 15px;"> Bank
										</label>


										<div class="form-group row">
											<label class="col-sm-4 control-label">Select
												Bank/Cash <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select onchange="getTheValueInFields()" name="debitBank" id="debitBank"
													class="selectCashBank" class="form-control select2"
													style="width: 100%;">
													<option selected="selected" value=""></option>
												</select> <span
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

												<input name="cashuniqueId" type="text" id="cashuniqueId"
													class="form-control" Placeholder="cash unique Id" />
											</div>
										</div>



										<div class="form-group row">
											<label class="col-sm-4 control-label">Narration</label>
											<div class="col-sm-8">
												<textarea name="details" id="details" class="form-control"
													Placeholder="Enter Narration">
                                                </textarea>
											</div>
										</div>
										<h5 style="font-weight: bold;margin-left: 15px;">Account to be debited</h5>
										<div class="form-group row">
											<label for="txtRelativeName" class="col-sm-4 control-label">Branch Code
												<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="branchCode" type="text" id="branchCode" value="1"
													class="form-control" Placeholder="Enter Branch Code" />
											</div>
										</div>
										<div class="form-group row">
											<label class="col-sm-4 control-label">Select
												Branch<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="creditBank" id="creditBank" style="width: 100%;">
													<option selected="selected" value="H.o">H.O</option>
												</select> <span
													id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
													Branch</span>
											</div>
										</div>

										<div class="form-group row">
											<label for="bankGLHead" class="col-sm-4 control-label">G.L.Head.No.
											</label>

											<div class="col-sm-8">
												<input name="glHeadNo" type="text" id="glHeadNo" class="form-control"
													onchange="getTheValueInFields2()"
													Placeholder="Enter G.L.Head No." />
											</div>
										</div>


									</div>
									<div class="col-md-6">
										<div class="form-group row">
											<label for="txtJointMemberName" class="col-sm-4 control-label">Select
												G.L.Head</label>
											<div class="col-sm-8">
												<input name="selectGlHead" type="text" id="selectGlHead"
													class="form-control" Placeholder="Enter Select G.L.Head" />
											</div>
										</div>
										<div class="form-group row">
											<label for="txtJointMemberName" class="col-sm-4 control-label">Account
												No.<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input onchange="setthroughAccountNo();" name="accountNo" type="text"
													id="accountNo" class="form-control"
													Placeholder="Enter Account No." />
											</div>

										</div>
										<div class="form-group row">
											<label for="txtJointMemberName" class="col-sm-4 control-label">Search
												Account
												Holder<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="searchAccountHolder" type="text" id="searchAccountHolder"
													class="form-control" Placeholder="Enter Account Holder" />
											</div>

										</div>
										<div class="form-group row">
											<label class="col-sm-4 control-label">Select
												Account Holder<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<!-- <select name="selectAccountHolder" id="selectAccountHolder"
												class="form-control select2" style="width: 100%;">
												<option selected="selected" value=""></option>
											</select> <span id="ContentPlaceHolder1_RequiredFieldValidatorddlMemberCode"
												style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
												Account Holder</span> -->

												<input name="selectAccountHolder" type="text" id="selectAccountHolder"
													class="form-control" Placeholder="Enter Account Holder" />
											</div>
										</div>

										<div class="form-group row">
											<label for="balance" class="col-sm-4 control-label">Balance
											</label>
											<div class="col-sm-8">
												<input name="balance" type="text" value="" id="balance"
													class="form-control" Placeholder="Enter Balance" />
											</div>
										</div>

										<div class="form-group row">
											<label for="balance" class="col-sm-4 control-label">Unclear Balance
											</label>
											<div class="col-sm-8">
												<input name="unclearBalance" type="text" value="" id="unclearBalance"
													class="form-control" Placeholder="Enter Unclear Balance" />
											</div>
										</div>
										<div class="form-group row">
											<label for="balance" class="col-sm-4 control-label">Transaction Amount(Rs.)
											</label>
											<div class="col-sm-8">
												<input onchange="setTheintrumentDetails()" name="amount" type="text"
													value="" id="amount" class="form-control"
													Placeholder="Enter Transaction Amount" />


											</div>
										</div>
										<h5 style="font-weight: bold;margin-left: 15px;">Transaction</h5>
										<label>
											<input type="radio" name="transactionType" id="transactionType"
												value="debit" style="margin-left: 15px;" checked>
											Debit
										</label>
										<label>
											<input type="radio" name="transactionType" id="transactionType"
												value="credit" style="margin-left: 15px;" disabled>Credit
										</label>

										<!-- <div class="row col-md-12">
											<input type="submit" name="btnSave" value="Debit" id="btnSave"
												class="btn btn-success pull-right margin-r-5" />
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
											<label for="txtRelativeName" class="col-sm-4 control-label">Instrument
												Date <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="instrumentDate" type="text" id="instrumentDate"
													class="form-control" Placeholder="Enter Instrument Date"
													readonly="readonly" />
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
											<input type="button" name="btnSave" value="Debit" id="btnSave"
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






						<div class="col-md-2"></div>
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
										<th scope="col">Select</th>
										<th scope="col">Sr No.</th>
										<th scope="col">G L Head</th>
										<th scope="col">Account No</th>
										<th scope="col">Account Holder</th>
										<th scope="col">Balance</th>
										<th scope="col">Transaction Amount(Rs.)</th>
									</tr>
									<tbody id="">

									</tbody>
								</table>
							</div>
						</div>
						<div class="box-body">
							<div class="clearfix margin-bottom-10"></div>
						</div>
					</div>
				</section>
			</form> --%>
			
			
			<section class="content">
			
				<div class="row">
					<div class="col-md-12">
					<!-- Box 1 -->
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Search Box</h3>
							</div>
							
							<div class="box-body form-horizontal">
								<div class="row four-field-row">

									<div class="col-md-4">
										<label class="col-sm-4 control-label">Branch Name<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<select name="searchBranchName" id="searchBranchName"
												class="form-control select2" style="width: 100%;">
												<option value="ALL">All Branches</option>
											</select>
										</div>
									</div>

									<div class="col-md-4">

										<label for="searchFromDate" class="col-sm-4 control-label">Start Date<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<div class="input-group date">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="sDate" type="date" id="searchFromDate"
												class="form-control" style="text-transform: uppercase;" />
											</div>
										</div>
									</div>
									
									<div class="col-md-4">

										<label for="searchToDate" class="col-sm-4 control-label">End Date<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<div class="input-group date">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="eDate" type="date" id="searchToDate"
												class="form-control" style="text-transform: uppercase;" />
											</div>
										</div>
									</div>
								</div>
								
								<div class="clearfix margin-bottom-10"></div>
								<div class="text-center">
									<a id="ContentPlaceHolder1_btnSearch" class="btn btn-success">
									<span class="fa fa-search"></span> SEARCH</a>
								</div>
							</div>
						</div>
						
					
						<div id="accountsAlertBox" class="alert" style="display:none;margin:10px 0;"></div>
					<!-- Box 2 -->
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Entry Details</h3>
							</div>
							
							<div class="box-body form-horizontal">
							
								<div class="row four-field-row">

									<div class="col-md-3">
										<label class="col-sm-4 control-label">Branch Name<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<select name="selectBranchName" id="selectBranchName"
												class="form-control select2" style="width: 100%;">
												<option value="">-- Select Branch --</option>
											</select>
										</div>
									</div>

									
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Voucher ID<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<input name="voucherId" type="text" id="VoucherId"
											 class="form-control" Placeholder="Enter VoucherId" />
										</div>
									</div>
									
									<div class="col-md-3">
										<label for="entryDate" class="col-sm-4 control-label">Date To Entry<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<div class="input-group date">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="eDate" type="date" id="entryDate"
												class="form-control" style="text-transform: uppercase;" />
											</div>
										</div>
									</div>
									
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Credit Ledger(Source)<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<select name="selectCreditLedger" id="selectCreditLedger"
												class="form-control select2" style="width: 100%;">
												
													<option>Select Credit Ledger</option>
											</select>
										</div>
									</div>
								</div>
								
								<div class="row four-field-row">

									<div class="col-md-3">
										<label class="col-sm-4 control-label">Debit Ledger(Destination)<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<select name="selectDebitLedger" id="selectDebitLedger"
												class="form-control select2" style="width: 100%;">
												
													<option>Select Debit Ledger</option>
											</select>
										</div>
									</div>
									
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Transfer Mode<strong style="color: Red"> *</strong></label>
										<div class="col-sm-8">
											<select name="SelectTransferMode" id="SelectTransferMode"
												class="form-control select2" style="width: 100%;">
												
													<option>Select Transfer Mode</option>
											</select>
										</div>
									</div>

									<div class="col-md-3">
										<label class="col-sm-4 control-label">Transaction Amount<strong style="color: Red"> *</strong>
										</label>
										<div class="col-sm-8">
											<input name="transactionAmount" type="text" id="transactionAmount"
												 class="form-control" Placeholder="Enter Amount"/>
										</div>
									</div>
									
									<div class="col-md-3">
										<label class="col-sm-4 control-label">Remarks
										</label>
										<div class="col-sm-8">
											<input name="Remarks" id="Remarks" type="text" class="form-control" placeholder="Enter Remarks / Narration" />
										</div>
									</div>
								</div>
								
								
								<div class="clearfix margin-bottom-10"></div>
								<div class="text-center">
									<a href="javascript:void(0)" id="btnShowPayment" class="btn btn-success"> Show</a>
									<a href="javascript:void(0)" id="btnSavePayment" class="btn btn-primary"> Save</a>
								</div>
							</div>
						</div>
						
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">Search Result</h3>
							</div>
							<div class="box-body" style="overflow-x:auto;">
								<table class="table table-bordered table-striped" id="paymentResultTable" style="text-align: center;">
									<thead class="table-light">
										<tr style="color: White; background-color: #008385;">
											<th scope="col">SR NO</th>
											<th scope="col">VOUCHER ID</th>
											<th scope="col">TXN DATE</th>
											<th scope="col">BRANCH NAME</th>
											<th scope="col">CREDIT LEDGER</th>
											<th scope="col">DEBIT LEDGER</th>
											<th scope="col">TRANSFER MODE</th>
											<th scope="col">AMOUNT</th>
											<th scope="col">REMARKS</th>
											<th scope="col">ACTION</th>
										</tr>
									</thead>
									<tbody id="paymentTableBody">

									</tbody>
								</table>
							</div>

					</div>
				</div>
			</section>
			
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
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_accounts/accountsCommon.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_accounts/outgoingPayment.js"></script>
</body>
</html>
