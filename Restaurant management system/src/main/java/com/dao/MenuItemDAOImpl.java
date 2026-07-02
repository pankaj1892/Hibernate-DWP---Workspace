package com.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import com.entity.MenuItem;
import com.utility.HibernateUtility;

public class MenuItemDAOImpl implements MenuItemDAO {

	@Override
	public int insertMenuItem(MenuItem menu) {
		int i = 0;
		try (SessionFactory fatory = HibernateUtility.getSessionFactory(); Session session = fatory.openSession()) {

			Transaction tx = null;
			try {
				tx = session.beginTransaction();
				session.save(menu);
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

		} catch (Exception e) {
			System.out.println("MenuItemDAOImpl InsertMenuItem... " + e);
		}
		return i;
	}

	@Override
	public int deleteMenuItem(int menuId) {
		int i = 0;
		try (SessionFactory factory = HibernateUtility.getSessionFactory(); Session session = factory.openSession()) {

			Transaction tx = null;
			try {
				MenuItem menu = (MenuItem) session.get(MenuItem.class, menuId);

				if (menu != null) {
					tx = session.beginTransaction();
					session.delete(menu);
					tx.commit();
					System.out.println("Delete data Success  ");
					i = 1;
				} else {
					System.out.println("Not Existed Data In database");
					i = 0;
				}
			} catch (Exception e) {
				if (tx != null) {
					tx.rollback();
					throw e;
				}
			} finally {
				session.close();
			}
		} catch (Exception e) {
			System.out.println("MenuItemDAOImpl deleteMenuItem..." + e);
		}
		return i;
	}

	@Override
	public int updateMenuItem(MenuItem menu) {
		int i = 0;
		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();

		MenuItem menu1 = (MenuItem) session.get(MenuItem.class, menu.getMenuId());

		if (menu1 != null) {
			menu1.setName(menu.getName());
			menu1.setPrice(menu.getPrice());
			Transaction tx = session.beginTransaction();
			session.update(menu1);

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
	public MenuItem getMenuItem(int menuId) {

		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();
		MenuItem menu = (MenuItem) session.get(MenuItem.class, menuId);
		if (menu != null) {
			return menu;
		}
		session.close();
		return null;
	}

	@Override
	public List<MenuItem> getAllMenuItems() {
		List<MenuItem> eList = new ArrayList<>();

		SessionFactory factory = HibernateUtility.getSessionFactory();
		Session session = factory.openSession();

		try {
			Query<MenuItem> query = session.createQuery("FROM MenuItem", MenuItem.class);
			eList = query.list();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}

		if (eList.isEmpty()) {
			System.out.println("No Data found.");
		}

		return eList;
	}

}
