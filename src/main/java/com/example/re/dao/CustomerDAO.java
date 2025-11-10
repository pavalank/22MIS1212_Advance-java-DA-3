package com.example.re.dao;

import com.example.re.model.Customer;
import com.example.re.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Optional;

public class CustomerDAO {
	public Optional<Customer> findByEmail(String email) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			Query<Customer> q = session.createQuery("from Customer c where c.email = :email", Customer.class);
			q.setParameter("email", email);
			return q.uniqueResultOptional();
		}
	}

	public void saveOrUpdate(Customer customer) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();
			session.saveOrUpdate(customer);
			tx.commit();
		} catch (RuntimeException ex) {
			if (tx != null) tx.rollback();
			throw ex;
		}
	}
}


