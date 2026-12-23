<%@ page import="java.util.List"%>
<%@ page import="com.society.application.model.Member"%>
<jsp:include page="../header.jsp" />
<body class="skin-blue sidebar-mini"
	onload="reportDataFetchinDropDown();"
	style="height: auto; min-height: 100%; background-color: rgba(36, 105, 92, 0.15);"
	cz-shortcut-listen="true">

	<script type="text/javascript">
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
			var input = {
				"branchName" : branchName.value,
				"fDate" : fDate.value,
				"tDate" : tDate.value
			}
			$
					.ajax({
						type : "post",
						contentType : "application/json",
						data : JSON.stringify(input),
						url : 'getMemberReport',
						asynch : false,
						success : function(data) {
							for (var i = 0; i < data.length; i++) {
								document.getElementById("slNo").innerHTML = data[i].id;
								document.getElementById("mumberCode").innerHTML = data[i].id;
								document.getElementById("memberName").innerHTML = data[i].memberName;
								document.getElementById("cspCode").innerHTML = data[i].branchName;
								document.getElementById("doj").innerHTML = data[i].dob;
								document.getElementById("relative").innerHTML = data[i].relativeName;
								document.getElementById("address").innerHTML = data[i].address;
								document.getElementById("mobile").innerHTML = data[i].phoneno;
								document.getElementById("aadharNo").innerHTML = data[i].aadharNo;
								document.getElementById("pan").innerHTML = data[i].pan;
							}
						},
						error : function() {
							alert("Device control failed");
						}
					});
		}

		//]]>
	</script>
	<div
		style="height: auto; min-height: 100%; background: url(dist/img/back.jpg);">
		<!-- Header Start-->
		<jsp:include page="../menu.jsp" />
		<!-- Header End -->
		<!-- Left side column. contains the logo and sidebar -->
		<!-- Aside Menu Start-->
		<jsp:include page="../asideMenu.jsp" />
		<!-- Aside Menu end -->
		<script type="text/javascript">
			//<![CDATA[
			Sys.WebForms.PageRequestManager._initialize('ctl00$ScriptManager1',
					'form1', [], [], [], 90, 'ctl00');
			//]]>
		</script>
		<!-- Content Wrapper. Contains page content -->
		<div class="content-wrapper" style="min-height: 1105.75px;">
			<section class="content-header">
				<h1 id="ContentPlaceHolder1_IdHeader">
					<b>CUSTOMER MODULE</b>
				</h1>
				<h5 style="margin-left: 18px;">CUSTOMER REPORT</h5>
				
			</section>
			<section class="content">
				<div class="row">
					<div class="col-md-12">
						<div class="form-container">
							<div class="box-header">
								<h3 class="box-title">SEARCH BOX</h3>
							</div>
							<div class="box-body form-horizontal">

								<!-- Row 1 -->
								<div class="row four-field-row">

									<div class="col-md-4">

										<label class="col-sm-4 control-label">BRANCH  </label>
										<div class="col-sm-8">
											<select name="branchName"
											id="branchName" class="form-control" style="width: 100%;">
											<option selected="selected" value="">--SELECT BRANCH--</option>
										</select>
										</div>
									</div>

									<div class="col-md-4">

										<label class="col-sm-4 control-label">FROM DATE </label>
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

									<div class="col-md-4">

										<label class="col-sm-4 control-label">TO DATE </label>
										<div class="col-sm-8">
											<div class="input-group date">
											<div class="input-group-addon">
												<i class="fa fa-calendar"></i>
											</div>
											<input name="toDate" type="date" id="toDate"
												class="form-control"
												data-inputmask="&#39;alias&#39;: &#39;dd/mm/yyyy&#39;"
												data-mask="" style="text-transform: uppercase;"/>
										</div>
										</div>
									</div>
							</div>
							<div class="text-center">
								<a id="btnSearch" class="btn btn-success"
									href="javascript:searchThroughSearchBox123();"><span
									class="fa fa-search"></span> SEARCH</a>
							</div>
						</div>
						
						<div style="box-shadow: none; overflow: auto !important;">
							<div class="box-header">
								<h3 class="box-title">SEARCH RESULT</h3>
								<div class="box-tools pull-right">
									<button type="button" id="customerPrintBtn" class="btn btn-primary">
										<i class="fa fa-print"></i> PRINT REPORT
									</button>
								</div>
							</div>
							
							
							<div class="form-container table-responsive" id="branchTable">
								<div class="box-body">
									<!-- ONLY THIS AREA WILL BE PRINTED -->
									<div id="printArea">
										<h3 style="text-align:center; margin: 0 0 12px 0;">CUSTOMER REPORT</h3>
										<table
											class="table table-bordered table-hover table-striped custom-table datatable">
											<thead>
												<tr>
													<th>SL No</th>
													<th>CUSTOMER ID</th>
													<th>CUSTOMER NAME</th>
													<th>REGISTRATION DATE</th>
													<th>ADDRESS</th>
													<th>DOB</th>
													<th>MOBILE NO.</th>
													<th>AADHAR NO.</th>
													<th>PAN NO.</th>
													<th>PRINT</th>
											
												</tr>
											</thead>
											<tbody id="printReportTableBody">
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
	<script src="plugins/timepicker/bootstrap-timepicker.min.js"></script>
	<!-- SlimScroll -->
	<script
		src="bower_components/jquery-slimscroll/jquery.slimscroll.min.js"></script>
	<!-- iCheck 1.0.1 -->
	<script src="plugins/iCheck/icheck.min.js"></script>
	<!-- FastClick -->
	<script src="bower_components/fastclick/lib/fastclick.js"></script>
	<!-- AdminLTE App -->
	<script src="dist/js/adminlte.min.js"></script>
	<!-- AdminLTE for demo purposes -->
	<script src="dist/js/demo.js"></script>
	<script src="dist/js/memberSection.js"></script>
	<!-- Select2 -->
	<script src="bower_components/select2/dist/js/select2.full.min.js"></script>

    <script src="dist/js/customer_module/printReport.js"></script>

	<script>
	(function () {
		function printCustomerReport() {
			var printArea = document.getElementById('printArea');
			if (!printArea) {
				alert('Print area not found');
				return;
			}

			// IMPORTANT: JSP file me ${...} template literal use mat karna (JSP EL conflict)
			var printHtml = ''
				+ '<html>'
				+ '<head>'
				+   '<title>Customer Report</title>'
				+   '<style>'
				+     'body { font-family: Arial, sans-serif; padding: 20px; margin: 0; }'
				+     'h2, h3 { text-align: center; margin: 0 0 12px 0; }'
				+     'table { width: 100%; border-collapse: collapse; }'
				+     'th, td { border: 1px solid #000; padding: 6px; font-size: 12px; text-align: left; vertical-align: top; }'
				+     'th { background: #f2f2f2; }'
				+     '@page { size: landscape; margin: 10mm; }'
				+   '</style>'
				+ '</head>'
				+ '<body>'
				+   printArea.innerHTML
				+ '</body>'
				+ '</html>';

			var printWindow = window.open('', '_blank');
			if (!printWindow) {
				alert('Popup blocked. Please allow popups for this site.');
				return;
			}

			printWindow.document.open();
			printWindow.document.write(printHtml);
			printWindow.document.close();
			printWindow.focus();

			setTimeout(function () {
				printWindow.print();
			}, 500);
		}

		document.addEventListener('DOMContentLoaded', function () {
			var btn = document.getElementById('customerPrintBtn');
			if (!btn) return;

			btn.addEventListener('click', function (e) {
				e.preventDefault();
				e.stopPropagation();
				printCustomerReport();
			});
		});
	})();
	</script>
    
</body>
<!-- Dk/Admin/MemberDetailRpt.aspx EDB D 09:26:56 GMT -->
</html>