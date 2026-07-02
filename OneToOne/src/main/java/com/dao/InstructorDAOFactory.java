package com.dao;

public class InstructorDAOFactory {
	public static InstructorDAO getInstance() {

		return new InstructorDAOImpl();  
	}
}
