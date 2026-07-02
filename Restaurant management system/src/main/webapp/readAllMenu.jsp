<%@page import="com.entity.MenuItem"%>
<%@page import="java.util.List"%>
<%@page import="com.service.MenuItemServiceImpl"%>
<%@page import="com.service.MenuItemService"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Menu List</title>
  <link rel="stylesheet" href="css/form.css">
</head>
<body>
    <%
    // Initialize service properly
    MenuItemService service = new MenuItemServiceImpl();
    List<MenuItem> menuList = null;

    try {
        menuList = service.showAllMenuItem();
        request.setAttribute("list", menuList);
    } catch (Exception e) {
        out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        e.printStackTrace();
    }
    %>

    <c:choose>
        <c:when test="${empty requestScope.list}">
            <p>No menu items found.</p>
        </c:when>
        <c:otherwise>
            <table id="Menu">
                <tr>
                    <th>Menu Id</th>
                    <th>Item Name</th>
                    <th>Price</th>
                    <th>DELETE</th>
                    <th>UPDATE</th>
                </tr>
                <c:forEach var="menu" items="${requestScope.list}">
                    <tr>
                        <td><c:out value="${menu.menuId}" /></td>
                        <td><c:out value="${menu.name}" /></td>
                        <td><c:out value="${menu.price}" /></td>
                        <td><a href="DeleteMenuItemServlet?id=${menu.menuId}">DELETE</a></td>
                        <td><a href="updateMenuItem.jsp?id=${menu.menuId}">UPDATE</a></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</body>
</html>
