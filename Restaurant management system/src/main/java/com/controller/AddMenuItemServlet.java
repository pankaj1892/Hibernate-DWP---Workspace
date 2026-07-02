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

@WebServlet("/AddMenuItemServlet")
public class AddMenuItemServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static MenuItemService ms;

	@Override
	public void init() throws ServletException {
		ms = new MenuItemServiceImpl();
	}

	public AddMenuItemServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			int id = Integer.parseInt(request.getParameter("menuId"));
			String name = request.getParameter("name");
			double price = Double.parseDouble(request.getParameter("price"));

			MenuItem menu = new MenuItem(id, name, price);
			RequestDispatcher rd = request.getRequestDispatcher("readAllMenu.jsp");
			int res = ms.addMenuItem(menu);

			if (res > 0) {

				out.print("Menu Item added Success..");
				rd.include(request, response);
			} else {
				out.print("Menu Item is not added..");
			}

		} catch (Exception e) {
			out.print("AddMenuItemServlet... " + e);
		}

	}

}
