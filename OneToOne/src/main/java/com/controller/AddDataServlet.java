package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.classfile.instruction.ArrayLoadInstruction;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.InstructorDAO;
import com.dao.InstructorDAOFactory;
import com.dao.InstructorDAOImpl;
import com.entity.Instructor;
import com.entity.InstructorDetail;

@WebServlet("/AddDataServlet")
public class AddDataServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private InstructorDAO dao;

	@Override
	public void init() throws ServletException {
		dao = new InstructorDAOImpl();

	}

	public AddDataServlet() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			int id = Integer.parseInt(request.getParameter("id"));
			String fName = request.getParameter("fName");
			String lName = request.getParameter("lName");
			String email = request.getParameter("email");
			String channel = request.getParameter("channel");
			String hobby = request.getParameter("hobby");

			Instructor inst = new Instructor();
			inst.setEmail(email);
			inst.setFirstname(fName);
			inst.setLastname(lName);
			inst.setId(id);

			InstructorDetail dinst = new InstructorDetail();
			dinst.setChannel(channel);
			dinst.setHobby(hobby);
			inst.setInstructorDetails(dinst);
			dao.saveInstructor(inst);
		} catch (Exception e) {
			out.print("<h3>" + e + "</h3>");
		}
	}

}
