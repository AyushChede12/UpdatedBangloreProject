<%@ page import="java.util.List"%>
<%@ page import="com.society.application.model.Member"%>
<jsp:include page="../header.jsp" />
<bodys class="skin-blue sidebar-mini"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">

	<!-- <script type="text/javascript">
		//<![CDATA[
		var theForm = document.forms['form1'];
		if (!theForm) {
			theForm = document.form1;
		}
		function __doPostBack(eventTarget, eventArgument) {
			if (!theForm.onsubmit || (theForm.onsubmit() != false)) {
				theForm.__EVENTTARGET.value = eventTarget;
				theForm.__EVENTARGUMENT.value = eventArgument;
				theForm.submit();
			}
		}

		function callback() {
			var branchName = document.getElementById("branchName");
			var fDate = document.getElementById("fDate");
			var tDate = document.getElementById("tDate");
			var memberName = document.getElementById("memberName");
			var memberCode = document.getElementById("memberCode");
			var mobile = document.getElementById("mobile");
			var aadharno = document.getElementById("aadharno");
			var pan = document.getElementById("pan");
			var input = {
				"branchName" : branchName.value,
				"fDate" : fDate.value,
				"tDate" : tDate.value,
				"memberName" : memberName.value,
				"memberCode" : memberCode.value,
				"mobile" : mobile.value,
				"aadharno" : aadharno.value,
				"pan" : pan.value
			}
			$
					.ajax({
						type : "post",
						contentType : "application/json",
						data : JSON.stringify(input),
						url : 'getSerachMember',
						asynch : false,
						success : function(data) {
							for (var i = 0; i < data.length; i++) {
								document.getElementById("slNo").innerHTML = data[i].id;
								document.getElementById("mumberCode").innerHTML = data[i].id;
								document.getElementById("memberNameD").innerHTML = data[i].memberName;
								document.getElementById("gender").innerHTML = data[i].gender;
								document.getElementById("doj").innerHTML = data[i].dob;
								document.getElementById("aadharNo").innerHTML = data[i].aadharNo;
								document.getElementById("panNo").innerHTML = data[i].pan;
								document.getElementById("phoneNo").innerHTML = data[i].phoneno;
								document.getElementById("nominee").innerHTML = data[i].nomineeName;
								document.getElementById("status").innerHTML = data[i].status;
							}
						},
						error : function() {
							alert("Device control failed");
						}
					});
		}

		//]]>
	</script> -->

	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
		<!-- Header Start-->
		<jsp:include page="../menu.jsp" />
		<!-- Header End -->
		<!-- Left side column. contains the logo and sidebar -->
		<!-- Aside Menu Start-->
		<jsp:include page="../asideMenu.jsp" />
		<!-- Aside Menu end -->
		
		<!-- <script type="text/javascript">
			//<![CDATA[
			Sys.WebForms.PageRequestManager._initialize('ctl00$ScriptManager1',
					'form1', [], [], [], 90, 'ctl00');
			//]]>
		</script> -->
		
		
		<!-- Content Wrapper. Contains page content -->
		<div class="content-wrapper" style="min-height: 1105.75px;">
			<section class="content-header">
				<h1 id="ContentPlaceHolder1_IdHeader">
					<b>CUSTOMER MODULE</b>
				</h1>
				<h5 style="margin-left: 18px;">SEARCH CUSTOMER</h5>
				<ol class="breadcrumb">
					<li><a href="Home.html"><i class="fa fa-dashboard"></i>
							Home</a></li>
					<li><a href="#">Dashboard</a></li>
					<li class="active">Search Member</li>
				</ol>
			</section>
			<section class="content">
				<div class="row">
					<div class="col-md-12">
						<div class="form-container" >
						<div class="box-header">
						<h3 class="box-title">SEARCH BOX</h3>
						</div>
						<div class="box-body form-horizontal">

							<div class="row four-field-row">

								<div class="col-md-3">
									<label class="col-sm-4 control-label">BRANCH :</label>
									<div class="col-sm-8">
										<select name="branchName" id="branchName" class="form-control"
											style="width: 100%;">
											<option selected="selected" value="">---SELECT BRANCH---</option>
										</select>
									</div>
								</div>

								<div class="col-md-3">
									<label class="col-sm-4 control-label">FROM DATE :</label>
									<div class="col-sm-8">
										<div class="input-group date">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="fromDate" type="date" id="fromDate"
												class="form-control"
												data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
												data-mask="" style="text-transform: uppercase;" />
										</div>
									</div>
								</div>

								<div class="col-md-3">
									<label class="col-sm-4 control-label">TO DATE :</label>
									<div class="col-sm-8">
										<div class="input-group date">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="toDate" type="date" id="toDate"
												class="form-control"
												data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
												data-mask="" style="text-transform: uppercase;" />
										</div>
									</div>
								</div>

								<div class="col-md-3">
									<label class="col-sm-4 control-label">CUSTOMER NAME :</label>
									<div class="col-sm-8">
										<input name="customerName" type="text" id="customerName"
											class="form-control" Placeholder="ENTER CUSTOMER NAME"
											autocomplete="off" style="text-transform: uppercase;"/>
									</div>
								</div>
							</div>


							<div class="row four-field-row">

								<div class="col-md-3">
									<label class="col-sm-4 control-label">CUSTOMER ID. :</label>
									<div class="col-sm-8">
										<input name="customerId" type="text" id="customerId" class="form-control"
											Placeholder="ENTER CUSTOMER ID." autocomplete="off" style="text-transform: uppercase;"/>
									</div>
								</div>

								<!-- <div class="col-md-3">
									<label class="col-sm-4 control-label">MOBILE NO. :</label>
									<div class="col-sm-8">
										<input name="mobile" type="text" id="mobile"
											class="form-control" Placeholder="ENTER MOBILE NO."
											autocomplete="off" style="text-transform: uppercase;"/>
									</div>
								</div>

								<div class="col-md-3">
									<label class="col-sm-4 control-label">AADHAR NO. :</label>
									<div class="col-sm-8">
										<input name="aadharno" type="text" id="aadharno"
											class="form-control" Placeholder="ENTER AADHAR NO."
											autocomplete="off" style="text-transform: uppercase;"/>
									</div>
								</div>

								<div class="col-md-3">
									<label class="col-sm-4 control-label">CUSTOMER NO. :</label>
									<div class="col-sm-8">
										<input name="clientNo" type="text" id="clientNo"
											class="form-control" Placeholder="ENTER CUSTOMER NO."
											autocomplete="off" style="text-transform: uppercase;"/>
									</div>
								</div> -->
							</div>

							<div class="text-center">
                                          <button type="button" id="btnSearch" class="btn btn-success">
                                                   <span class="fa fa-search"></span> SEARCH
                                                  </button>
                            </div>
						</div>
						
						
						<div style="box-shadow: none; overflow: auto !important;">
								<div class="box-header">
								<h3 class="box-title">SEARCH RESULT</h3>
								</div>
								
							<div class="form-container table-responsive" id="branchTable">
								<div class="box-body">
									<table
										class="table table-bordered table-hover table-striped custom-table datatable">
										<thead>
											<tr>
												<th>SL No</th>
												<th>CUSTOMER ID</th>
												<th>CUSTOMER NAME</th>
												<th>REGISTRATION DATE</th>
												<th>ADDRESS</th>
												<th>MOBILE NO</th>
												<th>AADHAR NO</th>
												<th>NOMINEE NAME</th>
												<th>NOMINEE MOBILE NO.</th>
												
											</tr>
										</thead>
										<tbody id="findCustomerTableBody">
											<!-- dynamic rows -->
										</tbody>
									</table>

								</div>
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
	<!-- Bootstrap 3.3.7 -->
	<script src="bower_components/bootstrap/dist/js/bootstrap.min.js"></script>
	
	<!-- InputMask -->
	<!-- <script src="plugins/input-mask/jquery.inputmask.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
	<script src="plugins/input-mask/jquery.inputmask.extensions.js"></script>
	 -->
	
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
<!-- 	<script src="plugins/iCheck/icheck.min.js"></script> -->
	<!-- FastClick -->
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<!-- AdminLTE App -->
	<script src="${pageContext.request.contextPath}/js/adminlte.min.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="${pageContext.request.contextPath}/js/demo.js"></script>
	<!-- <script src="${pageContext.request.contextPath}/js/memberSection.js"></script>
	 -->
	<script src="${pageContext.request.contextPath}/js/customer_module/findCustomer.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>

</body>
<!-- Dk/Admin/SearchMember.aspx EDB D 09:26:56 GMT -->
</html>