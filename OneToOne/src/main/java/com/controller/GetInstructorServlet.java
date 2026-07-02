package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import com.dao.InstructorDAO;
import com.dao.InstructorDAOImpl;
import com.entity.Instructor;

@WebServlet("/GetInstructorServlet")
public class GetInstructorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private InstructorDAO dao;

	@Override
	public void init() throws ServletException {
		dao = new InstructorDAOImpl();
	}

	public GetInstructorServlet() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt("id");

		Instructor inst = dao.getInstructorById(id);

		out.print(inst);

	}

}
