package com.gestionfactures.service;

import com.gestionfactures.dao.LigneFactureDAO;
import com.gestionfactures.dao.FactureDAO;
import com.gestionfactures.model.LigneFacture;
import com.gestionfactures.model.Facture;

import java.util.List;
import java.math.BigDecimal;

public class LigneService {

    private LigneFactureDAO ligneFactureDAO =
            new LigneFactureDAO();

    private FactureDAO factureDAO =
            new FactureDAO();


    // =================================
    // 1. AJOUTER UNE LIGNE
    // =================================

    public void ajouterLigne(LigneFacture ligne) {

        if (ligne == null) {
            throw new IllegalArgumentException(
                    "La ligne est obligatoire");
        }

        verifierDesignation(ligne.getDesignation());

        verifierQuantite(ligne.getQuantite());

        verifierPrix(ligne.getPrixUnitaire());

        verifierFacture(ligne.getFacture());

        ligneFactureDAO.ajouter(ligne);
    }


    // =================================
    // 2. CHERCHER UNE LIGNE PAR ID
    // =================================

    public LigneFacture chercherLigne(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Identifiant de ligne invalide");
        }

        LigneFacture ligne =
                ligneFactureDAO.chercherParId(id);

        if (ligne == null) {
            throw new IllegalArgumentException(
                    "Ligne de facture introuvable");
        }

        return ligne;
    }


    // =================================
    // 3. MODIFIER UNE LIGNE
    // =================================

    public void modifierLigne(LigneFacture ligne) {

        if (ligne == null) {
            throw new IllegalArgumentException(
                    "La ligne est obligatoire");
        }


        if (ligne.getId() == null ||
                ligne.getId() <= 0) {

            throw new IllegalArgumentException(
                    "Identifiant de ligne invalide");
        }

        // Vérifier l'existence de la ligne
        chercherLigne(ligne.getId());

        verifierDesignation(ligne.getDesignation());

        verifierQuantite(ligne.getQuantite());

        verifierPrix(ligne.getPrixUnitaire());

        verifierFacture(ligne.getFacture());

        ligneFactureDAO.modifier(ligne);
    }


    // =================================
    // 4. SUPPRIMER UNE LIGNE
    // =================================

    public void supprimerLigne(Long id) {

        // Vérifier que la ligne existe
        chercherLigne(id);

        ligneFactureDAO.supprimer(id);
    }


    // =================================
    // 5. AFFICHER TOUTES LES LIGNES
    // =================================

    public List<LigneFacture> afficherLignes() {

        return ligneFactureDAO.lister();
    }


    // =================================
    // 6. CALCULER LE MONTANT D'UNE LIGNE
    // =================================

    public BigDecimal calculerMontant(LigneFacture ligne) {

        if (ligne == null) {
            throw new IllegalArgumentException(
                    "La ligne est obligatoire");
        }

        verifierQuantite(ligne.getQuantite());
        verifierPrix(ligne.getPrixUnitaire());

        return ligne.getPrixUnitaire()
                .multiply(BigDecimal.valueOf(
                        ligne.getQuantite()
                ));
    }


    // =================================
    // 7. METHODES DE VALIDATION
    // =================================

    private void verifierDesignation(String designation) {

        if (designation == null ||
                designation.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "La désignation est obligatoire");
        }
    }


    private void verifierQuantite(int quantite) {

        if (quantite <= 0) {
            throw new IllegalArgumentException(
                    "La quantité doit être supérieure à zéro");
        }
    }


    private void verifierPrix(BigDecimal prix) {

        if (prix == null ||
                prix.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Le prix doit être positif ou égal à zéro");
        }
    }


    private void verifierFacture(Facture facture) {

        if (facture == null ||
                facture.getId() == null ||
                facture.getId() <= 0) {

            throw new IllegalArgumentException(
                    "Une facture valide est obligatoire");
        }

        Facture factureExistante =
                factureDAO.chercherParId(
                        facture.getId()
                );

        if (factureExistante == null) {
            throw new IllegalArgumentException(
                    "La facture associée n'existe pas");
        }
    }
}