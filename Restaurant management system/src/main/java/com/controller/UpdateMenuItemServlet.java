package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.entity.MenuItem;
import com.service.MenuItemService;
import com.service.MenuItemServiceImpl;

@WebServlet("/UpdateMenuItemServlet")
public class UpdateMenuItemServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private MenuItemService service;

	@Override
	public void init() throws ServletException {
		service = new MenuItemServiceImpl();
	}

	public UpdateMenuItemServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		double price = Double.parseDouble(request.getParameter("price"));

		MenuItem menu = new MenuItem(id, name, price);
		RequestDispatcher rd = request.getRequestDispatcher("readAllMenu.jsp");

		int res = service.modifyMenuItem(menu);
		if (res > 0) {
			out.print("Success Update");
			rd.include(request, response);
		} else {
			out.print("Do not Update");
		}
	}

}
