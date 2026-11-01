package com.gestionfactures.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity // Indique que cette classe est une entité Hibernate
@Table(name = "factures") // Nom de la table dans MySQL
public class Facture {

    @Id // Clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // MySQL génère automatiquement l'identifiant
    private Long id;

    private String date;
    private double montant;

    // Plusieurs factures peuvent appartenir à un seul client
    @ManyToOne
    @JoinColumn(name = "client_id")
    // Clé étrangère dans la table factures
    private Client client;

    // Plusieurs factures peuvent être créées par un seul employé
    @ManyToOne
    @JoinColumn(name = "employe_id")
    // Clé étrangère qui référence employe.id
    private Employe employe;

    // Une facture peut contenir plusieurs lignes
    @OneToMany(mappedBy = "facture")
    // La relation est gérée par l'attribut facture dans LigneFacture
    private List<LigneFacture> lignes = new ArrayList<>();

    // Constructeur vide obligatoire pour Hibernate
    public Facture() {
    }

    // Constructeur avec paramètres
    public Facture(String date, double montant) {
        this.date = date;
        this.montant = montant;
    }

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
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
}