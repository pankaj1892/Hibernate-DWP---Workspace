package com.service;

import java.util.List;

import com.entity.Employee;

public interface EmployeeService {

	int addEmployee(Employee emp);

	int deleteEmployee(int id);

	int modifyEmployee(Employee emp);

	Employee showEmployee(int id);

	public List<Employee> getAllEmployee();
}
