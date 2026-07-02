package com.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.entity.Employee;

import com.utility.HibernatUtility;

public class EmployeeDAOImpl implements EmployeeDAO {

	@Override
	public int insertEmployee(Employee emp) {
		int i = 0;
		SessionFactory factory = HibernatUtility.getSessionFactory();

		Session session = factory.openSession();

		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.save(emp);
			tx.commit();
			System.out.println("added success");
			i = 1;
			return i;
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			throw e;

		} finally {
			session.close();
		}

	}

	@Override
	public int deleteEmployee(int id) {
		int i = 0;
		SessionFactory factory = HibernatUtility.getSessionFactory();

		Session session = factory.openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Employee emp = (Employee) session.get(Employee.class, id);
			if (emp != null) {

				session.delete(emp);
				tx.commit();
				System.out.println("Delete data Success  ");
				i = 1;
				return i;
			} else {
				System.out.println("Not Existed Data In database");
				i = 0;
			}
		} catch (Exception e) {
			System.out.println("EmployeeDAOImpl deleteEmployee... " + e);
		}
		session.close();
		return i;

	}

	@Override
	public int updateEmployee(Employee emp) {
		int i = 0;
		SessionFactory factory = HibernatUtility.getSessionFactory();
		Session session = factory.openSession();

		Employee emp1 = (Employee) session.get(Employee.class, emp.getId());

		if (emp1 != null) {
			emp1.setName(emp.getName());
			emp1.setSalary(emp.getSalary());
			Transaction tx = session.beginTransaction();

			session.update(emp1);

			tx.commit();
			System.out.println("Update Success...");
			i = 1;

		} else {
			System.out.println("Id Not Found");
			i = 0;
		}
		session.close();
		return i;

	}

	@Override
	public Employee readEmployee(int id) {

		SessionFactory factory = HibernatUtility.getSessionFactory();
		Session session = factory.openSession();
		Employee emp = (Employee) session.get(Employee.class, id);
		if (emp != null) {
			return emp;
		}
		return null;
	}

	@Override
	public List<Employee> readAllEmployee() {
		List<Employee> eList = new ArrayList<>();

		SessionFactory factory = HibernatUtility.getSessionFactory();

		Session session = factory.openSession();
		Query query = session.createQuery("From Employee", Employee.class);

		eList = query.list();

		if (eList != null) {
			return eList;

		} else {
			System.out.println("No Data found..");
		}
		return eList;

	}

}
