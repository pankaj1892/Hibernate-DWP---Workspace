package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.Employee;
import com.service.EmployeeService;
import com.service.EmployeeServiceImpl;

@WebServlet("/GetEmployeeservlet")
public class GetEmployeeservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private EmployeeService service;

	@Override
	public void init(ServletConfig config) throws ServletException {
		service = new EmployeeServiceImpl();
	}

	public GetEmployeeservlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		try {
			int id = Integer.parseInt(request.getParameter("id"));

			Employee emp = service.showEmployee(id);
			if (emp != null) {
				out.print(emp);
			} else {
				out.print("<h2>Employee not found..</h2>");
			}
		} catch (Exception e) {
			out.print("<h1> GetEmployeeServlet " + e + "</h1>");
		}
	}

}
