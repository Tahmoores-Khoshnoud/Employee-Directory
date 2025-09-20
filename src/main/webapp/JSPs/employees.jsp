 <%@page import="java.util.List"%>
<%@page import="ca.bcit.comp3601.webapp.employee.domain.Employee"%>

 
<div class="segment">
	 <div class="head">
		<h2>Employees List</h2>
	</div>
	<div>
		<table>
			<TR>
				<TH>ID</TH>
				<TH>First Name</TH>
				<TH>Last Name</TH>
				<TH>DOB</TH>
			</TR>
			<%
			List<Employee> employees =  (List<Employee>) request.getSession().getAttribute("employees");
			for ( Employee emp: employees ){
				out.println( "<TR><td>" + emp.getId() + "</td>");
				out.println( "<td>" +emp.getFirstName() + "</td>" );
				out.println( "<td>" +emp.getLastName() + "</td>" );
				out.println( "<td>" +emp.getDob() + "</td></TR>" );
			}
			%>

		</table>
	</div>
</div>