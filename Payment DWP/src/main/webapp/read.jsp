<%@page import="com.model.Cheque"%>
<%@page import="com.model.CreditCard"%>
<%@page import="com.model.Payment"%>
<%@page import="java.util.List"%>
<%@page import="com.service.PaymentServiceImpl"%>
<%@page import="com.service.PaymentService"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%!PaymentService service;

	public void init() throws ServletException {
		service = new PaymentServiceImpl();
	}%>
	<%
	List<Payment> payment = service.readOfAllPayment();
	List<CreditCard> card = service.readOfAllCreditcard();
	List<Cheque> cheque = service.readOfAllCheque();

	request.setAttribute("list", payment);
	%>
	<table id="Payment" border="1px">

		<tr>
			<th>Payment Id</th>
			<th>Date</th>
			<th>Amount</th>

			<th>Delete</th>
			<th>Update</th>
		</tr>

		<c:forEach var="pay" items="${requestScope.list}">
			<tr>
				<td><c:out value="${pay.id}"></c:out></td>
				<td><c:out value="${pay.payDate}"></c:out></td>
				<td><c:out value="${pay.amt}"></c:out></td>

				<td><a href="DeleteChequeServlet?id=${pay.id}">DELETE</a></td>
				<td><a href="updateCheque.jsp?id=${pay.id}">UPDATE</a></td>
			</tr>
		</c:forEach>
	</table>

	<table id="Payment" border="1px">

		<tr>
			<th>Payment Id</th>
			<th>Date</th>
			<th>Amount</th>

			<th>Delete</th>
			<th>Update</th>
		</tr>


		<%
		for (CreditCard c1 : card) {
		%><tr>
			<td><%=c1.getCCNo()%></td>
			<td><%=c1.getCardType()%></td>
			<td><a href="DeleteCreditCardServlet?id=${pay.id}">DELETE</a></td>
			<td><a href="updateCreditCard.jsp?id=${pay.id}">UPDATE</a></td>

		</tr>

		<%
		}
		%>
	</table>

</body>
</html>