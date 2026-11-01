package com.gestionfactures.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity // Classe persistante gérée par Hibernate
@Table(name = "employe") // Nom de la table MySQL
public class Employe {

    @Id // Clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Génération automatique de l'identifiant
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;

    // Un employé peut gérer plusieurs clients
    @OneToMany(mappedBy = "employe")
    // La relation est gérée par l'attribut employe dans Client.java
    private List<Client> clients = new ArrayList<>();

    // Un employé peut créer plusieurs factures
    @OneToMany(mappedBy = "employe")
    // La relation est gérée par l'attribut employe dans Facture.java
    private List<Facture> factures = new ArrayList<>();

    // Constructeur vide obligatoire pour Hibernate
    public Employe() {
    }

    // Constructeur avec paramètres
    public Employe(String nom, String prenom,
                   String email, String motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    // Getters et setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public List<Client> getClients() {
        return clients;
    }

    public List<Facture> getFactures() {
        return factures;
    }
}