package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.MenuItemService;
import com.service.MenuItemServiceImpl;

@WebServlet("/DeleteMenuItemServlet")
public class DeleteMenuItemServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private MenuItemService service;

	@Override
	public void init() throws ServletException {
		service = new MenuItemServiceImpl();
	}

	public DeleteMenuItemServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));
		

		int res = service.removeMenuItem(id);
		RequestDispatcher rd = request.getRequestDispatcher("readAllMenu.jsp");
		if (res > 0) {
			out.print("Delete Success");
			rd.include(request, response);
		} else {

			out.print(" not Delete ");
		}
	}

}
