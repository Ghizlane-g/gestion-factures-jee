package com.gestionfactures.dao;

import com.gestionfactures.model.Facture;
import com.gestionfactures.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.math.BigDecimal;
import org.hibernate.Session;
public class FactureDAO {

    // 1. Ajouter une facture
    public void ajouter(Facture facture) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(facture);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // 2. Chercher une facture par ID
    public Facture chercherParId(Long id) {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            return session.get(Facture.class, id);
        }
    }

    // 3. Lister toutes les factures
    public List<Facture> lister() {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Facture", Facture.class
            ).list();
        }
    }

    // 4. Modifier une facture
    public void modifier(Facture facture) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(facture);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // 5. Supprimer une facture
    public void supprimer(Long id) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Facture facture = session.get(Facture.class, id);

            if (facture != null) {
                session.remove(facture);
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
    public BigDecimal calculerMontantTotal() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            BigDecimal total = session.createQuery(
                    "SELECT SUM(l.prixUnitaire * l.quantite) FROM LigneFacture l",
                    BigDecimal.class
            ).uniqueResult();

            return total != null ? total : BigDecimal.ZERO;
        }
    }
}

