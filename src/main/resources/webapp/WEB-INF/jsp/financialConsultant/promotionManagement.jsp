<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	onload="selectCodeOfAdvisor(); selectCodeOfAdvisoridPosition(); getBranchName()"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">
	<!--     <form method="post" action="updateColectorPromotion"  modelAttribute="user" id="form1"> -->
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
					<b>FINANCIAL/CONSULTANT</b>
				</h1>
				<h5 style="margin-left: 18px;">PROMOTION MANAGEMENT</h5>
				<!-- <ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Advisor Promotion</li>
				</ol> -->
			</section>
			<section class="content">
				<div class="form-container">
					<div class="box-header ">
						<h3 class="box-title">FINANCIAL CONSULTANT PROMOTION</h3>
					</div>

					<form id="myForm" class="form-horizontal">
						<div class=" box-body">
							<!-- 
							ROW 1
							<div class="row three-col-row" style="margin-top: 15px;">
								<div class="col-md-4">
									<label>Select Code *</label> <select id="id" name="id"
										onchange="fetchBySelectedCode()" class="form-control select2"></select>
								</div>

								<div class="col-md-4">
									<label>Position *</label> <input id="position" name="position"
										readonly class="form-control">
								</div>

								<div class="col-md-4">
									<label>Branch *</label> <input id="branch" name="branch"
										readonly class="form-control">
								</div>
							</div>

							ROW 2
							<div class="row three-col-row" style="margin-top: 15px;">
								<div class="col-md-4">
									<label>Senior Code *</label> <input id="seniorCode"
										name="seniorCode" readonly class="form-control">
								</div>

								<div class="col-md-4">
									<label>Senior Position *</label> <input id="position1"
										name="position1" readonly class="form-control">
								</div>

								<div class="col-md-4">
									<label>Immidiate Sr *</label> <input id="immidiateSr"
										name="immidiateSr" readonly class="form-control">
								</div>
							</div>

							ROW 3
							<div class="row three-col-row" style="margin-top: 15px;">
								<div class="col-md-4">
									<label>Sr. Position *</label> <input id="srPosition"
										name="srPosition" readonly class="form-control">
								</div>

								<div class="col-md-4">
									<label>Immidiate Jr</label> <input id="immidiateJr"
										name="immidiateJr" readonly class="form-control">
								</div>

								<div class="col-md-4">
									<label>Jr. Position</label> <input id="jrPosition"
										name="jrPosition" readonly class="form-control">
								</div>
							</div>

							ROW 4
							<div class="row three-col-row" style="margin-top: 15px;">
								<div class="col-md-4">
									<label>Select Branch *</label> <select id="branchName"
										name="branchName" class="form-control"></select>
								</div>

								<div class="col-md-4">
									<label>New Position *</label> <select id="selectPosition"
										name="selectPosition" class="form-control"></select>
								</div>

								<div class="col-md-4">
									<label>New Senior *</label> <input id="newSenior"
										name="newSenior" class="form-control">
								</div>
							</div>

							ROW 5
							<div class="row three-col-row" style="margin-top: 15px;">
								<div class="col-md-4">
									<label>Senior Name *</label> <input id="seniorName"
										name="seniorName" readonly class="form-control">
								</div>

								<div class="col-md-4">
									<label>Senior Position *</label> <input id="seniorPosition"
										name="seniorPosition" readonly class="form-control">
								</div>
							</div> -->


							<!-- ROW 1 -->
							<div class="row three-col-row" style="margin-top: 15px;">
							<div class="col-md-3">
								<label>SELECT CODE</label> <select id="financialCode"
									name="financialCode" required="required"
									class="form-control selectField" style="height: 30px;">
									<option value="">SELECT CODE</option>
								</select>
							</div>

							<div class="col-md-3">
								<label for="">SELECT BRANCH </label> <input type="text"
									id="Branch" name="branchName" required="required"
									class="form-control selectField"
									style="height: 30px; background-color: #fff;"
									readonly="readonly">
							</div>

							<div class="col-md-3">
								<label>OLD POSITION </label> <input type="text" id="oldPosition"
									name="oldPosition" required="required"
									class="form-control selectField"
									style="height: 30px; background-color: #fff; text-transform: uppercase;"
									readonly="readonly">
							</div>
							<div class="col-md-3">
								<label>NEW POSITION</label> <select id="newPosition"
									name="newPosition" required="required"
									class="form-control selectField" style="height: 30px;">
									<option value="">NEW POSITION</option>
									<option value="L1">L1</option>
									<option value="L2">L2</option>
									<option value="L3">L3</option>
									<option value="L4">L4</option>
									<option value="L5">L5</option>
								</select>
							</div>
						</div>

							<!-- ROW 2 -->
							<div class="row three-col-row" style="margin-top: 15px;">


							<div class="col-md-3">
								<label for="">PROMOTION DATE </label> <input type="date"
									name="promotionDate" id="promotionDate" required="required"
									placeholder="ENTER NEW SENIOR" class="form-control selectField"
									style="height: 30px; background-color: #fff;" />
							</div>

							<div class="col-md-3">
								<label for="">NEW SENIOR CODE </label> <input type="text"
									name="seniorCode" id="newseniorCode" required="required"
									placeholder="ENTER NEW SENIOR "
									class="form-control selectField"
									style="height: 30px; background-color: #fff;" />
							</div>
							<div class="col-md-3">
								<label>SENIOR NAME </label> <input type="text" name="seniorName"
									id="newseniorname" required="required"
									placeholder="ENTER SENIOR NAME "
									class="form-control selectField"
									style="height: 30px; background-color: #fff;" />
							</div>

							<div class="col-md-3">
								<label for="">SENIOR POSITION </label> <input type="text"
									name="seniorPosition" id="newseniorposition"
									required="required" placeholder="ENTER NEW SENIOR POSITION "
									class="form-control selectField"
									style="height: 30px; background-color: #fff;" />
							</div>
						</div>
						</div>


						<div class="box-footer text-center " style="margin-top: 15px;">
							<button type="submit" class="btn btn-success">Update</button>
						</div>
					</form>
				</div>
			</section>
		</div>
		<div class="control-sidebar-bg"></div>
	</div>

	<script>
		$(document).ready(function() {
			$("#myForm").submit(function(e) {
				e.preventDefault(); // prevent default form submit action

				var formData = new FormData($(this)[0]); // create new FormData object from form data
				console.log(formData);

				$.ajax({
					url : "updateThroughSelectedCode",
					type : "POST",
					data : formData,
					processData : false,
					contentType : false,
					success : function(data) {

						alert("Updated Successfully")
						window.location.href = "collectorPromotion";
					},
					error: function(xhr, status, error) {
					    console.log("Status:", status);
					    console.log("Error:", error);
					    console.log("Response:", xhr.responseText);

					    alert(xhr.responseText || error || "Something went wrong");
					}
				});
			});
		});
	</script>


	<!-- AdminLTE App -->
	<script src="dist/js/adminlte.min.js"></script>
	<script src="dist/js/financialConsultant/promotionManagement.js"></script>
	<!-- <script src="bower_components/jquery/dist/jquery.min.js"></script>
	Bootstrap 3.3.7
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	InputMask
	<script src="plugins/input-mask/jquery.inputmask.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.extensions.js"></script>
	date-range-picker
	<script src="bower_components/moment/min/moment.min.js"></script>
	<script
		src="bower_components/bootstrap-daterangepicker/daterangepicker.js"></script>
	bootstrap datepicker
	<script
		src="bower_components/bootstrap-datepicker/dist/js/bootstrap-datepicker.min.js"></script>
	bootstrap color picker
	<script
		src="bower_components/bootstrap-colorpicker/dist/js/bootstrap-colorpicker.min.js"></script>
	bootstrap time picker
	<script src="plugins/timepicker/bootstrap-timepicker.min.js"></script>
	SlimScroll
	<script
		src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	iCheck 1.0.1
	<script src="plugins/iCheck/icheck.min.js"></script>
	FastClick
	<script src="bower_components/fastclick/lib/fastclick.js"></script>

	AdminLTE for demo purposes
	<script src="dist/js/demo.js"></script>
	<script src="dist/js/AdvisorTeamCollection.js"></script>
	Select2
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>
	</form> -->
</body>
</html>