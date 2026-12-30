
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<jsp:include page="../header.jsp" />

<style>
.wizard-steps {
	display: flex;
	gap: 15px;
	margin: 20px 0;
	flex-wrap: wrap
}

.wizard-step {
	cursor: pointer;
	border: 0;
	background: transparent;
	padding: 0
}

.step-circle {
	width: 55px;
	height: 55px;
	border-radius: 50%;
	background: #d6d6d6;
	color: #222;
	display: flex;
	align-items: center;
	justify-content: center;
	font-weight: bold
}

.wizard-step.active .step-circle {
	background: #008385;
	color: #fff
}

.wizard-step:hover .step-circle {
	background: #00a5a5;
	color: #fff
}

.plan-section {
	display: none
}

.plan-section.active {
	display: block
}

.form-container {
	background: #fff;
	border-radius: 5px;
	margin-bottom: 20px;
	padding: 15px
}

.box-header {
	padding: 10px 0;
	border-bottom: 1px solid #eee;
	margin-bottom: 15px
}

.table-responsive {
	overflow-x: auto
}

/* Deposit wizard navigation */
.wizard-steps {
	display: flex;
	flex-direction: row;
	align-items: center;
	justify-content: space-between;
	gap: 20px;
	width: 100%;
	padding: 0 10px;
	margin: 25px 0 30px;
	flex-wrap: nowrap;
}

.wizard-step {
	display: flex;
	align-items: center;
	justify-content: center;
	width: 55px;
	height: 55px;
	padding: 0;
	border: none;
	background: transparent;
	cursor: pointer;
	flex-shrink: 0;
}

.step-circle {
	width: 45px;
	height: 45px;
	border-radius: 50%;
	background: #d6d6d6;
	color: #222;
	display: flex;
	align-items: center;
	justify-content: center;
	font-weight: bold;
	transition: 0.3s ease;
}

.wizard-step.active .step-circle {
	background: #008385;
	color: #fff;
}

.wizard-step:hover .step-circle {
	background: #00a5a5;
	color: #fff;
}

/* Main content spacing */
.content-header {
	padding-bottom: 5px;
}

.content.plan-section {
	padding-top: 10px;
	padding-bottom: 15px;
	margin-top: 0;
}

/* Plan sections */
.plan-section {
	display: none;
}

.plan-section.active {
	display: block;
}

/* Form container */
.form-container {
	background: #fff;
	border-radius: 8px;
	margin-bottom: 18px;
	padding: 20px;
}

/* Form heading */
.box-header {
	padding: 10px 0;
	border-bottom: 1px solid #eee;
	margin-bottom: 15px;
}

/* Tables */
.table-responsive {
	overflow-x: auto;
}

/* Remove unnecessary wrapper height */
.content-wrapper {
	min-height: calc(100vh - 50px) !important;
}

/* Responsive layout */
@media ( max-width : 767px) {
	.wizard-steps {
		gap: 10px;
		justify-content: space-around;
		margin: 20px 0 25px;
	}
	.wizard-step {
		width: 45px;
		height: 45px;
	}
	.step-circle {
		width: 40px;
		height: 40px;
		font-size: 13px;
	}
	.form-container {
		padding: 12px;
	}
}

/* PREMIUM ACTION BUTTONS */
.action-cell {
	white-space: nowrap !important;
	text-align: center !important;
	vertical-align: middle !important;
}

.action-icon-btn {
	width: 36px;
	height: 36px;
	border: none;
	border-radius: 10px;
	display: inline-flex;
	align-items: center;
	justify-content: center;
	cursor: pointer;
	font-size: 15px;
	transition: all 0.25s ease;
	flex-shrink: 0;
}

.edit-icon-btn {
	background: #DBEAFE;
	color: #2563EB;
}

.edit-icon-btn:hover {
	background: #2563EB;
	color: #FFFFFF;
	transform: translateY(-2px);
}

.delete-icon-btn {
	background: #FEE2E2;
	color: #DC2626;
}

.delete-icon-btn:hover {
	background: #DC2626;
	color: #FFFFFF;
	transform: translateY(-2px);
}
</style>

