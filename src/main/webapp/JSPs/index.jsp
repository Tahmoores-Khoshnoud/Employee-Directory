
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>Employee Admin Tool</title>
		<link rel="stylesheet" href="${pageContext.request.contextPath}/admin.css" type="text/css" title="no title" charset="utf-8" />
	</head>
	<body>
		<div class="mdi">
			<div class="columns">
				<div class="column leftcol">
					<!--  Employee Tables  -->
					<jsp:include flush="true" page="/JSPs/employees.jsp"/>
				</div>
				<div class="column rightcol">
						<jsp:include flush="true" page="/admin/addEmployees.jsp" />
						<jsp:include flush="true" page="/JSPs/findEmployee.jsp" />
						<jsp:include flush="true" page="/admin/deleteEmployee.jsp" />
				</div>
				<div class="clear">&#160;</div>
			</div>
		</div>
	</body>
</html>

