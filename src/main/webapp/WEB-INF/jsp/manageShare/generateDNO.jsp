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
				<h5>GENERATE DNO (DISTINCTIVE NUMBER REGISTER)</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Manage Shares</a></li>
					<li class="active">Generate DNO</li>
				</ol>
			</section>

			<section class="content">
				<div id="shareAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<!-- Search Criteria -->
				<div class="row">
					<div class="col-xs-12 form-container">
						<div class="box-header with-border">
							<h3 class="box-title"><b>SEARCH &amp; DNO GENERATION CRITERIA</b></h3>
						</div>
						<div class="box-body">
							<div class="row">
								<div class="col-md-3">
									<label>BRANCH</label>
									<select name="branchName" id="branchName" class="form-control">
										<option value="ALL">All Branches</option>
									</select>
								</div>
								<div class="col-md-3">
									<label>FROM DATE</label>
									<input name="fDate" type="date" id="fDate" class="form-control" />
								</div>
								<div class="col-md-3">
									<label>TO DATE</label>
									<input name="tDate" type="date" id="tDate" class="form-control" />
								</div>
								<div class="col-md-3">
									<label>MEMBER NAME</label>
									<input name="memberName" type="text" id="memberName" class="form-control" placeholder="Enter Member Name" autocomplete="off" style="text-transform: uppercase;" />
								</div>
							</div>

							<div class="row" style="margin-top: 15px;">
								<div class="col-md-3">
									<label>MEMBER NO.</label>
									<input name="memberNo" type="text" id="memberNo" class="form-control" placeholder="Enter Member No." autocomplete="off" />
								</div>
								<div class="col-md-3">
									<label>CLIENT NO.</label>
									<input name="clientNo" type="text" id="clientNo" class="form-control" placeholder="Enter Client No." autocomplete="off" />
								</div>
								<div class="col-md-6" style="padding-top: 25px;">
									<button type="button" id="btnSearchDno" class="btn btn-success"><i class="fa fa-search"></i> SEARCH</button>
									<button type="button" id="btnResetDno" class="btn btn-default">RESET</button>
									<button type="button" id="btnGenerateMissingDno" class="btn btn-primary pull-right" style="margin-left:8px;"><i class="fa fa-cogs"></i> GENERATE MISSING DNOs</button>
									<button type="button" id="btnExportDnoCsv" class="btn btn-info pull-right"><i class="fa fa-download"></i> EXPORT CSV</button>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- KPI Summary Strip -->
				<div class="row" style="margin-top: 12px;">
					<div class="col-xs-12 form-container" style="padding:12px 15px;">
						<div class="row">
							<div class="col-md-3"><strong>Filtered Records:</strong> <span id="kpiDnoCount" class="text-primary">0</span></div>
							<div class="col-md-3"><strong>Assigned DNO Shares:</strong> <span id="kpiDnoAssigned" class="text-success">0</span></div>
							<div class="col-md-3"><strong>Pending DNO Members:</strong> <span id="kpiDnoMissing" class="text-danger">0</span></div>
							<div class="col-md-3"><strong>Next Distinctive No.:</strong> <span id="kpiNextDno" class="text-info">1</span></div>
						</div>
					</div>
				</div>

				<!-- Search Result Table -->
				<div class="row" style="margin-top: 12px;">
					<div class="col-xs-12 form-container" style="overflow: auto !important;">
						<div class="box-header with-border">
							<h3 class="box-title"><b>DISTINCTIVE NUMBER (DNO) REGISTER</b></h3>
						</div>
						<div class="box-body">
							<table cellspacing="0" cellpadding="3" rules="all"
								class="display nowrap table table-hover table-striped table-bordered"
								border="1" style="width: 100%; border-collapse: collapse;">
								<thead>
									<tr style="color: White; background-color: #008385;">
										<th>S/N</th>
										<th>MEMBER NAME</th>
										<th>BRANCH NAME</th>
										<th>DOJ / ISSUE DATE</th>
										<th>DNO RANGE (FROM - TO)</th>
										<th>CERTIFICATE NO.</th>
										<th>NO. OF SHARE</th>
										<th>FACE VALUE</th>
										<th>SHARE BALANCE (RS.)</th>
										<th>PAYMODE</th>
										<th>MEMBER / CLIENT NO.</th>
										<th>STATUS</th>
									</tr>
								</thead>
								<tbody id="table1"></tbody>
							</table>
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
	<script src="${pageContext.request.contextPath}/js/manage_share/generateDNO.js"></script>
</body>
</html>
