package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.entity.Instructor;
import com.entity.InstructorDetail;
import com.utility.HibernateUtility;

public class InstructorDAOImpl implements InstructorDAO {

	@Override
	public void saveInstructor(Instructor instructor) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.save(instructor);
			tx.commit();
			System.out.println("Added Instructor Successfully");
		} catch (Exception e) {
			tx.rollback();
			System.out.println(e);
		}
		session.close();
	}

	@Override
	public void deleteInstructor(int id) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Instructor instructor = session.get(Instructor.class, id);
			if (instructor != null) {
				session.delete(instructor);
				tx.commit();
				System.out.println("Delete Instructor Successful");
			} else {
				System.out.println("Instructor not found. Delete failed.");
			}
		} catch (Exception e) {
			tx.rollback();
			System.out.println(e);
		}
		session.close();

	}

	@Override
	public void updateInstructor(Instructor instructor) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			if (instructor != null) {
				tx = session.beginTransaction();
				session.update(instructor);
				tx.commit();
				System.out.println("Update Instructor Success");
			} else {
				System.out.println("Update Instructor Failed");
			}
		} catch (Exception e) {
			tx.rollback();
			System.out.println(e);
		}
		session.close();
	}

	@Override
	public List<Instructor> getAll() {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		List<Instructor> instructors = null;

		try {
			instructors = session.createQuery("FROM Instructor", Instructor.class).list();
		} catch (Exception e) {
			System.out.println(e);
		} finally {
			session.close();
		}

		return instructors;
	}

	@Override
	public void saveInstructorDetail(InstructorDetail instructordetail) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.save(instructordetail);
			tx.commit();
			System.out.println("InstructorDetail added successfully.");
		} catch (Exception e) {
			tx.rollback();
			System.out.println(e);
		} finally {
			session.close();
		}
	}

	@Override
	public void updateInstructorDetail(InstructorDetail instructordetail) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			if (instructordetail != null) {
				tx = session.beginTransaction();
				session.update(instructordetail);
				tx.commit();
				System.out.println("Update InstructorDetail Successfully");
			} else {
				System.out.println("Update InstructorDetail Failed");
			}
		} catch (Exception e) {
			tx.rollback();
			System.out.println(e);
		}
		session.close();
	}

	@Override
	public void deleteInstructorDetail(int id) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			InstructorDetail instructorDetail = session.get(InstructorDetail.class, id); // Fetch entity
			if (instructorDetail != null) {
				session.delete(instructorDetail); // Delete fetched entity
				tx.commit();
				System.out.println("Delete Successful InstructorDetail");
			} else {
				System.out.println("InstructorDetail not found. Delete failed.");
			}
		} catch (Exception e) {
			tx.rollback();
			System.out.println(e);
		}
		session.close();
	}

	@Override
	public List<InstructorDetail> getAllInstDetail() {

		return null;
	}

	@Override
	public Instructor getInstructorById(int id) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();

		Instructor inst = (Instructor) session.get(Instructor.class, id);
		return inst;
	}

}
