
package com.gestionfactures.dao;

import com.gestionfactures.model.LigneFacture;
import com.gestionfactures.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class LigneFactureDAO {

    // 1. Ajouter une ligne de facture
    public void ajouter(LigneFacture ligne) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(ligne);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // 2. Chercher une ligne par ID
    public LigneFacture chercherParId(Long id) {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            return session.get(LigneFacture.class, id);
        }
    }

    // 3. Lister toutes les lignes
    public List<LigneFacture> lister() {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM LigneFacture", LigneFacture.class
            ).list();
        }
    }

    // 4. Modifier une ligne
    public void modifier(LigneFacture ligne) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(ligne);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // 5. Supprimer une ligne
    public void supprimer(Long id) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            LigneFacture ligne =
                    session.get(LigneFacture.class, id);

            if (ligne != null) {
                session.remove(ligne);
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
}
