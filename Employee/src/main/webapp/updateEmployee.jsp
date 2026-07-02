<%@page import="com.service.*"%>
<%@page import="com.entity.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<link rel="stylesheet" href="./css/form.css">
</head>
<body>

	<%
	int id = Integer.parseInt(request.getParameter("id"));

	EmployeeService service = new EmployeeServiceImpl();
	Employee employee = service.showEmployee(id);

	if (employee != null) {
	%>
	<form action="UpdateEmployeeServlet" Method="get">

		ID<input type="text" name="id" value="<%=employee.getId()%>" readonly><br>
		NAME<input type="text" name="name" value="<%=employee.getName()%>"><br>
		SALARY<input type="text" name="salary"
			value="<%=employee.getSalary()%>"><br> <input
			type="submit" value="UPDATE"><br>
	</form>

	<%
	} else {
	%>
	<h2>Record Not Found</h2>

	<%
	}
	%>
</body>
</html>