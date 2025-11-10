package com.example.re.dao;

import com.example.re.model.Inquiry;
import com.example.re.util.HibernateUtil;
import org.hibernate.Session;

public class InquiryDAO {
	public void save(Inquiry inquiry) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			session.beginTransaction();
			session.save(inquiry);
			session.getTransaction().commit();
		}
	}
}


