<jsp:include page="../header.jsp" />
<link rel="stylesheet" href="dist/css/banking-dashboard.css" />
<body class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%;"
	cz-shortcut-listen="true">
	<form method="post" action="" id="form1">
		<div style="height: auto; min-height: 100%;">
			<!-- Header Start-->
			<jsp:include page="../menu.jsp" />
			<!-- Header End -->

			<!-- Aside Menu Start-->
			<jsp:include page="../asideMenu.jsp" />
			<!-- Aside Menu end -->

			<!-- Content Wrapper. Contains page content -->
			<div class="content-wrapper" style="min-height: 1050px;">
				<div class="bi-dash-root">

					<div class="bi-workspace-grid">
						<!-- LEFT/CENTER MAIN BI AREA -->
						<div class="bi-left-column">

							<!-- 5 KPI CARDS (MATCHING BI IMAGE) -->
							<div class="bi-kpi-row">
								<div class="bi-kpi-card">
									<div class="bi-kpi-top">
										<div class="bi-kpi-icon">
											<svg width="28" height="28" viewBox="0 0 24 24" fill="currentColor">
												<path d="M12 3L2 10h3v10h5v-6h4v6h5V10h3L12 3z" />
											</svg>
										</div>
										<p class="bi-kpi-val" id="impsBal">0</p>
									</div>
									<div class="bi-kpi-label">Wallet Balance</div>
									<div class="bi-kpi-sub">NEFT Bal: <strong id="neftBal">0</strong></div>
								</div>

								<div class="bi-kpi-card">
									<div class="bi-kpi-top">
										<div class="bi-kpi-icon">
											<svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
												<circle cx="12" cy="12" r="9" />
												<circle cx="12" cy="12" r="5" />
												<circle cx="12" cy="12" r="1.5" fill="currentColor" />
											</svg>
										</div>
										<p class="bi-kpi-val">0</p>
									</div>
									<div class="bi-kpi-label">Total Received</div>
									<div class="bi-kpi-sub">Tot.Count: <strong>0</strong></div>
								</div>

								<div class="bi-kpi-card">
									<div class="bi-kpi-top">
										<div class="bi-kpi-icon">
											<svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
												<circle cx="9.5" cy="12" r="5.5" />
												<circle cx="14.5" cy="12" r="5.5" />
											</svg>
										</div>
										<p class="bi-kpi-val">0</p>
									</div>
									<div class="bi-kpi-label">Total Transfer</div>
									<div class="bi-kpi-sub">Tot.Count: <strong>0</strong></div>
								</div>

								<div class="bi-kpi-card">
									<div class="bi-kpi-top">
										<div class="bi-kpi-icon">
											<svg width="28" height="28" viewBox="0 0 24 24" fill="currentColor">
												<rect x="3" y="13" width="5" height="6" rx="1" />
												<rect x="10" y="13" width="5" height="6" rx="1" />
												<rect x="17" y="13" width="4" height="6" rx="1" />
												<rect x="6" y="5" width="5" height="6" rx="1" />
												<rect x="13" y="5" width="5" height="6" rx="1" />
											</svg>
										</div>
										<p class="bi-kpi-val">0.00</p>
									</div>
									<div class="bi-kpi-label">Card Transaction</div>
									<div class="bi-kpi-sub">Tot.Count: <strong>0</strong></div>
								</div>

								<div class="bi-kpi-card">
									<div class="bi-kpi-top">
										<div class="bi-kpi-icon">
											<svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
												<rect x="3" y="5" width="18" height="14" rx="2" />
												<path d="M7 14a5 5 0 0 1 10 0" />
												<path d="M12 14l2.5-3" />
											</svg>
										</div>
										<p class="bi-kpi-val" id="biAchPct">101.0%</p>
									</div>
									<div class="bi-kpi-label">Achievement %</div>
									<div class="bi-kpi-sub">Target Index</div>
								</div>
							</div>

							<!-- 4 BI CHARTS GRID -->
							<div class="bi-charts-layout">
								<!-- Left Tall Chart -->
								<div class="bi-card">
									<h4 class="bi-card-title">Target Met% by Branch</h4>
									<div class="bi-chart-box" style="min-height: 310px;">
										<svg id="biRegionBarsSvg"></svg>
									</div>
								</div>

								<!-- Right Stacked Charts -->
								<div class="bi-right-charts">
									<div class="bi-mid-charts-row">
										<div class="bi-card">
											<h4 class="bi-card-title">Count by Target Status</h4>
											<div class="bi-chart-box">
												<svg id="biDonutSvg"></svg>
											</div>
										</div>

										<div class="bi-card">
											<h4 class="bi-card-title">Disbursement Vs Target by Branch</h4>
											<div class="bi-chart-box">
												<svg id="biGroupedBarsSvg"></svg>
											</div>
										</div>
									</div>

									<div class="bi-card">
										<h4 class="bi-card-title">Variance by Portfolio Category</h4>
										<div class="bi-chart-box" style="min-height: 165px;">
											<svg id="biVarianceLineSvg"></svg>
										</div>
									</div>
								</div>
							</div>

						</div>

						<!-- RIGHT INTERACTIVE SLICER PANEL -->
						<aside class="bi-slicer-panel">
							<div class="bi-slicer-card">
								<div class="bi-slicer-head">
									<span>Year</span>
									<button type="button" class="bi-slicer-clear" data-clear="year" title="Reset Year">Reset</button>
								</div>
								<div class="bi-slicer-grid-3">
									<button type="button" class="bi-pill is-active" data-slicer="year" data-value="2024">2024</button>
									<button type="button" class="bi-pill" data-slicer="year" data-value="2025">2025</button>
									<button type="button" class="bi-pill" data-slicer="year" data-value="2026">2026</button>
								</div>
							</div>

							<div class="bi-slicer-card">
								<div class="bi-slicer-head">
									<span>Month</span>
									<button type="button" class="bi-slicer-clear" data-clear="month" title="Reset Month">Reset</button>
								</div>
								<div class="bi-slicer-grid-4">
									<button type="button" class="bi-pill is-month-active" data-slicer="month" data-value="Jan">Jan</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Feb">Feb</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Mar">Mar</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Apr">Apr</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="May">May</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Jun">Jun</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Jul">Jul</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Aug">Aug</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Sep">Sep</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Oct">Oct</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Nov">Nov</button>
									<button type="button" class="bi-pill" data-slicer="month" data-value="Dec">Dec</button>
								</div>
							</div>

							<div class="bi-slicer-card">
								<div class="bi-slicer-head">
									<span>Branch Region</span>
									<button type="button" class="bi-slicer-clear" data-clear="region" title="Clear Branch">All</button>
								</div>
								<div class="bi-slicer-grid-3">
									<button type="button" class="bi-pill" data-slicer="region" data-value="Central">Central</button>
									<button type="button" class="bi-pill" data-slicer="region" data-value="East">East</button>
									<button type="button" class="bi-pill" data-slicer="region" data-value="North">North</button>
									<button type="button" class="bi-pill" data-slicer="region" data-value="South">South</button>
									<button type="button" class="bi-pill" data-slicer="region" data-value="West">West</button>
								</div>
							</div>

							<div class="bi-slicer-card">
								<div class="bi-slicer-head">
									<span>Target Status</span>
									<button type="button" class="bi-slicer-clear" data-clear="status" title="Clear Status">All</button>
								</div>
								<div class="bi-slicer-grid-2">
									<button type="button" class="bi-pill" data-slicer="status" data-value="Met">Met</button>
									<button type="button" class="bi-pill" data-slicer="status" data-value="Not Met">Not Met</button>
								</div>
							</div>

							<div class="bi-slicer-card">
								<div class="bi-slicer-head">
									<span>Portfolio Category</span>
									<button type="button" class="bi-slicer-clear" data-clear="category" title="Clear Category">All</button>
								</div>
								<div class="bi-slicer-grid-2">
									<button type="button" class="bi-pill" data-slicer="category" data-value="Customer">Customer</button>
									<button type="button" class="bi-pill" data-slicer="category" data-value="Savings">Savings</button>
									<button type="button" class="bi-pill" data-slicer="category" data-value="Policy">Policy</button>
									<button type="button" class="bi-pill" data-slicer="category" data-value="Loan">Loan</button>
									<button type="button" class="bi-pill" data-slicer="category" data-value="Gold">Gold</button>
								</div>
							</div>
						</aside>
					</div>

					<!-- ALL 10 BANKING MODULE CARDS (SAME MODULES & LINKS) -->
					<section class="bi-modules-section">
						<div class="bi-modules-head">
							<h3>Banking Modules Quick Access</h3>
							<span>Customer &bull; Shares &bull; Policy &bull; Savings &bull; Loan</span>
						</div>

						<div class="bi-modules-grid">
							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-teal"><i class="fa fa-users"></i></div>
								<p class="bi-mod-title">Member</p>
								<div class="bi-mod-count" id="memberCount">0</div>
								<div class="bi-mod-actions">
									<a href="findCustomer"><i class="fa fa-eye"></i> View</a>
									<a href="newCustomer"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-lime"><i class="fa fa-share-alt"></i></div>
								<p class="bi-mod-title">Share Issue</p>
								<div class="bi-mod-count" id="shareCount">0</div>
								<div class="bi-mod-actions">
									<a href="shareCertificate"><i class="fa fa-eye"></i> View</a>
									<a href="transferShare"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-orange"><i class="fa fa-line-chart"></i></div>
								<p class="bi-mod-title">Advisor / Collector</p>
								<div class="bi-mod-count" id="advisorCount">0</div>
								<div class="bi-mod-actions">
									<a href="idCardPrinting"><i class="fa fa-eye"></i> View</a>
									<a href="addNewConsultant"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-cyan"><i class="fa fa-file-text"></i></div>
								<p class="bi-mod-title">RD Policy</p>
								<div class="bi-mod-count" id="rdCount">0</div>
								<div class="bi-mod-actions">
									<a href="investmentSearch"><i class="fa fa-eye"></i> View</a>
									<a href="addInvestment"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-teal"><i class="fa fa-calendar-check-o"></i></div>
								<p class="bi-mod-title">Daily Policy</p>
								<div class="bi-mod-count" id="dailyDepositeCount">0</div>
								<div class="bi-mod-actions">
									<a href="investmentSearch"><i class="fa fa-eye"></i> View</a>
									<a href="addInvestment"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-lime"><i class="fa fa-shield"></i></div>
								<p class="bi-mod-title">FD Policy</p>
								<div class="bi-mod-count" id="fixedDepositeCount">0</div>
								<div class="bi-mod-actions">
									<a href="investmentSearch"><i class="fa fa-eye"></i> View</a>
									<a href="addInvestment"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-orange"><i class="fa fa-briefcase"></i></div>
								<p class="bi-mod-title">MIS Policy</p>
								<div class="bi-mod-count" id="misCount">0</div>
								<div class="bi-mod-actions">
									<a href="investmentSearch"><i class="fa fa-eye"></i> View</a>
									<a href="addInvestment"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-cyan"><i class="fa fa-bank"></i></div>
								<p class="bi-mod-title">Savings A/C</p>
								<div class="bi-mod-count" id="savingCount">0</div>
								<div class="bi-mod-actions">
									<a href="searchSavingsAccount"><i class="fa fa-eye"></i> View</a>
									<a href="addSaving"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-teal"><i class="fa fa-money"></i></div>
								<p class="bi-mod-title">Loan</p>
								<div class="bi-mod-count" id="loanCount">0</div>
								<div class="bi-mod-actions">
									<a href="loanSearch"><i class="fa fa-eye"></i> View</a>
									<a href="LoanApplication"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>

							<div class="bi-mod-card">
								<div class="bi-mod-icon bi-bg-lime"><i class="fa fa-object-group"></i></div>
								<p class="bi-mod-title">Group Loan</p>
								<div class="bi-mod-count" id="groupCount">0</div>
								<div class="bi-mod-actions">
									<a href="GroupLoanSearch"><i class="fa fa-eye"></i> View</a>
									<a href="GroupLoanApplication"><i class="fa fa-plus"></i> Add</a>
								</div>
							</div>
						</div>
					</section>

				</div>
			</div>
			<!-- /.content-wrapper -->
			<div class="control-sidebar-bg"></div>
		</div>

		<div id="biSvgTooltip" class="bi-svg-tooltip"></div>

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
		<!-- BI Banking Dashboard Script -->
		<script src="${pageContext.request.contextPath}/js/banking-dashboard.js"></script>
	</form>
</body>
</html>
