<%@ page import="java.util.List"%>
<%@ page import="com.society.application.model.Member"%>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<jsp:include page="../header.jsp" />



</head>


<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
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
				<h5 style="margin-left: 18px;">NEW LEDGER</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Accounting</li>
				</ol>
			</section>

			<section class="content" id="section1">
				<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">New Ledger Entry</h3>
							</div>

							<div class="box-body form-horizontal">

								<!-- Row 1 -->
								<div class="row four-field-row">

									<div class="col-md-3">
										<label class="col-sm-4 control-label">Select Pending
											Transaction </label>
										<div class="col-sm-8">
											<select name="pendingTransaction" id="pendingTransaction"
												class="form-control select2" style="width: 100%;">
											</select>
										</div>
									</div>

									<div class="col-md-3">

										<label for="bankGLHead" class="col-sm-4 control-label">Branch
											No. <strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<input name="branchCode" type="text" id="branchCode"
												value="1" class="form-control" Placeholder="Enter Branch No"
												readonly="readonly" />
										</div>
									</div>

									<div class="col-md-3">

										<label class="col-sm-4 control-label">Select Branch<strong
											style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<select name="selectBranch" id="selectBranch"
												class="form-control select2" style="width: 100%;">

												<option selected="selected" value="H.O">H.O</option>
											</select>
										</div>
									</div>

									<div class="col-md-3">
										<label for="bankGLHead" class="col-sm-4 control-label">G.L.Head
											No. <strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<input name="glHeadNo" type="text" id="glHeadNo"
												onchange="getTheValueInFields2();	" class="form-control"
												Placeholder="Enter G.L.Head No" />
										</div>
									</div>

								</div>
								
								
								<!-- Row 2 -->
								<div class="row four-field-row">

									<div class="col-md-3">
										<label for="bankGLHead" class="col-sm-4 control-label">Select
											G.L.Head </label>
										<div class="col-sm-8">
											<input name="selectGlHead" type="text" id="selectGlHead"
												class="form-control" Placeholder="Select G.L.Head"
												readonly="readonly" />
										</div>
									</div>

									<div class="col-md-3">

										<label for="bankGLHead" class="col-sm-4 control-label">Account
											No <strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<input name="accountNo" type="text" id="accountNo"
												onchange="setthroughAccountNo();" class="form-control"
												Placeholder="Enter Account No" />
										</div>
									</div>

									<div class="col-md-3">

										<label for="accountHolder" class="col-sm-4 control-label">Select
											Account Holder <strong style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<input name="selectAccountHolder" type="text"
												id="selectAccountHolder" class="form-control"
												Placeholder="Select Account Holder" readonly="readonly" />
										</div>
									</div>

									<div class="col-md-3">
										<label for="accountHolder" class="col-sm-4 control-label">Balance
										</label>
										<div class="col-sm-8">
											<input name="balance" type="text" id="balance"
												class="form-control" Placeholder="Enter Balance"
												readonly="readonly" />
										</div>
									</div>

								</div>
								
								
								<!-- Row 3 -->
								<div class="row four-field-row">

									<div class="col-md-3">
										<label for="accountHolder" class="col-sm-4 control-label">PAN-Aadhar
										</label>
										<div class="col-sm-8">
											<input name="panAadhar" type="text" id="panAadhar"
												class="form-control" Placeholder="Enter PAN-Aadhar" />
										</div>
									</div>

									<div class="col-md-3">
										<label for="txtJointMemberName" class="col-sm-4 control-label">Amount(Rs.)<strong
											style="color: Red">*</strong>
										</label>
										<div class="col-sm-8">
											<input name="amount" type="text" id="amount"
												onchange="setTheValueOfINDemonination();"
												class="form-control" Placeholder="Enter Amount(Rs.)" />
										</div>
									</div>

									<div class="col-md-3">

										<label for="txtJointMemberName" class="col-sm-4 control-label">Penalty
											Amount(Rs.) </label>
										<div class="col-sm-8">
											<input name="penaultyAmount" type="text" id="penaultyAmount"
												class="form-control"
												Placeholder="Enter Penaulty Amount(Rs.)" value="0" />
										</div>
									</div>

									<div class="col-md-3">
										<label for="txtJointMemberName" class="col-sm-4 control-label">Scroll
										</label>
										<div class="col-sm-8">
											<input name="scroll" type="text" id="scroll"
												value="${ScrollNumber}" class="form-control"
												Placeholder="Enter Scroll" readonly="readonly" />
										</div>
									</div>
								</div>
								
								
								<!-- Row 3 -->
								<div class="row four-field-row">

									<div class="col-md-3">
										<label for="txtJointMemberName" class="col-sm-4 control-label">Date
										</label>
										<div class="col-sm-8">
											<input name="entryDate" type="text" id="entryDate"
												value="${EntryDate}" class="form-control"
												readonly="readonly" />
										</div>
									</div>

									<div class="col-md-3">
										<label class="col-sm-4 control-label">Special
											Instruction</label>
										<div class="col-sm-8">
											<textarea name="specialInstruction" id="specialInstruction"
												class="form-control" Placeholder="Enter Special Instruction">
                                        </textarea>
										</div>
									</div>

									<div class="col-md-3">

										<label class="col-sm-4 control-label">Cashier's
											Narration</label>
										<div class="col-sm-8">
											<textarea name="cashierNarration" id="cashierNarration"
												class="form-control" Placeholder="Enter Cashier's Narration">
                                        </textarea>
										</div>
									</div>

									<div class="col-md-3">
										<label for="txtJointMemberName" class="col-sm-4 control-label">Voucher
											No. </label>
										<div class="col-sm-8">
											<input name="voucherNo" type="text" id="voucherNo"
												class="form-control" Placeholder="Enter Voucher No" readonly="readonly" />
										</div>
									</div>
								</div>

								<div class="row four-field-row">
									<div class="col-md-6">
										<label class="col-sm-4 control-label">Transaction Type <strong style="color: Red">*</strong></label>
										<div class="col-sm-8" style="padding-top:6px;">
											<label style="margin-right:15px;">
												<input type="radio" name="paymentType" value="CREDIT" checked="checked" /> Credit (Deposit)
											</label>
											<label>
												<input type="radio" name="paymentType" value="DEBIT" /> Debit (Withdrawal)
											</label>
										</div>
									</div>
									<div class="col-md-6">
										<input onclick="saveDataCashier();" type="button" name="btnSave"
											value="Save Entry" id="btnSave"
											class="btn btn-success pull-right margin-r-5" />
									</div>
								</div>
								</div>
							</div>
						</div>
					</div>
				</section>

