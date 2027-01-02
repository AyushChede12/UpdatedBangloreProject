<jsp:include page="../header.jsp" />
<style>
.custom-table thead th {
	background-color: #C48223; /* header color */
	color: #ffffff;
	text-align: center;
	font-size: 14px;
	font-weight: 700;
	padding: 12px 10px;
	line-height: 1.5;
	vertical-align: middle;
	white-space: nowrap;
}

.custom-table tbody td, .custom-table tfoot th {
	padding: 10px 10px;
	font-size: 13.5px;
	vertical-align: middle;
}

.bank-summary-strip {
	display: grid;
	grid-template-columns: repeat(3, minmax(0, 1fr));
	gap: 14px;
	margin-bottom: 18px;
}

.bank-stat-card {
	background: #ffffff;
	border-radius: 14px;
	padding: 14px 18px;
	border: 1px solid rgba(15, 94, 107, 0.16);
	box-shadow: 0 6px 18px rgba(13, 75, 87, 0.08);
	display: flex;
	align-items: center;
	justify-content: space-between;
}

.bank-stat-card .stat-label {
	font-size: 12px;
	font-weight: 700;
	color: #5b868e;
	text-transform: uppercase;
	letter-spacing: 0.4px;
}

.bank-stat-card .stat-value {
	font-size: 22px;
	font-weight: 800;
	color: #0e3a43;
	margin-top: 2px;
}

