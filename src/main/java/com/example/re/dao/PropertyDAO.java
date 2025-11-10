package com.example.re.dao;

import com.example.re.model.Property;
import com.example.re.model.PropertyCategory;
import com.example.re.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class PropertyDAO {
	public List<Property> findAll(PropertyCategory category, BigDecimal maxPrice, String sortField, boolean ascending, int pageSize, int page) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			StringBuilder hql = new StringBuilder("select distinct p from Property p");
			hql.append(" left join fetch p.agent a");

			hql.append(" where 1=1");
			if (category != null) {
				hql.append(" and p.category = :cat");
			}
			if (maxPrice != null) {
				hql.append(" and p.price <= :max");
			}

			String orderBy;
			switch (sortField) {
				case "title":
					orderBy = "p.title";
					break;
				case "price":
					orderBy = "p.price";
					break;
				case "listedDate":
					orderBy = "p.listedDate";
					break;
				case "category":
					orderBy = "p.category";
					break;
				case "agent":
					orderBy = "a.name";
					break;
				default:
					orderBy = "p.listedDate";
			}
			hql.append(" order by ").append(orderBy).append(ascending ? " asc" : " desc");

			Query<Property> q = session.createQuery(hql.toString(), Property.class);
			if (category != null) {
				q.setParameter("cat", category);
			}
			if (maxPrice != null) {
				q.setParameter("max", maxPrice);
			}

			q.setMaxResults(pageSize);
			q.setFirstResult(page * pageSize);

			return q.list();
		}
	}

	public Optional<Property> findById(Long id) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return Optional.ofNullable(session.get(Property.class, id));
		}
	}

	public void save(Property property) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			session.beginTransaction();
			session.persist(property); // Using persist instead of save as per JPA
			session.getTransaction().commit();
		}
	}
}


