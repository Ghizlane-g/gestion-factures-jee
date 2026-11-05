package com.gestionfactures.service;

import com.gestionfactures.dao.FactureDAO;
import com.gestionfactures.dao.ClientDAO;
import com.gestionfactures.model.Facture;
import com.gestionfactures.model.Client;

import java.util.List;

public class FactureService {

    private FactureDAO factureDAO = new FactureDAO();
    private ClientDAO clientDAO = new ClientDAO();


    // =================================
    // 1. AJOUTER UNE FACTURE
    // =================================

    public void ajouterFacture(Facture facture) {

        if (facture == null) {
            throw new IllegalArgumentException(
                    "La facture est obligatoire");
        }

        // Vérifier la date
        if (facture.getDate() == null) {
            throw new IllegalArgumentException(
                    "La date de facture est obligatoire");
        }

        // Vérifier le client associé
        if (facture.getClient() == null ||
                facture.getClient().getId() == null ||
                facture.getClient().getId() <= 0) {

            throw new IllegalArgumentException(
                    "Un client valide est obligatoire");
        }

        // Vérifier que le client existe réellement
        Client client = clientDAO.chercherParId(
                facture.getClient().getId()
        );

        if (client == null) {
            throw new IllegalArgumentException(
                    "Le client associé n'existe pas");
        }

        // Enregistrement
        factureDAO.ajouter(facture);
    }


    // =================================
    // 2. CHERCHER UNE FACTURE PAR ID
    // =================================

    public Facture chercherFacture(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Identifiant de facture invalide");
        }

        Facture facture = factureDAO.chercherParId(id);

        if (facture == null) {
            throw new IllegalArgumentException(
                    "Facture introuvable");
        }

        return facture;
    }


    // =================================
    // 3. MODIFIER UNE FACTURE
    // =================================

    public void modifierFacture(Facture facture) {

        if (facture == null) {
            throw new IllegalArgumentException(
                    "La facture est obligatoire");
        }

        if (facture.getId() == null ||
                facture.getId() <= 0) {

            throw new IllegalArgumentException(
                    "Identifiant invalide");
        }

        // Vérifier que la facture existe
        chercherFacture(facture.getId());

        // Vérifier la date
        if (facture.getDate() == null) {
            throw new IllegalArgumentException(
                    "La date est obligatoire");
        }

        // Vérifier le client
        if (facture.getClient() == null ||
                facture.getClient().getId() == null ||
                facture.getClient().getId() <= 0) {

            throw new IllegalArgumentException(
                    "Client invalide");
        }

        Client client = clientDAO.chercherParId(
                facture.getClient().getId()
        );

        if (client == null) {
            throw new IllegalArgumentException(
                    "Le client n'existe pas");
        }

        factureDAO.modifier(facture);
    }


    // =================================
    // 4. SUPPRIMER UNE FACTURE
    // =================================

    public void supprimerFacture(Long id) {

        // Vérifier que la facture existe
        chercherFacture(id);

        factureDAO.supprimer(id);
    }


    // =================================
    // 5. AFFICHER TOUTES LES FACTURES
    // =================================

    public List<Facture> afficherFactures() {

        return factureDAO.lister();
    }
}