.bank-stat-card.highlight {
	background: linear-gradient(135deg, #167380, #0f4e59);
	border-color: transparent;
}

.bank-stat-card.highlight .stat-label {
	color: rgba(255, 255, 255, 0.82);
}

.bank-stat-card.highlight .stat-value {
	color: #ffffff;
}

.bank-stat-icon {
	width: 42px;
	height: 42px;
	border-radius: 10px;
	background: rgba(22, 115, 128, 0.1);
	color: #167380;
	display: flex;
	align-items: center;
	justify-content: center;
	font-size: 18px;
}

.bank-stat-card.highlight .bank-stat-icon {
	background: rgba(255, 255, 255, 0.16);
	color: #ffffff;
}

.iconbutton {
	background: none;
	border: none;
	padding: 0;
	cursor: pointer;
}

.iconbutton:focus {
	outline: none;
}

.iconbutton i {
	font-size: 18px;
}
</style>
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<form method="post" action="saveBankAccount"
		modelAttribute="saveBankAccount" id="form1" name="addBank">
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
						<b>CUSTOMIZATION</b>
					</h1>
					<h5 style="margin-left: 18px;">MANAGE BANK</h5>

				</section>
				<section class="content">
					<div class="bank-summary-strip">
						<div class="bank-stat-card">
							<div>
								<div class="stat-label">Total Bank Accounts</div>
								<div class="stat-value" id="totalBankCount">0</div>
							</div>
							<div class="bank-stat-icon"><i class="fa fa-university"></i></div>
						</div>
						<div class="bank-stat-card">
							<div>
								<div class="stat-label">Total Opening Balance</div>
								<div class="stat-value" id="totalOpeningBalance">Rs. 0.00</div>
							</div>
							<div class="bank-stat-icon"><i class="fa fa-money"></i></div>
						</div>
						<div class="bank-stat-card highlight">
							<div>
								<div class="stat-label">Total Current Bank Balance</div>
								<div class="stat-value" id="totalCurrentBalance">Rs. 0.00</div>
							</div>
							<div class="bank-stat-icon"><i class="fa fa-inr"></i></div>
						</div>
					</div>
					<div class="row">
						<div class="col-md-12">
							<div class="form-container">
								<div class="box-header ">
									<h3 class="box-title">BANK DETAILS</h3>
								</div>
								<div class="box-body">
									<div class="col-md-12" style="margin-top: 10px;">
										<input type="hidden" id="id" name="id">
										<input type="hidden" id="defaultNextBankId" value="${bankId}">

										<div class="col-md-3">
											<label>BANK ID :</label> <input name="bankId" type="text"
												id="bankId" value="${bankId}" readonly="readonly"
												class="form-control" style="font-weight: 700; background-color: #f4f8f9;" />
										</div>

										<div class="col-md-3">
											<label>BANK NAME : <strong style="color: Red">*</strong></label>
											<input name="bankName" type="text" id="bankName"
												class="form-control" placeholder="ENTER BANK NAME"
												autocomplete="off" style="text-transform: uppercase;" />
											<small id="vbankName" style="color: red;"></small>
										</div>

										<div class="col-md-3">
											<label>ACCOUNT NO : <strong style="color: Red">*</strong></label>
											<input name="accountNo" type="text" id="accountNo"
												class="form-control" placeholder="ENTER ACCOUNT NO (9-18 DIGITS)"
												autocomplete="off" />
											<small id="vaccountNo" style="color: red;"></small>
										</div>

										<div class="col-md-3">
											<label>IFSC CODE :</label>
											<input name="ifscCode" type="text" id="ifscCode"
												class="form-control" placeholder="E.G. HDFC0001234"
												maxlength="11" autocomplete="off" style="text-transform: uppercase;" />
											<small id="vifscCode" style="color: red;"></small>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label>BANK BRANCH :</label>
											<input name="branchName" type="text" id="branchName"
												class="form-control" placeholder="ENTER BANK BRANCH"
												autocomplete="off" style="text-transform: uppercase;" />
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label>MOBILE NO. : <strong style="color: Red">*</strong></label>
											<input name="mobileNo" type="text" id="mobileNo"
												class="form-control" placeholder="ENTER 10 DIGIT MOBILE NO."
												maxlength="10" autocomplete="off" />
											<small id="vmobileNo" style="color: red;"></small>
										</div>

										<div class="col-md-6" style="margin-top: 15px;">
											<label>ADDRESS : <strong style="color: Red">*</strong></label>
											<input name="address" type="text" id="address"
												class="form-control" placeholder="ENTER BANK ADDRESS"
												autocomplete="off" style="text-transform: uppercase;" />
											<small id="vaddress" style="color: red;"></small>
										</div>

										<div class="col-md-4" style="margin-top: 15px;">
											<label>OPENING DATE : <strong style="color: Red">*</strong></label>
											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="openingDate" type="date" id="openingDate"
													class="form-control" />
											</div>
											<small id="vopeningDate" style="color: red; font-size: 12px;"></small>
										</div>

										<div class="col-md-4" style="margin-top: 15px;">
											<label>OP. BALANCE : <strong style="color: Red">*</strong></label>
											<input name="openingBalance" type="number" step="0.01" min="0"
												id="openingBalance" class="form-control"
												placeholder="ENTER OP. BALANCE" autocomplete="off" />
											<small id="vopeningBalance" style="color: red;"></small>
										</div>

										<div class="col-md-4" style="margin-top: 15px;">
											<label>CURRENT BALANCE :</label>
											<input name="currentBalance" type="number" step="0.01" min="0"
												id="currentBalance" class="form-control"
												placeholder="AUTO / LIVE BANK BALANCE" autocomplete="off"
												style="font-weight: 700; color: #0f4e59; background-color: #eef8f9;" />
											<small id="vcurrentBalance" style="color: red;"></small>
										</div>

									</div>
								</div>
								<div class="box-footer" style="margin-top: 20px;">
									<div class="row col-md-12 text-right">

										<button type="button" name="save" value="Save" id="saveBank"
											class="btn btn-success margin-r-5">
											<i class="fa fa-save"></i> SAVE
										</button>

										<button type="button" name="update" value="update"
											id="updateB" class="btn btn-primary margin-r-5"
											onclick="updateBank()" style="display: none;">
											<i class="fa fa-check"></i> UPDATE
										</button>

										<button type="button" id="cancelEditB"
											class="btn btn-default margin-r-5"
											onclick="cancelEditBank()" style="display: none;">
											CANCEL
										</button>

										<button type="button" name="hide" value="hide" id="hideB"
											class="btn btn-info margin-r-5"
											onclick="hideBank()">HIDE TABLE</button>

										<button type="button" name="show" value="show" id="showB"
											class="btn btn-info margin-r-5"
											onclick="showBank()" style="display: none;">SHOW TABLE</button>

									</div>
								</div>
							</div>
							<div class="form-container" style="overflow: auto !important;"
								id="hideshowtable">
								<div class="box-header">
									<h3 class="box-title">BANK ACCOUNTS & CURRENT BALANCE</h3>
								</div>
								<div class="box-body">
									<div class="clearfix margin-bottom-10"></div>
									<div>
										<section>

											<table
												class="table table-bordered table-hover table-striped custom-table datatable">
												<thead>
													<tr>
														<th>SL NO</th>
														<th>BANK ID</th>
														<th>BANK NAME</th>
														<th>ACCOUNT NO</th>
														<th>IFSC</th>
														<th>BRANCH</th>
														<th>MOBILE NO.</th>
														<th>ADDRESS</th>
														<th>OP. DATE</th>
														<th>OP. BALANCE</th>
														<th>CURRENT BALANCE</th>
														<th>EDIT</th>
														<th>DELETE</th>
													</tr>
												</thead>
												<tbody id="bankTableBody">
													<!-- dynamic rows -->
												</tbody>
												<tfoot>
													<tr style="background-color: #eef8f9; font-weight: 700;">
														<th colspan="9" class="text-right">TOTAL</th>
														<th id="footerTotalOpening" class="text-right">0.00</th>
														<th id="footerTotalCurrent" class="text-right" style="color: #0f4e59;">0.00</th>
														<th colspan="2"></th>
													</tr>
												</tfoot>
											</table>
										</section>
									</div>
								</div>
							</div>
						</div>
					</div>
				</section>
			</div>
			<!-- /.content-wrapper -->
			<div class="control-sidebar-bg"></div>
		</div>

		<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
		<script src="${pageContext.request.contextPath}/js/customization/bank.js"></script>

	</form>
</body>
</html>