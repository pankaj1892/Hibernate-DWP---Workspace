package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.model.Cheque;
import com.service.PaymentService;
import com.service.PaymentServiceImpl;

@WebServlet("/AddChequeServlet")
public class AddChequeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private PaymentService service;

	@Override
	public void init() throws ServletException {
		service = new PaymentServiceImpl();
	}

	public AddChequeServlet() {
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
		Integer chNo = Integer.parseInt(request.getParameter("chequeNo"));
		String chType = request.getParameter("chequety");

		Cheque cheque = new Cheque(id, date, amt, chNo, chType);
		int res = service.addCheque(cheque);
		if (res > 0) {
			out.print("<h2>Cheque Added </h2>");
		} else {

			out.print("<h2>Cheque not Added </h2>");
		}

	}

}
