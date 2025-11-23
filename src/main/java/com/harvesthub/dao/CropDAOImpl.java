package com.harvesthub.dao;

import com.harvesthub.model.Crop;
import com.harvesthub.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class CropDAOImpl {

    public boolean addCrop(Crop crop) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(crop);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public List<Crop> getAllCrops() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Crop", Crop.class).list();
        }
    }
    
    public Crop getCropById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Crop.class, id);
        }
    }

    
    public void updateCrop(Crop crop) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(crop);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    public void deleteCrop(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Crop crop = session.get(Crop.class, id);
            if (crop != null) session.delete(crop);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

	

}
