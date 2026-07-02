<%@page import="com.service.EmployeeServiceImpl"%>
<%@page import="com.service.EmployeeService"%>
<%@page import="com.entity.*"%>
<%@page import="java.util.List"%>
<%@page import="com.dao.*"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<link rel="stylesheet" href="css/table.css">
<title>Insert title here</title>
</head>
<body>

	<%!EmployeeService service;

	public void init() throws ServletException {
		service = new EmployeeServiceImpl();
	}%>


	<%
	List<Employee> empList = service.getAllEmployee();

	request.setAttribute("list", empList);
	%>

	<table id="employee">

		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Salary</th>
			<th>DELETE</th>
			<th>UPDATE</th>
		</tr>

		<c:forEach var="emp" items="${requestScope.list}">

			<tr>
				<td><c:out value="${emp.id}"></c:out></td>
				<td><c:out value="${emp.name}"></c:out></td>
				<td><c:out value="${emp.salary}"></c:out></td>
				<td><a href="DeleteEmployeeServlet?id=${emp.id}">DELETE</a></td>
				<td><a href="updateEmployee.jsp?id=${emp.id}">UPDATE</a></td>


			</tr>

		</c:forEach>
	</table>