package com.example.re.dao;

import com.example.re.model.Agent;
import com.example.re.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class AgentDAO {
	public List<Agent> findAll() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			Query<Agent> q = session.createQuery("from Agent a order by a.name", Agent.class);
			return q.list();
		}
	}

	public Optional<Agent> findById(Long id) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return Optional.ofNullable(session.get(Agent.class, id));
		}
	}

	public void saveOrUpdate(Agent agent) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();
			session.saveOrUpdate(agent);
			tx.commit();
		} catch (RuntimeException ex) {
			if (tx != null) tx.rollback();
			throw ex;
		}
	}
}


