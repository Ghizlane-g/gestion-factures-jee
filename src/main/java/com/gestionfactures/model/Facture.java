
package com.gestionfactures.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "factures")
public class Facture {

    // Identifiant généré automatiquement par MySQL
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Date de création de la facture
    private Date date;

    // Montant total de la facture
    private double montant;

    // Plusieurs factures peuvent appartenir à un client
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    // Plusieurs factures peuvent être créées par un employé
    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;

    // Une facture contient plusieurs lignes
    @OneToMany(
            mappedBy = "facture",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<LigneFacture> lignes = new ArrayList<>();


    // Constructeur vide obligatoire pour Hibernate
    public Facture() {
    }


    // Constructeur avec paramètres
    public Facture(Date date, double montant) {
        this.date = date;
        this.montant = montant;
    }


    // GETTERS ET SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public List<LigneFacture> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneFacture> lignes) {
        this.lignes = lignes;
    }


    // Ajouter une ligne à la facture
    public void ajouterLigne(LigneFacture ligne) {

        lignes.add(ligne);

        // Associer la ligne à cette facture
        ligne.setFacture(this);
    }


    // Supprimer une ligne de la facture
    public void supprimerLigne(LigneFacture ligne) {

        lignes.remove(ligne);

        ligne.setFacture(null);
    }

}
