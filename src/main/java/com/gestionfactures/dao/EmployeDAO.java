package com.gestionfactures.dao;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.gestionfactures.model.Employe;
import com.gestionfactures.util.HibernateUtil;

public class EmployeDAO {

    // Rechercher un employé par son email
    public Employe chercherParEmail(String email) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Employe> query = session.createQuery(
                    "FROM Employe e WHERE e.email = :email",
                    Employe.class
            );

            query.setParameter("email", email);

            return query.uniqueResult();
        }
    }

    // Rechercher un employé par son ID
    public Employe chercherParId(Long id) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.get(Employe.class, id);
        }
    }

    // Vérifier les identifiants de connexion
    public Employe authentifier(String email, String motDePasse) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Employe> query = session.createQuery(
                    "FROM Employe e WHERE e.email = :email AND e.motDePasse = :motDePasse",
                    Employe.class
            );

            query.setParameter("email", email);
            query.setParameter("motDePasse", motDePasse);

            return query.uniqueResult();
        }
    }
}