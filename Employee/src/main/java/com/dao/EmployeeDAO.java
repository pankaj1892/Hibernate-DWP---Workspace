package com.dao;

import java.util.List;

import com.entity.Employee;

public interface EmployeeDAO {
	int insertEmployee(Employee emp);

	int deleteEmployee(int id);

	int updateEmployee(Employee emp);

	Employee readEmployee(int id);

	List<Employee> readAllEmployee();

}
