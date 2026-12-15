<style>
.bi-navbar-inner {
	display: flex;
	align-items: center;
	justify-content: space-between;
	width: 100%;
	padding: 0 22px 8px;
	min-height: 56px;
}

.bi-navbar-left {
	display: flex;
	align-items: center;
	gap: 12px;
}

.bi-navbar-right {
	display: flex;
	align-items: center;
	gap: 10px;
}

.profile-footer {
	list-style: none;
	margin: 0;
}

.btn-profile-logout {
	display: inline-flex;
	align-items: center;
	gap: 7px;
	padding: 7px 14px;
	background: #ffffff;
	color: #0f5e6b !important;
	font-family: 'Inter', 'Source Sans Pro', sans-serif;
	font-size: 12.5px;
	font-weight: 700;
	text-decoration: none !important;
	border-radius: 10px;
	border: 1px solid rgba(15, 94, 107, 0.16);
	box-shadow: 0 4px 10px rgba(13, 75, 87, 0.08);
	white-space: nowrap;
	transition: all 0.2s ease;
}

.btn-profile-logout i {
	font-size: 14px;
	color: #167380;
}

.btn-profile-logout:hover {
	background: #14717e;
	color: #ffffff !important;
}

.btn-profile-logout:hover i {
	color: #ffffff;
}

.bi-head-icon {
	display: inline-flex;
	align-items: center;
	justify-content: center;
	width: 32px;
	height: 32px;
	border-radius: 10px;
	background: rgba(255, 255, 255, 0.85);
	color: #0f5e6b !important;
	border: 1px solid rgba(15, 94, 107, 0.14);
	text-decoration: none !important;
	transition: all 0.2s ease;
}

.bi-head-icon:hover {
	background: #14717e;
	color: #ffffff !important;
}
</style>
<header class="main-header">
	<nav class="navbar navbar-static-top">
		<div class="bi-navbar-inner">
			<div class="bi-navbar-left">
				<a href="#" class="sidebar-toggle" data-toggle="push-menu" role="button">
					<span class="sr-only">Toggle navigation</span>
				</a>
			</div>

			<div class="bi-header-pill">
				<div class="txt">
					<%
					String userCompanyName = (String) session.getAttribute("userCompanyName");
					String displayCompany = (userCompanyName != null && !userCompanyName.trim().isEmpty())
							? userCompanyName
							: "EQFI NIDHI LIMITED";
					%>
					<%=displayCompany%>
				</div>
			</div>

			<div class="bi-navbar-right">
				<a href="addMemberApproval" class="bi-head-icon" title="Pending Approvals">
					<i class="fa fa-bell-o"></i>
				</a>
				<a href="CompanyDetails" class="bi-head-icon" title="Company Settings">
					<i class="fa fa-cog"></i>
				</a>
				<ul class="nav navbar-nav" style="margin:0;">
					<li class="profile-footer">
						<a id="btnLogout" href="logout" class="btn-profile-logout">
							<i class="fa fa-sign-out"></i>
							<span>Logout</span>
						</a>
					</li>
				</ul>
			</div>
		</div>
	</nav>
</header>
