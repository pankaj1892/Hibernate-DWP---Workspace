package com.dao;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.model.Cheque;
import com.model.CreditCard;
import com.model.Payment;
import com.utility.HibernateUtility;

public class PaymentDAOImpl implements PaymentDAO {

	@Override
	public int saveCheque(Cheque cheque) {
		int i = 0;
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.save(cheque);

			tx.commit();

			i = 1;
			session.close();
			System.out.println("Cheque Transaction Added Succes ! ! !");

		} catch (Exception e) {

		}
		return i;
	}

	@Override
	public int saveCreditCard(CreditCard card) {
		int i = 0;
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			session.save(card);

			tx.commit();

			i = 1;
			session.close();
			System.out.println("Credit Card Transaction Added Succes ! ! !");

		} catch (Exception e) {

		}
		return i;
	}

	@Override
	public int updateCheque(Payment payment, Cheque cheque) {
		int i = 0;
		SessionFactory factoey = HibernateUtility.getSessionFactory();

		Session session = factoey.openSession();
		try {
			Transaction tx = session.beginTransaction();

			Cheque cheque1 = (Cheque) session.get(Cheque.class, cheque.getId());

			if (cheque != null) {
				cheque1.setChNo(cheque.getChNo());
				cheque1.setChType(cheque.getChType());

				tx.commit();
				i = 1;
				System.out.println("Update Success...");
				session.close();
			}
		} catch (Exception e) {
			System.out.println("PaymentDAOPImpl updateCard " + e);
		}

		return i;
	}

	@Override
	public int updateCreditCard(Payment payment, CreditCard card) {
		int i = 0;
		SessionFactory factoey = HibernateUtility.getSessionFactory();

		Session session = factoey.openSession();
		try {
			Transaction tx = session.beginTransaction();

			CreditCard card1 = (CreditCard) session.get(CreditCard.class, card.getId());

			if (card != null) {
				card1.setCCNo(null);
				card1.setCardType(card.getCardType());
				tx.commit();

				i = 1;
				System.out.println("Update Success...");
				session.close();
			}
		} catch (Exception e) {
			System.out.println("PaymentDAOPImpl updateCard " + e);
		}
		return i;
	}

	@Override
	public int deletePayment(Integer id) {
		int i = 0;
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();

		Transaction tx = null;
		try {
			tx = session.beginTransaction();
			Payment payment = (Payment) session.get(Payment.class, id);

			if (payment != null) {
				session.delete(payment);
				tx.commit();
				i = 1;
			}

		} catch (Exception e) {
			System.out.println("PaymentDAOPImpl updateCard " + e);
		}
		return i;
	}

	@Override
	public Payment showCreditCard(Integer id) {
		Payment payment = new Payment();
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();

		payment = (Payment) session.get(Payment.class, id);

		if (payment != null) {
			return payment;

		} else {
			return null;
		}
	}

	@Override
	public List<Payment> listOfAllPayment() {
		List<Payment> list = new ArrayList<>();
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();

		Query query = session.createQuery("from Payment", Payment.class);

		list = query.list();

		if (list != null) {
			return list;
		} else {
			return null;
		}

	}

	@Override
	public List<CreditCard> listOfAllCreditCard() {
		List<CreditCard> list = new ArrayList<>();
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();

		Query query = session.createQuery("from Payment", Payment.class);

		list = query.list();

		if (list != null) {
			return list;
		} else {
			return null;
		}

	}

	@Override
	public List<Cheque> listOfAllCheque() {
		List<Cheque> list = new ArrayList<>();
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();

		Query query = session.createQuery("from Payment", Payment.class);

		list = query.list();

		if (list != null) {
			return list;
		} else {
			return null;
		}

	}

}
