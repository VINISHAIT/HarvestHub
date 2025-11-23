


package com.harvesthub.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.harvesthub.model.Advisory;
import com.harvesthub.model.Crop;
import com.harvesthub.model.Disease;
import com.harvesthub.model.User;
import com.harvesthub.model.Weather;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");

            // Register ALL your entities here
            configuration.addAnnotatedClass(User.class);
            configuration.addAnnotatedClass(Crop.class);
            configuration.addAnnotatedClass(Disease.class);
            configuration.addAnnotatedClass(Advisory.class);
            configuration.addAnnotatedClass(Weather.class);

            return configuration.buildSessionFactory();

        } catch (Throwable ex) {
            System.err.println("SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}

