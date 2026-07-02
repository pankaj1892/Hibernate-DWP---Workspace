package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.Employee;
import com.service.EmployeeService;
import com.service.EmployeeServiceImpl;

@WebServlet("/AddEmployeeServlet")
public class AddEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private EmployeeService service;

	@Override
	public void init() throws ServletException {
		service = new EmployeeServiceImpl();
	}

	public AddEmployeeServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		double salary = Double.parseDouble(request.getParameter("salary"));

		RequestDispatcher rs = request.getRequestDispatcher("readEmployee.jsp");
		Employee emp = new Employee(id, name, salary);

		int res = service.addEmployee(emp);
		if (res > 0) {
			out.print("<h2> Success added employee</h2>");
			rs.include(request, response);
		} else {
			out.print("<h2> do not  added employee...</h2>");

		}

	}

}
