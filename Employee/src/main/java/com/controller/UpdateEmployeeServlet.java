package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.Employee;
import com.service.EmployeeService;
import com.service.EmployeeServiceImpl;

@WebServlet("/UpdateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EmployeeService service;

	@Override
	public void init(ServletConfig config) throws ServletException {
		service = new EmployeeServiceImpl();
	}

	public UpdateEmployeeServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		try {
			int id = Integer.parseInt(request.getParameter("id"));
			String name = request.getParameter("name");
			double salary = Double.parseDouble(request.getParameter("salary"));

			Employee emp = new Employee(id, name, salary);
			RequestDispatcher rd = request.getRequestDispatcher("/readEmployee.jsp");
			int res = service.modifyEmployee(emp);

			if (res > 0) {
				out.print("<h1>" + "SUCCESS ADD!!!" + "</h1>");
				rd.include(request, response);
			} else {
				out.print("<h1>" + "FAILED TO ADD!!!" + "</h1>");

			}
		} catch (Exception e) {

			out.print("<h2>" + e + "</h2>");
		}

	}
}
