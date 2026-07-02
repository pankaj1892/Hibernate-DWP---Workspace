package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.EmployeeService;
import com.service.EmployeeServiceImpl;

@WebServlet("/DeleteEmployeeServlet")
public class DeleteEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private EmployeeService service;

	@Override
	public void init() throws ServletException {
		service = new EmployeeServiceImpl();
	}

	public DeleteEmployeeServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			int id = Integer.parseInt(request.getParameter("id"));
			int res = service.deleteEmployee(id);
			RequestDispatcher rs = request.getRequestDispatcher("readEmployee.jsp");
			if (res > 0) {
				out.print("Delete Success ...");

				rs.include(request, response);
			} else {
				out.print("Do not Delete ...");
			}

		} catch (Exception e) {
			out.print("<h1> Delete Employee Servlet " + e + "</h1>");
		}

	}

}
