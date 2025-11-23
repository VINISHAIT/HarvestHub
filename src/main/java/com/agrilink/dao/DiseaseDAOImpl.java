// DiseaseDAOImpl.java
package com.agrilink.dao;

import com.agrilink.dao.DiseaseDAO;
import com.agrilink.model.Disease;
import com.agrilink.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class DiseaseDAOImpl implements DiseaseDAO {

    @Override
    public boolean saveDisease(Disease disease) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(disease);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Disease> getRecentDiseases(int limit) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Disease> query = session.createQuery("FROM Disease ORDER BY detectedAt DESC", Disease.class);
            query.setMaxResults(limit);
            return query.list();
        }
    }
}