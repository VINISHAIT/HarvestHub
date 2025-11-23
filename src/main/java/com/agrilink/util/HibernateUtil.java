/*package com.agrilink.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.agrilink.model.User;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");
            configuration.addAnnotatedClass(User.class); // ✅ This line is crucial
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
}*/


package com.agrilink.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.agrilink.model.User;
import com.agrilink.model.Crop;
import com.agrilink.model.Disease;
import com.agrilink.model.Advisory;
import com.agrilink.model.Weather;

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