<!-- 			<section class="content" id="section2" class="hidden">

				<h3 id="inOROutCash">Plz Select the Credit or Debit</h3>

				<div class="p-2 Cont">
					<div class="mainTable p-0">
						<table class="table tableCont table-bordered">
							<thead>
								<tr>
									<th scope="col" style="width: 100px;" class="text-center">Available
									</th>
									<th scope="col" style="width: 200px;" class="text-center">No.
										of Denomination</th>
									<th scope="col" style="width: 70px;" class="text-center">Amount
										(Rs.)</th>
									<th scope="col" style="width: 200px;" class="text-center">No.
										of Denomination</th>
									<th scope="col" style="width: 70px;" class="text-center">Amount
										(Rs.)</th>
									<th scope="col" style="width: 70px;" class="text-center">Balance
									</th>
								</tr>
							</thead>

							<body>
							<tr>
								<th scope="row" class="text-center">0</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<label>2000.00 *</label> <input type="number"
											class="tableinput ml-1" id="denomination_2000"
											oninput="calculateTotal()">
									</div>
								</td>

								<td style="font-weight: 600;" class="text-center">0</td>
								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<label>2000.00 *</label> <input type="text"
															class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">0</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">0</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<label>1000.00 *</label> <input type="number"
											class="tableinput ml-1" id="denomination_1000"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<label>1000.00 *</label> <input type="text"
															class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">0</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">1568</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<label>500.00 *</label> <input type="number"
											class="tableinput ml-1" id="denomination_500"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<label>500.00 *</label> <input type="text"
															class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">1568</td>
							</tr>
							<tr>

								<th scope="row" class="text-center">95</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>200.00 *</span> <input type="number"
											class="tableinput ml-1" id="denomination_200"
											oninput="calculateTotal()">
									</div>

								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>200.00 *</span> <input type="text"
															class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">95</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">188</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>100.00 *</span> <input type="number"
											class="tableinput ml-1" id="denomination_100"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>100.00 *</span> <input type="text"
															class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">188</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">54</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>50.00 *</span> <input type="number"
											class="tableinput ml-1" id="denomination_50"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>50.00 *</span> <input type="text" class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">54</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">124</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>20.00 *</span> <input type="number"
											class="tableinput ml-1" id="denomination_20"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>20.00 *</span> <input type="text" class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">124</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">38</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>10.00 *</span> <input type="number"
											class="tableinput ml-1" id="denomination_10"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>10.00 *</span> <input type="text" class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">38</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">1</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>5.00 *</span> <input type="number"
											class="tableinput ml-1" id="denomination_5"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>5.00 *</span> <input type="text" class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">1</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">1</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>2.00 *</span> <input type="number"
											class="tableinput ml-1" id="denomination_2"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>2.00 *</span> <input type="text" class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">1</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">1</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>1.00 *</span> <input type="number"
											class="tableinput ml-1" id="denomination_1"
											oninput="calculateTotal()">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>1.00 *</span> <input type="text" class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">1</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">0</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;">
									<div class="labelinputs">
										<span>Coins *</span> <input type="text"
											class="tableinput ml-1">
									</div>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>

								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<div class="labelinputs">
														<span>Coins *</span> <input type="text" class="tableinput ml-1">
													</div>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
												<td style="font-weight: 600;" class="text-center">0</td>
							</tr>
							<tr>
								<th scope="row" class="text-center">Total</th>
								<td class="d-flex justify-content-center"
									style="font-weight: 600;"><span id="totalAmount">0</span>
								</td>
								<td style="font-weight: 600;" class="text-center">0</td>
								<td class="d-flex justify-content-center" style="font-weight: 600;">
													<span>0</span>
												</td>
												<td style="font-weight: 600;" class="text-center">0</td>
							</tr>

						</table>
						<div class="container">
							<div class="row mb-3">
								<div
									class="col-12 col-lg-6 col-xl-3 col-md-6 d-flex justify-content-center flex-column">
									<div class="subbox pl-2 mt-2 mt-sm-0"
										style="background-color: rgb(239, 239, 239);">
										<span class="text-primary">Transaction Amount</span><br>
										<span id="transactionAmount">0</span>
									</div>
								</div>
								<div
									class="col-12 col-lg-6 col-xl-3 col-md-6 d-flex justify-content-center flex-column">
									<div class="subbox pl-2  mt-2 mt-sm-0"
										style="background-color: rgb(239, 239, 239);">
										<span class="text-primary">Difference</span><br> <span
											id="differenceAmount">0</span>
									</div>
								</div>
								<div
									class="col-12 col-lg-6 col-xl-3 col-md-6 d-flex justify-content-center flex-column">
								</div>
								<div
									class="col-12 col-lg-6 col-xl-3 col-md-6 d-flex justify-content-center flex-column">
									<div class="subbox" style="text-align: right;">
										<button class="btn mt-2 btn-primary">Trip</button>
										<button id="previousButton" class="btn mt-2 btn-primary">Back</button>
										<button >Previous</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>


			</section> -->






			<section>
			<div class="row">
				<div class="col-md-12">
				
					<div class="form-container"
						style="box-shadow: none; overflow: auto !important;">
						
						<div class="box-header ">
						<h3 class="box-title">Ledger Table</h3>
						</div>
						
						<div class="box-body form-horizontal">
							<table cellspacing="0" cellpadding="3" rules="all"
								class="display nowrap table table-hover table-striped table-bordered"
								border="1" style="width: 100%; border-collapse: collapse;"
								id="dataTable">
								<thead>
									<tr style="color: White; background-color: #008385;">
										<th>Sr No</th>
										<th>Scroll No</th>
										<th>Entry Date</th>
										<th>Amount</th>
										<th>Payment Type</th>
										<th>Account Info</th>
										<th>Details</th>
										<th>User</th>
										<th>Denonimation</th>
										<th>Delete</th>

									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>

						</div>
				</div>
				<div class="box-body">
					<div class="clearfix margin-bottom-10"></div>
				</div>
		</div>
		</div>
		</section>
		<!-- </form> -->
	</div>
	<!-- /.content-wrapper -->
	<div class="control-sidebar-bg"></div>
	</div>


	</section>



	<!-- <script type="text/javascript">
    // Call the function to fetch the maximum member number when the page loads
    $(document).ready(function() {
        fetchMaxbranchNo();
    });

    // $.get('/SocietyManagement/fetchMaxMemberNo', function(data)
    function fetchMaxbranchNo() {
        $.get('/fetchBranchNo', function(data) {
            var branchNoInput = document.getElementById("branchNo");
            branchNoInput.value = data + 1;
        });
    }
	</script> -->
	<script src="bower_components/jquery/dist/jquery.min.js"></script>
	<!-- Bootstrap 3.3.7 -->
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	<!-- InputMask -->
	<script src="plugins/input-mask/jquery.inputmask.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.extensions.js"></script>
	<!-- date-range-picker -->
	<script src="bower_components/moment/min/moment.min.js"></script>
	<script
		src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>
	<!-- bootstrap datepicker -->
	<script
		src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>
	<!-- bootstrap color picker -->
	<script
		src="bower_components/bootstrap-colorpicker/dist/js/bootstrap-colorpicker.min.js"></script>
	<!-- bootstrap time picker -->
	<!-- <script src="plugins/timepicker/bootstrap-timepicker.min.js"></script> -->
	<!-- SlimScroll -->
	<script
		src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	<!-- iCheck 1.0.1 -->
	<!-- <script src="plugins/iCheck/icheck.min.js"></script> -->
	<!-- FastClick -->
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<!-- AdminLTE App -->
	<script src="dist/js/adminlte.min.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="dist/js/demo.js"></script>
	<!-- <script src="dist/js/cashier.js"></script> -->

	<!-- Optional JavaScript -->
	<!-- jQuery first, then Popper.js, then Bootstrap JS -->
	<!-- <script src="https://code.jquery.com/jquery-3.3.1.slim.min.js"
					integrity="sha384-q8i/X+965DzO0rT7abK41JStQIAqVgRVzpbzo5smXKp4YfRvH+8abtTE1Pi6jizo"
					crossorigin="anonymous"></script>
				<script src="https://cdn.jsdelivr.net/npm/popper.js@1.14.3/dist/umd/popper.min.js"
					integrity="sha384-ZMP7rVo3mIykV+2+9J3UJ46jBk0WLaUAdn689aCwoqbBJiSnjAK/l8WvCWPIPm49"
					crossorigin="anonymous"></script>
				<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.1.3/dist/js/bootstrap.min.js"
					integrity="sha384-ChfqqxuZUCnJSK3+MXmPNIyE6ZbWh2IMqE241rYiqJxyMiZ6OW/JmZQ5stwEULTy"
					crossorigin="anonymous"></script>
				<script> -->




	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="dist/js/manage_accounts/accountsCommon.js"></script>
	<script src="dist/js/manage_accounts/newLedger.js"></script>
</body>
</html>
