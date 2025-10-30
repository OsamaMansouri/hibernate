package com.example.hibernate.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            // Crée la SessionFactory à partir du fichier de configuration
            Configuration configuration = new Configuration();
            
            // Vérifier si on est en mode test
            if (isTestEnvironment()) {
                configuration.configure("hibernate.cfg.xml");
            } else {
                configuration.configure();
            }
            
            sessionFactory = configuration.buildSessionFactory();
        } catch (Throwable ex) {
            // Log l'exception pour le débogage
            System.err.println("Échec de la création de SessionFactory." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }
    
    private static boolean isTestEnvironment() {
        // Vérifier si on est dans un environnement de test
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (StackTraceElement element : stackTrace) {
            if (element.getClassName().contains("junit") || 
                element.getClassName().contains("test")) {
                return true;
            }
        }
        return false;
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}