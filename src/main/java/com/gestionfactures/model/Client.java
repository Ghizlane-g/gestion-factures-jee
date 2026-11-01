package com.gestionfactures.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity // Indique à Hibernate que cette classe est une entité persistante
@Table(name = "clients") // Nom de la table dans MySQL
public class Client {

    @Id // Clé primaire de la table
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // MySQL génère automatiquement l'identifiant (AUTO_INCREMENT)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String adresse;

    // Plusieurs clients peuvent appartenir à un seul employé
    @ManyToOne
    @JoinColumn(name = "employe_id")
    // Clé étrangère dans la table clients qui référence employe.id
    private Employe employe;

    // Un client peut avoir plusieurs factures
    @OneToMany(mappedBy = "client")
    // "client" est le nom de l'attribut dans la classe Facture
    // La relation est gérée par Facture (côté propriétaire)
    private List<Facture> factures = new ArrayList<>();

    // Constructeur vide obligatoire pour Hibernate
    public Client() {
    }

    // Constructeur avec paramètres
    public Client(String nom, String prenom, String email,
                  String telephone, String adresse) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.adresse = adresse;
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

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public List<Facture> getFactures() {
        return factures;
    }
}