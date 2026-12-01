package com.gestionfactures.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity // Entité gérée par Hibernate
@Table(name = "lignes_facture") // Nom de la table MySQL
public class LigneFacture {

    @Id // Clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Génération automatique de l'identifiant
    private Long id;

    private String designation;
    private int quantite;
    private BigDecimal prixUnitaire;

    // Plusieurs lignes peuvent appartenir à une seule facture
    @ManyToOne
    @JoinColumn(name = "facture_id")
    // Clé étrangère dans la table lignes_facture
    private Facture facture;

    // Constructeur vide obligatoire pour Hibernate
    public LigneFacture() {
    }

    // Constructeur avec paramètres
    public LigneFacture(String designation, int quantite,
                        BigDecimal  prixUnitaire) {
        this.designation = designation;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public BigDecimal  getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public Facture getFacture() {
        return facture;
    }

    public void setFacture(Facture facture) {
        this.facture = facture;
    }
}