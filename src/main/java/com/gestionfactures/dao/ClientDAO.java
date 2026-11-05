
package com.gestionfactures.dao;

import com.gestionfactures.model.Client;
import com.gestionfactures.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ClientDAO {

    // 1. Ajouter un client
    public void ajouter(Client client) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(client);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
      //Chercher par email
    public boolean existsByEmail(String email) {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            Long count = session.createQuery(
                            "SELECT COUNT(c) FROM Client c WHERE c.email = :email",
                            Long.class
                    )
                    .setParameter("email", email)
                    .uniqueResult();

            return count > 0;
        }
    }

    // 2. Chercher un client par son ID
    public Client chercherParId(Long id) {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            return session.get(Client.class, id);
        }
    }

    // 3. Lister tous les clients
    public List<Client> lister() {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Client", Client.class
            ).list();
        }
    }

    // 4. Modifier un client
    public void modifier(Client client) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(client);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // chercher par email et id
    public boolean existsByEmailExceptId(String email, Long id) {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            Long count = session.createQuery(
                            "SELECT COUNT(c) FROM Client c " +
                                    "WHERE c.email = :email AND c.id != :id",
                            Long.class
                    )
                    .setParameter("email", email)
                    .setParameter("id", id)
                    .uniqueResult();

            return count > 0;
        }
    }

    // 5. Supprimer un client
    public void supprimer(Long id) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Client client = session.get(Client.class, id);

            if (client != null) {
                session.remove(client);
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
