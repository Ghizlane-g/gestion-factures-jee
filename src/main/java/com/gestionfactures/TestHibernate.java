package com.gestionfactures;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class TestHibernate {

    public static void main(String[] args) {

        SessionFactory factory = null;

        try {
            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();

            System.out.println("Connexion Hibernate réussie !");

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            if (factory != null) {
                factory.close();
            }
        }
    }
}