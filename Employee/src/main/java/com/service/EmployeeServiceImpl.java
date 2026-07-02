package com.service;

import java.util.List;

import com.dao.EmployeeDAO;
import com.dao.EmployeeDAOImpl;
import com.entity.Employee;

public class EmployeeServiceImpl implements EmployeeService {

	EmployeeDAO dao = new EmployeeDAOImpl();

	@Override
	public int addEmployee(Employee emp) {
		return dao.insertEmployee(emp);

	}

	@Override
	public int deleteEmployee(int id) {
		return dao.deleteEmployee(id);
	}

	@Override
	public int modifyEmployee(Employee emp) {
		return dao.updateEmployee(emp);
	}

	@Override
	public Employee showEmployee(int id) {
		Employee emp = dao.readEmployee(id);
		return emp;
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> elist = dao.readAllEmployee();
		return elist;
	}

}
