
package com.harvesthub.dao;

import com.harvesthub.dao.AdvisoryDAO;
import com.harvesthub.model.Advisory;
import com.harvesthub.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AdvisoryDAOImpl implements AdvisoryDAO {

	@Override
	public boolean saveAdvisory(Advisory advisory) {
	    Transaction tx = null;
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        tx = session.beginTransaction();
	        session.save(advisory);
	        tx.commit();
	        return true;
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	        return false;
	    }
	}
    @Override
    public List<Advisory> getAllAdvisories() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Advisory", Advisory.class).list();
        }
    }

    @Override
    public List<Advisory> getAdvisoryByCrop(String cropName) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Advisory> query = session.createQuery("FROM Advisory WHERE crop = :cropName", Advisory.class);
            query.setParameter("cropName", cropName);
            return query.list();
        }
    }
}

