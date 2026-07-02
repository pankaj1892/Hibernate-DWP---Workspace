package com.dao;

import java.util.List;

import com.entity.Instructor;
import com.entity.InstructorDetail;

public interface InstructorDAO {
	void saveInstructor(Instructor instructor);

	void deleteInstructor(int id);

	void updateInstructor(Instructor instructor);

	List<Instructor> getAll();

	void saveInstructorDetail(InstructorDetail instructordetail);

	void updateInstructorDetail(InstructorDetail instructordetail);

	void deleteInstructorDetail(int id);

	List<InstructorDetail> getAllInstDetail();
	Instructor getInstructorById(int id);
}