<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, .15)">

	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg)">

		<jsp:include page="../menu.jsp" />

		<jsp:include page="../asideMenu.jsp" />

		<div class="content-wrapper" style="min-height: 1105px">

			<section class="content-header">

				<h1>
					<b>MANAGE POLICY</b>
				</h1>

				<h5 style="margin-left: 18px">CREATE NEW PLAN</h5>

				<ol class="breadcrumb">

					<li><a href="Home.html"><i class="fa fa-dashboard"></i>
							Home</a></li>

					<li><a href="#">Dashboard</a></li>

					<li class="active">Plan Detail</li>

				</ol>

				<div class="wizard-steps" role="tablist"
					aria-label="Deposit plan types">

					<button type="button" class="wizard-step active" id="step1"
						onclick="showSection('dd')">
						<span class="step-circle">DD</span>
					</button>

					<button type="button" class="wizard-step" id="step2"
						onclick="showSection('rd')">
						<span class="step-circle">RD</span>
					</button>

					<button type="button" class="wizard-step" id="step3"
						onclick="showSection('fd')">
						<span class="step-circle">FD</span>
					</button>

					<button type="button" class="wizard-step" id="step4"
						onclick="showSection('misd')">
						<span class="step-circle">MISD</span>
					</button>

				</div>

			</section>


			<section class="content plan-section" id="ddSection">
				<div class="row">
					<div class="col-md-12">

						<form action="submitDailyDeposite" method="post"
							modelAttribute="dd" name="dailyDeposist">

							<div class="form-container">

								<div class="box-header">
									<h3 class="box-title">Daily Deposit</h3>
								</div>

								<div class="box-body form-horizontal">

									<!-- ROW 1 -->
									<div class="row four-field-row">

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Plan Name <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="ddplanName" type="text" id="ddddplanName"
													class="form-control" placeholder="Enter Plan Name"
													autocomplete="off" />
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Minimum Amount
												<strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="ddminimumAmount" type="text"
													id="ddminimumAmount" class="form-control"
													placeholder="Enter Minimum Amount" autocomplete="off"
													onkeypress="return isNumberOnlyKey(this, event);" />
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Interest Rate
												(%) <strong style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="ddinterestRate" type="text"
													id="ddddinterestRate" class="form-control"
													placeholder="Enter Interest Rate" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" />
											</div>
										</div>

									</div>

									<!-- ROW 2 -->
									<div class="row four-field-row">

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Term Mode <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<select name="ddtermType" id="ddddtermType"
													class="form-control" style="width: 100%;">
													<option value="Daily">Daily</option>
												</select>
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Term <strong
												style="color: Red">*</strong>
											</label>
											<div class="col-sm-8">
												<input name="ddterm" type="text" id="ddddterm"
													class="form-control" placeholder="Enter Term"
													autocomplete="off"
													onkeypress="return isNumberOnlyKey(this, event);" />
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Comm. New (%)
											</label>
											<div class="col-sm-8">
												<input name="ddcomN" type="text" id="ddddcomN"
													class="form-control" placeholder="Enter Commission New (%)"
													autocomplete="off"
													onkeypress="return isNumberKey(this, event);" />
											</div>
										</div>

									</div>

									<!-- ROW 3 -->
									<div class="row four-field-row">

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Comm. Renew
												(%) </label>
											<div class="col-sm-8">
												<input name="ddcomR" type="text" id="ddddcomR"
													class="form-control"
													placeholder="Enter Commission Renew (%)" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" />
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Compound
												Interval </label>
											<div class="col-sm-8">
												<select name="ddcompoundIntrval" id="ddddcompoundIntrval"
													class="form-control" style="width: 100%;">
													<option value="Daily">Daily</option>
													<option value="Monthly">Monthly</option>
													<option value="Quaterly">Quaterly</option>
													<option value="Half-Yearly">Half-Yearly</option>
													<option value="Yearly">Yearly</option>
												</select>
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Total Deposit
											</label>
											<div class="col-sm-8">
												<input name="ddtotalDeposit" type="text" readonly="readonly"
													id="ddddtotalDeposit" class="form-control"
													placeholder="Total Deposit" />
											</div>
										</div>

									</div>

									<!-- ROW 4 -->
									<div class="row four-field-row">

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Maturity
												Amount </label>
											<div class="col-sm-8">
												<input name="ddmaturityAmount" type="text"
													readonly="readonly" id="ddddmaturityAmount"
													class="form-control" placeholder="Maturity Amount" />
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Is Flexi? </label>
											<div class="col-sm-8">
												<select name="ddanyAmountPlanIsFlexi"
													id="ddddanyAmountPlanIsFlexi" class="form-control"
													style="width: 100%;">
													<option value="NO">NO</option>
													<option value="YES">YES</option>
												</select>
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Grace Period </label>
											<div class="col-sm-8">
												<input name="ddgrace" type="text" id="ddddgrace"
													class="form-control" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" />
											</div>
										</div>

									</div>

									<!-- ROW 5 -->
									<div class="row four-field-row">

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Late Fine (%)
											</label>
											<div class="col-sm-8">
												<input name="ddlatefine" type="text" id="ddddlatefine"
													class="form-control" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" />
											</div>
										</div>

										<div class="col-md-4">
											<label class="col-sm-4 control-label"> Plan Status </label>
											<div class="col-sm-8">
												<label class="switch"> <input
													id="ddddactiveInactive" type="checkbox"
													name="ddactiveInactive" checked="checked" /> <span
													class="slider round"></span>
												</label>
											</div>
										</div>

									</div>

									<div class="clearfix margin-bottom-10"></div>

									<div class="text-center">
										<button type="submit" class="btn btn-success">Save</button>
									</div>

								</div>
							</div>
						</form>

						<!-- DAILY DEPOSIT TABLE -->
						<div class="form-container">

							<div class="box-header">
								<h3 class="box-title">Daily Plan</h3>
							</div>

							<div class="box-body form-horizontal">

								<table class="table" id="ddTable" style="text-align: center;">

									<thead class="table-light">
										<!-- JavaScript generates headers automatically -->
									</thead>

									<tbody id="ddTableBody">
									</tbody>

								</table>

							</div>
						</div>

					</div>
				</div>
			</section>

			<section class="content plan-section" id="rdSection">

				<div class="row">

					<div class="col-md-12">

						<form action="#" method="post" modelAttribute="rd"
							name="Recurring Deposit">

							<div class="form-container">

								<div class="box-header">

									<h3 class="box-title">Recurring Deposit</h3>

								</div>

								<div class="box-body form-horizontal">

									<!-- Row 1 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label for="rdplanName" class="col-sm-4 control-label">Plan

												Name <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddplanName" type="text" id="rdddplanName"
													class="form-control" PlaceHolder="Enter Plan Name"
													autocomplete="off" /> <span id="rdplanName"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Plan Name</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="eDMinimumAmount" class="col-sm-4 control-label">Minimum

												Amount <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="minimumAmount" type="text" id="eDMinimumAmount"
													class="form-control" PlaceHolder="Enter Minimum Amount"
													autocomplete="off"
													onkeypress="return isNumberOnlyKey(this, event);" /> <span
													id="rdminimumAmountSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Minimum Amount</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="rdinterestRate" class="col-sm-4 control-label">Interest

												Rate (%) <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddinterestRate" type="text"
													id="rdddinterestRate" class="form-control"
													PlaceHolder="Enter Interest Rate" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" /> <span
													id="rdinterestRateSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Interest Rate</span>

											</div>

										</div>

									</div>

									<!-- Row 2 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Term Mode <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<select name="rDTermType" id="rdrDTermType"
													class="form-control" style="width: 100%;">

													<option value="Monthly">Monthly</option>

												</select> <span id="rdrDTermTypeSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select

													Term Type</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="rdtxtddTerm" class="col-sm-4 control-label">Term
												(MONTHS) <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddterm" type="text" id="rdddterm"
													class="form-control" PlaceHolder="Enter Term"
													autocomplete="off"
													onkeypress="return isNumberOnlyKey(this, event);" /> <span
													id="rdddtermSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Term</span>

											</div>

										</div>

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Comm. New(%) <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddcomN" type="text" id="rdddcomN"
													class="form-control" PlaceHolder="Enter Commission New(%)"
													autocomplete="off"
													onkeypress="return isNumberKey(this, event);" /> <span
													id="rdddcomNSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Commission New</span>

											</div>

										</div>

									</div>

									<!-- Row 3 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Comm. Renew(%)

												<strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddcomR" type="text" id="rdddcomR"
													class="form-control"
													PlaceHolder="Enter Commission Renew(%)" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" /> <span
													id="rdddcomRSapn"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Commission Renew</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="rdcompoundIntrval" class="col-sm-4 control-label">Compound

												Interval <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<select name="rDCompoundIntrval" id="rdrDCompoundIntrval"
													class="form-control" style="width: 100%;">

													<option value="Daily">Daily</option>

													<option value="Monthly">Monthly</option>

													<option value="Quaterly">Quaterly</option>

													<option value="Half-Yearly">Half-Yearly</option>

													<option value="Yearly">Yearly</option>

												</select>

											</div>

										</div>

										<div class="col-md-4">

											<label for="rdtxtDdTotalDeposit"
												class="col-sm-4 control-label">Total Deposit <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddtotalDeposit" type="text" readonly="readonly"
													id="rdddtotalDeposit" class="form-control"
													PlaceHolder="Enter Total Deposit" /> <span
													id="rdddtotalDepositSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Total Deposit</span>

											</div>

										</div>

									</div>

									<!-- Row 3 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label for="rdtxtDdMaturityAmount"
												class="col-sm-4 control-label">Maturity Amount <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<input name="ddmaturityAmount" type="text"
													readonly="readonly" id="rdddmaturityAmount"
													class="form-control" PlaceHolder="Enter Maturity Amount" />

												<span
													id="rdContentPlaceHolder1_RequiredFieldValidatorDdMaturityAmount"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Maturity Amount</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="rdddlDdAnyAmountPlan"
												class="col-sm-4 control-label">Is Flexi? <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<select name="ddanyAmountPlanIsFlexi"
													id="rdddanyAmountPlanIsFlexi" class="form-control"
													style="width: 100%;">

													<option value="NO">NO</option>

													<option value="YES">YES</option>

												</select> <span id="rdddanyAmountPlanIsFlexiSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select

													Any Amount Plan</span>

											</div>

										</div>

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Grace Period <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddgrace" type="text" id="rdddgrace"
													class="form-control" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" /> <span
													id="rdddgraceSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Grace Period</span>

											</div>

										</div>

									</div>

									<!-- Row 3 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Late Fine(%) <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddlatefine" type="text" id="rdddlatefine"
													class="form-control" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" /> <span
													id="rdddlatefineSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Late Fine(%)</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="rdchkDdActiveInactive"
												class="col-sm-4 control-label">Plan Status <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<label class="switch"> <input
													id="rdddactiveInactive" type="checkbox"
													name="ddactiveInactive" checked="checked" /> <span
													class="slider round"></span>

												</label>

											</div>

										</div>

									</div>

									<div class="clearfix margin-bottom-10"></div>

									<div class="text-center">

										<button type="submit" class="btn btn-success">Save</button>

									</div>

								</div>

							</div>

						</form>

						<div class="form-container">

							<div class="box-header">

								<h3 class="box-title">Recurring Deposit</h3>

							</div>

							<div class="box-body form-horizontal">

								<table class="table" id="rdTable" style="text-align: center;">

									<thead class="table-light">

										<tr style="color: White;">

											<th scope="col">Plan Name</th>

											<th scope="col">Plan Code</th>

											<th scope="col">Term</th>

											<th scope="col">ROI</th>

											<th scope="col">Mode</th>

											<th scope="col">Comm(N)</th>

											<th scope="col">Comm(R)</th>

											<th scope="col">IsFlexi</th>

											<th scope="col">MinAmount</th>

											<th scope="col">GraceDays</th>

											<th scope="col">LateFine</th>

											<th scope="col">Action</th>

										</tr>

									</thead>

									<tbody id="rdTableBody">

									</tbody>

								</table>

							</div>

						</div>

					</div>

				</div>

			</section>

			<section class="content plan-section" id="fdSection">

				<div class="row">

					<div class="col-md-12">

						<form action="#" method="post" modelAttribute="fd"
							name="Fixed Deposit">

							<div class="form-container">

								<div class="box-header">

									<h3 class="box-title">Fixed Deposit</h3>

								</div>

								<div class="box-body form-horizontal">

									<!-- Row 1 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label for="fdplanName" class="col-sm-4 control-label">Plan

												Name <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddplanName" type="text" id="fdddplanName"
													class="form-control" PlaceHolder="Enter Plan Name"
													autocomplete="off" /> <span id="fdplanName"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Plan Name</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="fdminimumAmount" class="col-sm-4 control-label">Minimum

												Amount <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="minimumAmount" type="text" id="fdminimumAmount"
													class="form-control" PlaceHolder="Enter Minimum Amount"
													autocomplete="off"
													onkeypress="return isNumberOnlyKey(this, event);" /> <span
													id="fdminimumAmountSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Minimum Amount</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="fdinterestRate" class="col-sm-4 control-label">Interest

												Rate (%) <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddinterestRate" type="text"
													id="fdddinterestRate" class="form-control"
													PlaceHolder="Enter Interest Rate" autocomplete="off"
													onkeypress="return isNumberKey(this, event);" /> <span
													id="fdinterestRateSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Interest Rate</span>

											</div>

										</div>

									</div>

									<!-- Row 2 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Term Mode <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<select name="termMode" id="fdrDTermType"
													class="form-control" style="width: 100%;">

													<option value="Yearly" selected>Yearly</option>

												</select><span id="fdrDTermTypeSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select

													Term Type</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="fdtxtddTerm" class="col-sm-4 control-label">Term

												<strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddterm" type="text" id="fdddterm"
													class="form-control" PlaceHolder="Enter Term"
													autocomplete="off"
													onkeypress="return isNumberOnlyKey(this, event);" /> <span
													id="fdddtermSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Term</span>

											</div>

										</div>

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Interest Type <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<select name="fDInterestType" id="fdfDInterestType"
													class="form-control" style="width: 100%;">

													<option selected="selected" value="Simple">Simple</option>

													<option value="Compound">Compound</option>

												</select>

											</div>

										</div>

									</div>

									<!-- Row 3 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label for="fdcompoundIntrval" class="col-sm-4 control-label">Compound

												Interval <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<select name="fDCompoundIntrval" id="fdfDCompoundIntrval"
													class="form-control" style="width: 100%;">

													<option selected="selected" value="Monthly">Monthly</option>

													<option value="Yearly">Yearly</option>

													<option value="Daily">Daily</option>

													<option value="Quaterly">Quaterly</option>

													<option value="Half-Yearly">Half-Yearly</option>

												</select>

											</div>

										</div>

										<div class="col-md-4">

											<label for="fdtxtDdTotalDeposit"
												class="col-sm-4 control-label">Total Deposit <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddtotalDeposit" type="text" readonly="readonly"
													id="fdddtotalDeposit" class="form-control"
													PlaceHolder="Enter Total Deposit" /> <span
													id="fdddtotalDepositSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Total Deposit</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="fdtxtDdMaturityAmount"
												class="col-sm-4 control-label">Maturity Amount <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<input name="ddmaturityAmount" type="text"
													readonly="readonly" id="fdddmaturityAmount"
													class="form-control" PlaceHolder="Enter Maturity Amount" />

												<span
													id="fdContentPlaceHolder1_RequiredFieldValidatorDdMaturityAmount"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Maturity Amount</span>

											</div>

										</div>

									</div>

									<!-- Row 3 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Comm. New(%) <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddcomN" type="text" id="fdddcomN"
													class="form-control" PlaceHolder="Enter Commission New(%)"
													autocomplete="off"
													onkeypress="return isNumberKey(this, event);" /> <span
													id="fdddcomNSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Commission New</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="fdchkDdActiveInactive"
												class="col-sm-4 control-label">Plan Status <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<label class="switch"> <input
													id="fdddactiveInactive" type="checkbox"
													name="ddactiveInactive" checked="checked" /> <span
													class="slider round"></span>

												</label>

											</div>

										</div>

									</div>

									<div class="clearfix margin-bottom-10"></div>

									<div class="text-center">

										<button type="submit" class="btn btn-success">Save</button>

									</div>

								</div>

							</div>

						</form>

						<div class="form-container">

							<div class="box-header">

								<h3 class="box-title">Fixed Plan</h3>

							</div>

							<div class="box-body form-horizontal">

								<table class="table" id="fdTable" style="text-align: center;">

									<thead class="table-light">

										<tr style="color: White;">

											<th scope="col">Plan Name</th>

											<th scope="col">Plan Code</th>

											<th scope="col">Term</th>

											<th scope="col">ROI</th>

											<th scope="col">Mode</th>

											<th scope="col">Comm(N)</th>

											<th scope="col">MinAmount</th>

											<th scope="col">Action</th>

										</tr>

									</thead>

									<tbody id="fdTableBody">

									</tbody>

								</table>

							</div>

						</div>

					</div>

				</div>

			</section>

			<section class="content plan-section" id="misdSection">

				<div class="row">

					<div class="col-md-12">

						<form action="#" method="post" modelAttribute="misd"
							name="MIS Deposit">

							<div class="form-container">

								<div class="box-header">

									<h3 class="box-title">MIS Deposit</h3>

								</div>

								<div class="box-body form-horizontal">

									<!-- Row 1 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label for="misdplanName" class="col-sm-4 control-label">Plan

												Name <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddplanName" type="text" id="misdddplanName"
													class="form-control" PlaceHolder="Enter Plan Name"
													autocomplete="off" /> <span id="misdplanName"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Plan Name</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="misdminimumAmount" class="col-sm-4 control-label">Minimum

												Amount <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="minimumAmount" type="text"
													id="misdminimumAmount" class="form-control"
													PlaceHolder="Enter Minimum Amount" autocomplete="off"
													onkeypress="return isNumberOnlyKey(this, event);" /> <span
													id="misdminimumAmountSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Minimum Amount</span>

											</div>

										</div>

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Maturity ROI

												(%) <strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="mISInterestRate" type="text"
													id="misdmISInterestRate" class="form-control"
													PlaceHolder="Enter Interest Rate" autocomplete="off" /> <span
													id="misdmISInterestRateSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Interest Rate</span>

											</div>

										</div>

									</div>

									<!-- Row 2 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Term Mode <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<select name="rDTermType" id="misdrDTermType"
													class="form-control" style="width: 100%;">

													<option value="Monthly">Monthly</option>

												</select> <span id="misdrDTermTypeSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Select

													Term Type</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="misdtxtddTerm" class="col-sm-4 control-label">Term

												<strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="ddterm" type="text" id="misdddterm"
													class="form-control" PlaceHolder="Enter Term"
													autocomplete="off"
													onkeypress="return isNumberOnlyKey(this, event);" /> <span
													id="misdddtermSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Term</span>

											</div>

										</div>

										<div class="col-md-4">

											<label class="col-sm-4 control-label">MIS Int. ROI(%)

												<strong style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="mISROI" type="text" id="misdmISROI"
													class="form-control" PlaceHolder="Enter MIS Int. ROI"
													autocomplete="off" /> <span id="misdmISROISpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Interest Rate</span>

											</div>

										</div>

									</div>

									<!-- Row 3 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label class="col-sm-4 control-label">MIS Interval <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<select name="mISIterval" id="misdmISIterval"
													class="form-control" style="width: 100%;">

													<option selected="selected" value="Monthly">Monthly</option>

													<option value="Quaterly">Quaterly</option>

													<option value="Half-Yearly">Half-Yearly</option>

													<option value="Yearly">Yearly</option>

												</select>

											</div>

										</div>

										<div class="col-md-4">

											<label for="misdddtotalDeposit"
												class="col-sm-4 control-label"> Total Deposit <strong
												style="color: Red">*</strong>
											</label>

											<div class="col-sm-8">

												<input name="totalDeposit" type="text"
													id="misdddtotalDeposit" class="form-control"
													readonly="readonly" placeholder="Total Deposit" />

											</div>

										</div>

										<div class="col-md-4">

											<label for="misdtxtDdMaturityAmount"
												class="col-sm-4 control-label">Maturity Amount <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<input name="ddmaturityAmount" type="text"
													readonly="readonly" id="misdddmaturityAmount"
													class="form-control" PlaceHolder="Enter Maturity Amount" />

												<span
													id="misdContentPlaceHolder1_RequiredFieldValidatorDdMaturityAmount"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Maturity Amount</span>

											</div>

										</div>

									</div>

									<!-- Row 3 -->

									<div class="row four-field-row">

										<div class="col-md-4">

											<label class="col-sm-4 control-label">Comm. New(%) <strong
												style="color: Red">*</strong>

											</label>

											<div class="col-sm-8">

												<input name="mISComN" type="text" id="misdmISComN"
													class="form-control" PlaceHolder="Enter Commission New(%)"
													autocomplete="off"
													onkeypress="return isNumberKey(this, event);" /> <span
													id="misdmISComNSpan"
													style="color: Red; font-size: X-Small; font-weight: bold; display: none;">Enter

													Commission New</span>

											</div>

										</div>

										<div class="col-md-4">

											<label for="misdchkDdActiveInactive"
												class="col-sm-4 control-label">Plan Status <strong
												style="color: Red">*</strong></label>

											<div class="col-sm-8">

												<label class="switch"> <input id="misdmISStatus"
													type="checkbox" name="mISStatus" checked="checked" /> <span
													class="slider round"></span>

												</label>

											</div>

										</div>

									</div>

									<div class="clearfix margin-bottom-10"></div>

									<div class="text-center">

										<button type="submit" class="btn btn-success">Save</button>

									</div>

								</div>

							</div>

						</form>

						<div class="form-container">

							<div class="box-header">

								<h3 class="box-title">MIS PLAN</h3>

							</div>

							<div class="box-body form-horizontal">

								<table class="table" id="misdTable" style="text-align: center;">

									<thead class="table-light">

										<tr style="color: White;">

											<th scope="col">Plan Name</th>

											<th scope="col">Plan Code</th>

											<th scope="col">Term</th>

											<th scope="col">Maturity ROI</th>

											<th scope="col">MIS ROI</th>

											<th scope="col">Mode</th>

											<th scope="col">Comm(N)</th>

											<th scope="col">MinAmount</th>

											<th scope="col">Action</th>

										</tr>

									</thead>

									<tbody id="misdTableBody">

									</tbody>

								</table>

							</div>

						</div>

					</div>

				</div>

			</section>

		</div>

	</div>

	<script src="bower_components/jquery/dist/jquery.min.js"></script>

	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>

	<script src="plugins/input-mask/jquery.inputmask.js"></script>

	<script src="plugins/input-mask/jquery.inputmask.date.extensions.js"></script>

	<script src="plugins/input-mask/jquery.inputmask.extensions.js"></script>

	<script src="bower_components/moment/min/moment.min.js"></script>

	<script
		src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>

	<script
		src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>

	<script
		src="bower_components/bootstrap-colorpicker/dist/js/bootstrap-colorpicker.min.js"></script>

	<script src="plugins/timepicker/bootstrap-timepicker.min.js"></script>

	<script
		src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>

	<script src="plugins/iCheck/icheck.min.js"></script>

	<script src="bower_components/fastclick/lib/fastclick.js"></script>

	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>

	<script src="${pageContext.request.contextPath}/js/demo.js"></script>

	<!-- Keep this path only if this file exists in your project. -->

	<script src="${pageContext.request.contextPath}/js/investmentSection.js"></script>

	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/managePolicy/investmentSection.js"></script>
	<script>
		window.showSection = function(type) {

			$('.plan-section').removeClass('active');

			$('.wizard-step').removeClass('active');

			$('#' + type + 'Section').addClass('active');

			var steps = {
				dd : '#step1',
				rd : '#step2',
				fd : '#step3',
				misd : '#step4'
			};

			$(steps[type]).addClass('active');
		};

		// DEFAULT SECTION: DAILY DEPOSIT

		$(document).ready(function() {

			window.showSection('dd');

		});
	</script>

</body>

</html>
