package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.entity.Instructor;
import com.utility.HibernateUtility;

public class InstructorDAOImpl implements InstructorDAO {

	@Override
	public void save(Instructor instr) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();

			session.save(instr);
			tx.commit();
		} finally {
			session.close();
		}

	}

	@Override
	public Instructor findById(int id) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Instructor instructor = null;
		try {
			session.beginTransaction();
			instructor = session.get(Instructor.class, id);
			session.getTransaction().commit();
		} finally {
			session.close();
		}
		return instructor;
	}

	@Override
	public List<Instructor> findAll() {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		List<Instructor> instructors;
		try {
			session.beginTransaction();
			instructors = session.createQuery("from Instructor", Instructor.class).getResultList();
			session.getTransaction().commit();
		} finally {
			session.close();
		}
		return instructors;
	}

	@Override
	public void update(Instructor instructor) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		try {
			session.beginTransaction();
			Instructor existingInstructor = session.get(Instructor.class, instructor.getId());

			if (existingInstructor != null) {
				if (instructor.getFirstName() != null)
					existingInstructor.setFirstName(instructor.getFirstName());
				if (instructor.getLastName() != null)
					existingInstructor.setLastName(instructor.getLastName());
				if (instructor.getEmail() != null)
					existingInstructor.setEmail(instructor.getEmail());

				session.merge(existingInstructor); // Update in the database
				session.getTransaction().commit();
				System.out.println("Instructor updated successfully!");
			} else {
				System.out.println("Instructor not found!");
			}
		} finally {
			session.close();
		}
	}

	@Override
	public void delete(int id) {
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		try {
			session.beginTransaction();
			Instructor instructor = session.get(Instructor.class, id);
			if (instructor != null) {
				session.remove(instructor);
			}
			session.getTransaction().commit();
		} finally {
			session.close();
		}
	}
}
