<%@page import="com.service.MenuItemServiceImpl"%>
<%@page import="com.service.MenuItemService"%>
<%@page import="com.entity.MenuItem"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="css/form.css">
</head>
<body>
	<%
	int id = Integer.parseInt(request.getParameter("id"));
	MenuItemService service = new MenuItemServiceImpl();

	MenuItem menu = service.showMenuItem(id);

	if (menu != null) {
	%>
	<form action="UpdateMenuItemServlet" method="get">
		ID<input type="text" name="id" value="<%=menu.getMenuId()%>" readonly><br>
		New NAME<input type="text" name="name" value="<%=menu.getName()%>"><br>
		New Price<input type="text" name="price" value="<%=menu.getPrice()%>"><br>
		<input type="submit" value="UPDATE"><br>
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