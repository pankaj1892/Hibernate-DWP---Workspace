package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.model.CreditCard;
import com.service.PaymentService;
import com.service.PaymentServiceImpl;

@WebServlet("/AddCreditCardServlet")
public class AddCreditCardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private PaymentService service;

	@Override
	public void init() throws ServletException {
		service = new PaymentServiceImpl();
	}

	public AddCreditCardServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		Integer id = Integer.parseInt(request.getParameter("id"));
		String d = request.getParameter("date");
		LocalDate date = LocalDate.parse(d);

		Double amt = Double.parseDouble(request.getParameter("amt"));
		Integer ccno = Integer.parseInt(request.getParameter("creditcardNo"));
		String ccty = request.getParameter("creditcardty");

		CreditCard card = new CreditCard(id, date, amt, ccno, ccty);
		int res = service.addCreditCard(card);
		if (res > 0) {
			out.print("<h2>Cheque Added </h2>");
		} else {

			out.print("<h2>Cheque not Added </h2>");
		}

	}

}
