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
				<h5>SHARE CERTIFICATE REGISTER &amp; PRINT</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Shares</a></li>
					<li class="active">Share Certificate</li>
				</ol>
			</section>

			<section class="content">
				<div id="shareAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<!-- Search / Filter Box -->
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header with-border">
								<h3 class="box-title"><b>SEARCH SHARE CERTIFICATES</b></h3>
							</div>
							<div class="box-body">
								<div class="row">
									<div class="col-md-3">
										<label>BRANCH</label>
										<select id="certBranch" class="form-control">
											<option value="ALL">All Branches</option>
										</select>
									</div>
									<div class="col-md-3">
										<label>CUSTOMER / MEMBER</label>
										<select id="certCustomer" class="form-control select2" style="width:100%;">
											<option value="ALL">All Customers</option>
										</select>
									</div>
									<div class="col-md-3">
										<label>CERTIFICATE NO.</label>
										<input type="text" id="certNoFilter" class="form-control" placeholder="e.g. SH-0001" />
									</div>
									<div class="col-md-3">
										<label>SEARCH (NAME / ID / DNO)</label>
										<input type="text" id="certSearch" class="form-control" placeholder="Search Customer, Voucher, DNO" />
									</div>
								</div>

								<div class="row" style="margin-top: 15px;">
									<div class="col-md-3">
										<label>FROM DATE</label>
										<input type="date" id="certFromDate" class="form-control" />
									</div>
									<div class="col-md-3">
										<label>TO DATE</label>
										<input type="date" id="certToDate" class="form-control" />
									</div>
									<div class="col-md-6" style="padding-top: 25px;">
										<button type="button" id="btnSearchCert" class="btn btn-success"><i class="fa fa-search"></i> SEARCH CERTIFICATES</button>
										<button type="button" id="btnResetCert" class="btn btn-default">RESET</button>
										<a href="transferShare" class="btn btn-primary pull-right"><i class="fa fa-exchange"></i> Go to Transfer Share</a>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- Summary KPI Row -->
				<div class="row" style="margin-top: 12px;">
					<div class="col-md-12">
						<div class="form-container" style="padding:12px 15px;">
							<div class="row">
								<div class="col-md-4"><strong>Total Certificates Issued:</strong> <span id="sumTotalCerts" class="text-primary">0</span></div>
								<div class="col-md-4"><strong>Total Certified Shares:</strong> <span id="sumCertShares" class="text-info">0</span></div>
								<div class="col-md-4"><strong>Total Share Value:</strong> <span id="sumCertAmount" class="text-success">Rs. 0.00</span></div>
							</div>
						</div>
					</div>
				</div>

				<!-- Certificates Table -->
				<div class="row" style="margin-top: 12px;">
					<div class="col-md-12">
						<div class="form-container" style="overflow: auto !important;">
							<div class="box-header with-border">
								<h3 class="box-title"><b>SHARE CERTIFICATE LIST</b></h3>
							</div>
							<div class="box-body">
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" style="width: 100%; border-collapse: collapse;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th>Sr No</th>
											<th>Certificate No</th>
											<th>Voucher No</th>
											<th>Customer ID &amp; Name</th>
											<th>Branch</th>
											<th>Issue Date</th>
											<th>Source / From</th>
											<th>No. of Shares</th>
											<th>Amount (Rs.)</th>
											<th>Distinctive No. (DNO)</th>
											<th>Pay Mode</th>
											<th>Action</th>
										</tr>
									</thead>
									<tbody id="certTableBody"></tbody>
								</table>
							</div>
						</div>
					</div>
				</div>

				<!-- Printable Certificate Modal -->
				<div class="modal fade" id="certPrintModal" tabindex="-1" role="dialog" aria-hidden="true">
					<div class="modal-dialog modal-lg" role="document">
						<div class="modal-content">
							<div class="modal-header" style="background:#008385;color:#fff;">
								<button type="button" class="close" data-dismiss="modal" style="color:#fff;"><span>&times;</span></button>
								<h4 class="modal-title"><i class="fa fa-certificate"></i> Official Share Certificate</h4>
							</div>
							<div class="modal-body" id="certPrintableArea" style="padding:25px;border:3px double #008385;margin:15px;background:#fff;">
								<div class="text-center">
									<h2 id="pCompanyName" style="margin:0;color:#008385;font-weight:bold;">EQFI NIDHI LIMITED</h2>
									<p id="pCompanySub" style="margin:4px 0 12px;color:#555;"></p>
									<h4 style="border-top:1px solid #008385;border-bottom:1px solid #008385;padding:6px 0;font-weight:bold;">SHARE CERTIFICATE</h4>
								</div>
								<div class="row" style="margin-top:15px;">
									<div class="col-xs-8">
										<p><strong>Certificate No.:</strong> <span id="pCertNo">-</span></p>
										<p><strong>Folio / Voucher No.:</strong> <span id="pVoucherNo">-</span></p>
										<p><strong>Customer / Member ID:</strong> <span id="pCustId">-</span></p>
										<p><strong>Member Name:</strong> <span id="pCustName" style="text-transform:uppercase;font-weight:bold;">-</span></p>
										<p><strong>Branch:</strong> <span id="pBranch">-</span></p>
										<p><strong>Issue / Transfer Date:</strong> <span id="pIssueDate">-</span></p>
									</div>
									<div class="col-xs-4 text-right">
										<img id="pPhoto" src="dist/img/avatar5.png" class="img-thumbnail" style="width:110px;height:120px;object-fit:cover;" alt="Member Photo" />
									</div>
								</div>
								<table class="table table-bordered" style="margin-top:15px;">
									<thead>
										<tr style="background:#eef8f8;">
											<th>No. of Shares</th>
											<th>Face Value (Rs.)</th>
											<th>Total Share Amount (Rs.)</th>
											<th>Distinctive No. Range (DNO)</th>
											<th>Allotted / Transferred From</th>
										</tr>
									</thead>
									<tbody>
										<tr>
											<td id="pShares">0</td>
											<td id="pFaceVal">10.00</td>
											<td><strong id="pAmount">0.00</strong></td>
											<td id="pDnoRange">-</td>
											<td id="pFromSource">-</td>
										</tr>
									</tbody>
								</table>
								<div class="row" style="margin-top:35px;">
									<div class="col-xs-4 text-center">______________________<br><small>Cashier / Officer</small></div>
									<div class="col-xs-4 text-center">______________________<br><small>Director / Secretary</small></div>
									<div class="col-xs-4 text-center">______________________<br><small>Authorized Signatory</small></div>
								</div>
							</div>
							<div class="modal-footer">
								<button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
								<button type="button" id="btnPrintCertNow" class="btn btn-success"><i class="fa fa-print"></i> Print Certificate</button>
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
	<script src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/manage_share/shareCertificate.js"></script>
</body>
</html>
