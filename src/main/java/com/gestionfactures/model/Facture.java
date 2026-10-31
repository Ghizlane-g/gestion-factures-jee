package com.gestionfactures.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Facture {

    private Long id;
    private LocalDate date;

    private Client client;

    private List<LigneFacture> lignes = new ArrayList<>();

    // Constructeur vide
    public Facture() {
    }

    // Constructeur avec paramètres
    public Facture(LocalDate date, Client client) {
        this.date = date;
        this.client = client;
    }

    // Ajouter une ligne à la facture
    public void ajouterLigne(LigneFacture ligne) {
        lignes.add(ligne);
        ligne.setFacture(this);
    }

    // Calculer le montant total de la facture
    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (LigneFacture ligne : lignes) {
            total = total.add(ligne.getSousTotal());
        }

        return total;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<LigneFacture> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneFacture> lignes) {
        this.lignes = lignes;
    }
}

