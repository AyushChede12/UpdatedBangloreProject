<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<jsp:include page="../header.jsp" />

<style type="text/css">
.switch {
	position: relative;
	display: inline-block;
	width: 60px;
	height: 28px;
	margin-top: 4px;
}
.switch input {
	opacity: 0;
	width: 0;
	height: 0;
}
.slider {
	position: absolute;
	cursor: pointer;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0;
	background-color: #ccc;
	transition: .3s;
}
.slider:before {
	position: absolute;
	content: "";
	height: 20px;
	width: 20px;
	left: 4px;
	bottom: 4px;
	background-color: white;
	transition: .3s;
}
input:checked + .slider {
	background-color: #008385;
}
input:checked + .slider:before {
	transform: translateX(32px);
}
.slider.round {
	border-radius: 34px;
}
.slider.round:before {
	border-radius: 50%;
}
</style>

<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<div style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
		<jsp:include page="../menu.jsp" />
		<jsp:include page="../asideMenu.jsp" />

		<div class="content-wrapper" style="min-height: 1105.75px;">
			<section class="content-header">
				<h1 id="ContentPlaceHolder1_IdHeader"><b>LOAN ADMINISTRATION</b></h1>
				<h5 style="margin-left: 18px;">LOAN SCHEME CATALOG</h5>
				<ol class="breadcrumb">
					<li><a href="dashboard"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Loan Administration</a></li>
					<li class="active">Loan Scheme Catalog</li>
				</ol>
			</section>

			<div class="wizard-steps">
				<div class="wizard-step active" id="step1">
					<div class="step-circle">1</div>
					<div class="step-title">LOAN DETAILS</div>
					<div class="wizard-line"></div>
				</div>
				<div class="wizard-step inactive" id="step2">
					<div class="step-circle">2</div>
					<div class="step-title">DEDUCTION DETAILS</div>
					<div class="wizard-line"></div>
				</div>
				<div class="wizard-step inactive" id="step3">
					<div class="step-circle">3</div>
					<div class="step-title">LATE FINE DETAILS</div>
				</div>
			</div>

			<section class="content">
				<div id="loanAlertBox" class="alert" style="display:none;margin:8px 0;"></div>

				<form id="loanPlanForm" name="loanPlan" onsubmit="return false;">
					<input type="hidden" value="Loan" name="type" id="schemeType" />

					<!-- STEP 1: LOAN DETAILS -->
					<div class="row" id="loanSection">
						<div class="col-md-12">
							<div class="box box-success form-container">
								<div class="box-header with-border">
									<h3 class="box-title"><b>1. Loan Plan Details</b></h3>
								</div>
								<div class="box-body">
									<div class="row">
										<div class="col-md-3" style="margin-top: 12px;">
											<label for="loanName">Loan Name <strong style="color: Red">*</strong></label>
											<input name="loanName" type="text" id="loanName" class="form-control" placeholder="Enter Loan Scheme Name" />
											<span id="loanNameMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 12px;">
											<label for="loanType">Loan Type <strong style="color: Red">*</strong></label>
											<select name="loanType" id="loanType" class="form-control">
												<option value="Property Loan">Property Loan</option>
												<option value="Personal Loan">Personal Loan</option>
												<option value="Vehicle Loan">Vehicle Loan</option>
												<option value="Business Loan">Business Loan</option>
												<option value="Home Loan">Home Loan</option>
												<option value="Micro Loan">Micro Loan</option>
												<option value="Loan Against Policy">Loan Against Policy</option>
												<option value="Others Loan">Others Loan</option>
											</select>
											<span id="loanTypeMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 12px;">
											<label for="emiCollection">EMI Mode <strong style="color: Red">*</strong></label>
											<select name="emiCollection" id="emiCollection" class="form-control">
												<option value="Dly.">Daily</option>
												<option value="Wly.">Weekly</option>
												<option value="Fly.">Fortnightly</option>
												<option value="Mly." selected="selected">Monthly</option>
												<option value="Qly.">Quarterly</option>
											</select>
											<span id="emiCollectionMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 12px;">
											<label for="roiType">ROI Type <strong style="color: Red">*</strong></label>
											<select name="roiType" id="roiType" class="form-control">
												<option value="Flat Interest" selected="selected">Flat Interest</option>
												<option value="Reducing Interest">Reducing Interest</option>
												<option value="Rule 78">Rule 78</option>
											</select>
											<span id="roiTypeMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
									</div>

									<div class="row">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="emiType">EMI Type <strong style="color: Red">*</strong></label>
											<select name="emiType" id="emiType" class="form-control">
												<option value="Regular" selected="selected">Regular</option>
												<option value="Irregular">Irregular</option>
											</select>
											<span id="emiTypeMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label for="minAge">Min Age (Years) <strong style="color: Red">*</strong></label>
											<input name="minAge" type="number" min="1" id="minAge" class="form-control" value="18" placeholder="Min Age" />
											<span id="minAgeMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label for="maxAge">Max Age (Years) <strong style="color: Red">*</strong></label>
											<input name="maxAge" type="number" min="1" id="maxAge" class="form-control" value="65" placeholder="Max Age" />
											<span id="maxAgeMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label for="securityType">Security Type <strong style="color: Red">*</strong></label>
											<select name="securityType" id="securityType" class="form-control">
												<option value="PLEDGE">PLEDGE</option>
												<option value="MORTGAGE">MORTGAGE</option>
												<option value="HYPOTHECATION">HYPOTHECATION</option>
												<option value="GUARANTEE">GUARANTEE</option>
											</select>
										</div>
									</div>

									<div class="row">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="minAmount">Min Amount (Rs.) <strong style="color: Red">*</strong></label>
											<input name="minAmount" type="number" step="0.01" min="1" id="minAmount" class="form-control" placeholder="e.g. 10000" />
											<span id="minAmountMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label for="maxAmount">Max Amount (Rs.) <strong style="color: Red">*</strong></label>
											<input name="maxAmount" type="number" step="0.01" min="1" id="maxAmount" class="form-control" placeholder="e.g. 500000" />
											<span id="maxAmountMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label for="minTerm">Min Term (Installments) <strong style="color: Red">*</strong></label>
											<input name="minTerm" type="number" min="1" id="minTerm" class="form-control" placeholder="e.g. 6" />
											<span id="minTermMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label for="maxTerm">Max Term (Installments) <strong style="color: Red">*</strong></label>
											<input name="maxTerm" type="number" min="1" id="maxTerm" class="form-control" placeholder="e.g. 60" />
											<span id="maxTermMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
									</div>

									<div class="row">
										<div class="col-md-3" style="margin-top: 15px;">
											<label for="roi">ROI (% p.a.) <strong style="color: Red">*</strong></label>
											<input name="roi" type="number" step="0.01" min="0" id="roi" class="form-control" placeholder="e.g. 12.50" />
											<span id="roiMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>

										<div class="col-md-3" style="margin-top: 15px;">
											<label>Plan Status <strong style="color: Red">*</strong></label><br>
											<label class="switch">
												<input name="planStatus" id="planStatus" type="checkbox" checked="checked" />
												<span class="slider round"></span>
											</label>
											<span id="planStatusLabel" style="margin-left:8px;font-weight:600;color:#008385;">Active</span>
										</div>
									</div>
								</div>

								<div class="box-footer">
									<button type="button" id="btnResetScheme" class="btn btn-warning">Reset</button>
									<button type="button" id="btnToStep2" class="btn btn-success pull-right">Next: Deduction Details &rarr;</button>
								</div>
							</div>
						</div>
					</div>

					<!-- STEP 2: DEDUCTION DETAILS -->
					<div class="row" id="deductionSection" style="display: none;">
						<div class="col-md-12">
							<div class="box box-warning form-container">
								<div class="box-header with-border">
									<h3 class="box-title"><b>2. Deduction Details</b></h3>
								</div>
								<div class="box-body">
									<div class="row">
										<div class="col-md-4" style="margin-top: 12px;">
											<label for="processingFee">Proc. Fee (%) <strong style="color: Red">*</strong></label>
											<input name="processingFee" type="number" step="0.01" min="0" id="processingFee" class="form-control ded-calc" value="0" />
											<span id="processingFeeMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
										<div class="col-md-4" style="margin-top: 12px;">
											<label for="legalAmt">Legal Fee (%) <strong style="color: Red">*</strong></label>
											<input name="legalAmt" type="number" step="0.01" min="0" id="legalAmt" class="form-control ded-calc" value="0" />
											<span id="legalAmtMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
										<div class="col-md-4" style="margin-top: 12px;">
											<label for="gst">GST (%) <strong style="color: Red">*</strong></label>
											<input name="gst" type="number" step="0.01" min="0" id="gst" class="form-control ded-calc" value="0" />
											<span id="gstMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
									</div>
									<div class="row">
										<div class="col-md-4" style="margin-top: 15px;">
											<label for="insuranceAmt">Insurance Fee (%) <strong style="color: Red">*</strong></label>
											<input name="insuranceAmt" type="number" step="0.01" min="0" id="insuranceAmt" class="form-control ded-calc" value="0" />
											<span id="insuranceAmtMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
										<div class="col-md-4" style="margin-top: 15px;">
											<label for="valuerFees">Valuer Fee (%) <strong style="color: Red">*</strong></label>
											<input name="valuerfees" type="number" step="0.01" min="0" id="valuerFees" class="form-control ded-calc" value="0" />
											<span id="valuerFeesMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
										<div class="col-md-4" style="margin-top: 15px;">
											<label>Total Upfront Deductions (%)</label>
											<input type="text" id="totalDeductionPct" class="form-control" readonly="readonly" value="0.00%" />
										</div>
									</div>
								</div>
								<div class="box-footer">
									<button type="button" id="btnBackStep1" class="btn btn-default">&larr; Previous</button>
									<button type="button" id="btnToStep3" class="btn btn-success pull-right">Next: Late Fine Details &rarr;</button>
								</div>
							</div>
						</div>
					</div>

					<!-- STEP 3: LATE FINE DETAILS -->
					<div class="row" id="fineSection" style="display: none;">
						<div class="col-md-12">
							<div class="box box-danger form-container">
								<div class="box-header with-border">
									<h3 class="box-title"><b>3. Late Fine Details</b></h3>
								</div>
								<div class="box-body">
									<div class="row">
										<div class="col-md-4" style="margin-top: 12px;">
											<label for="gracePeriodDays">Grace Period Days <strong style="color: Red">*</strong></label>
											<input name="gracePeriodDays" type="number" min="0" id="gracePeriodDays" class="form-control" value="5" />
											<span id="gracePeriodDaysMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
										<div class="col-md-4" style="margin-top: 12px;">
											<label for="penaltyType">Penalty Type <strong style="color: Red">*</strong></label>
											<select name="penaltyType" id="penaltyType" class="form-control">
												<option value="Percentage">Percentage</option>
												<option value="Amount">Amount</option>
											</select>
										</div>
										<div class="col-md-4" style="margin-top: 12px;">
											<label for="penalty">Penalty (p.m.) <strong style="color: Red">*</strong></label>
											<input name="penalty" type="number" step="0.01" min="0" id="penalty" class="form-control" value="0" />
											<span id="penaltyMsg" style="color: Red; font-size: X-Small; font-weight: bold; display: none;"></span>
										</div>
									</div>
								</div>
								<div class="box-footer">
									<button type="button" id="btnBackStep2" class="btn btn-default">&larr; Previous</button>
									<button type="button" id="btnCancelEdit" class="btn btn-warning pull-right" style="display:none;margin-left:8px;">Cancel Edit</button>
									<button type="button" id="ContentPlaceHolder1_btnSave" class="btn btn-success pull-right">Save Loan Scheme</button>
								</div>
							</div>
						</div>
					</div>
				</form>

				<!-- ALWAYS-VISIBLE LOAN SCHEME REGISTER -->
				<div class="row" style="margin-top: 16px;">
					<div class="col-md-12">
						<div class="box box-info form-container" style="overflow-x: auto !important;">
							<div class="box-header with-border">
								<h3 class="box-title"><b>Loan Scheme Catalog Register</b></h3>
								<div class="pull-right" style="width: 280px;">
									<div class="input-group input-group-sm">
										<input type="text" id="schemeSearchInput" class="form-control" placeholder="Search scheme name / type..." />
										<span class="input-group-btn">
											<button type="button" id="btnSearchScheme" class="btn btn-info btn-flat"><i class="fa fa-search"></i></button>
										</span>
									</div>
								</div>
							</div>
							<div class="box-body">
								<table cellspacing="0" cellpadding="3" rules="all"
									class="display nowrap table table-hover table-striped table-bordered"
									border="1" id="loanSchemeTable"
									style="width: 100%; border-collapse: collapse;">
									<thead>
										<tr style="color: White; background-color: #008385;">
											<th>Sr No</th>
											<th>Loan Name</th>
											<th>Loan Type</th>
											<th>EMI Mode / Type</th>
											<th>ROI (% p.a.)</th>
											<th>Amount Range (Rs.)</th>
											<th>Term / Age</th>
											<th>Deductions / Penalty</th>
											<th>Status</th>
											<th>Action</th>
										</tr>
									</thead>
									<tbody id="ContentPlaceHolder1_gdvDataLoan"></tbody>
								</table>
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
	<script src="${pageContext.request.contextPath}/js/loan_administration/loanPlan.js"></script>
</body>
</html>
