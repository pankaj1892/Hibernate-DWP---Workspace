package com.dao;

import java.util.List;

import com.entity.Instructor;

public interface InstructorDAO {

	void save(Instructor instr);

	Instructor findById(int id);

	List<Instructor> findAll();

	void update(Instructor instr);

	void delete(int id);
}
