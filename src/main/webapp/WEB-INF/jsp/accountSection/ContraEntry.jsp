<jsp:include page="../header.jsp" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">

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
				<h1 id="ContentPlaceHolder1_IdHeader">Contra Voucher</h1>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Contra Voucher</li>
				</ol>
			</section>
			<!-- Search box starts from here -->
			<section class="content">
				<div id="accountsAlertBox" class="alert" style="display:none;margin:8px 0;"></div>
				<!-- <form method="get" action="getAllRecord"
					modelAttribute="" id="form1"> -->
					<div class="row">
						<div class="col-md-12">
							<div class="box box-success">
								<div class="box-header with-border">
									<h3 class="box-title">Search Box</h3>
								</div>
								<div class="box-body">
									<div class="col-md-3">
										<div class="form-group">
											<label>Select Branch</label> <select name="selectbranch"
												id="selectbranch" class="form-control" style="width: 100%;">
												<option selected="selected" value="">--Select Branch--</option>
											</select>
										</div>
									</div>
									<div class="col-md-3">
										<div class="form-group">
											<label>From Date :</label>
											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="fromdate" type="date" id="fromdate"
													class="form-control"
													data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
													data-mask="" />
											</div>
										</div>
									</div>
									<div class="col-md-3">
										<div class="form-group">
											<label>To Date :</label>
											<div class="input-group date">
												<div class="input-group-addon">
													<i class="fa fa-calendar"></i>
												</div>
												<input name="todate" type="date" id="todate"
													class="form-control"
													data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
													data-mask="" />
											</div>
										</div>
									</div>
									<div class="col-md-3">
										<div class="form-group">
											<label></label> <input type="submit" name="btnSearch"
												onclick="CountryEntryAjax()" value="Search" id="btnSearch"
												class="btn btn-success pull-right margin-20" />
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				<!-- </form> -->

				<form method="post" action="contraEntry1"
					modelAttribute="ContramodelAttribute" id="form1">
					<div class="row">
						<div class="col-md-12">
							<div class="box box-success">
								<div class="box-header with-border">
									<h3 class="box-title">Entry Details</h3>
								</div>
								<div class="box-body">
									<div class="col-md-6">
										<div class="form-group row">
											<label for="ddlPvBranch" class="col-sm-4 control-label">Select
												Branch<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="selectbranch" id="selectbranchs"
													class="form-control" style="width: 100%;">
													<option selected="selected" value="">--Select Branch--</option>
												</select>
											</div>
										</div>
										<div class="form-group row">
											<label for="txtVoucherNo" class="col-sm-4 control-label">Receipt
												No.(Auto)<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="receiptno" type="text"
													id="receiptno" class="form-control" />
											</div>
										</div>
										<div class="form-group row">
											<label for="txtVoucherDate" class="col-sm-4 control-label">Txn
												Date<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<div class="input-group date">
													<div class="input-group-addon">
														<i class="fa fa-calendar"></i>
													</div>
													<input name="txndate" type="date" id="txndate"
														class="form-control"
														data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
														data-mask="" />
												</div>
											</div>
										</div>
										<div class="form-group row">
											<label for="ddlLedger" class="col-sm-4 control-label">Select
												Cr. Ledger<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="selectcrledger" id="selectcrledger"
													class="form-control" style="width: 100%;">
													<option selected="selected" value="">--Select Cr.Ledger</option>
												</select> <span id="selectcrledgerMsg"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
													Cr. Ledger</span>
											</div>
										</div>
									</div>
									<div class="col-md-6">
										<div class="form-group row">
											<label for="ddlDebitFrom" class="col-sm-4 control-label">select
												Dr. Ledger<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="selectdrledger" id="selectdrledger"
													class="form-control" style="width: 100%;">
													<option selected="selected" value="">--Select Dr. Ledger--</option>
														</select> <span id="selectdrledgerMsg"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select
													Dr. Ledger</span>
											</div>
										</div>
										<div class="form-group row">
											<label for="txtAmount" class="col-sm-4 control-label">Amount<strong
												style="color: Red">*</strong></label>
											<div class="col-sm-8">
												<input name="amount" type="text" id="amount"
													class="form-control" PlaceHolder="Enter Amount"
													onpaste="return false"
													onkeypress="return isNumberKey(this, event);"
													autocomplete="off" /> <span id="amountMsg"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter
													Amount</span>
											</div>
										</div>
										<div class="form-group row">
											<label for="txtVoucherNo" class="col-sm-4 control-label">Remaks
												(if any)</label>
											<div class="col-sm-8">
												<textarea name="remarks" rows="2" cols="20" id="remarks"
													class="form-control"></textarea>
											</div>
										</div>
									</div>
								</div>
								<div class="box-footer">
									<div class="row col-md-12">
										<button type="button" id="btnResetContra" onclick="$('#form1')[0].reset();" class="btn btn-warning pull-right margin-r-5">Reset</button>
										<input type="submit" name="save" value="Save" id="save" 
										class="btn btn-success pull-right margin-r-5">
									</div>
								</div>
							</div>
						</div>
					</div>
				</form>

				<div class="row">
					<div class="col-md-12">
						<div class="box box-success"
							style="box-shadow: none; overflow: auto !important;">
							<div class="box-header with-border">
								<h3 class="box-title">Search Result</h3>
							</div>
							<div class="box-body">
								<div class="clearfix margin-bottom-10"></div>
								<div>
									<table cellspacing="0" cellpadding="3" rules="all"
											class="display nowrap table table-hover table-striped table-bordered"
											border="1" style="width: 100%; border-collapse: collapse;">
										
										<tr style="color: White; background-color: #008385;">
											<td scope="col">Branch</td>
											<td scope="col">Txn Date</td>
											<td scope="col">Cr.Ledger</td>
											<td scope="col">Dr.Ledger</td>
											<td scope="col">Amount</td>
											<td scope="col">Remarks</td>
											<td scope="col">Action</td>
										</tr>
										<tbody id="tableBody">
										</tbody>
									</table>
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
	
	<script src="bower_components/jquery/dist/jquery.min.js"></script>
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	<script src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_accounts/accountsCommon.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_accounts/accountReports.js"></script>

</body>
</html>
