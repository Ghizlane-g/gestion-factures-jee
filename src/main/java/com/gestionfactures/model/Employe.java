package com.gestionfactures.model;

public class Employe {
    private int id;
    private String NomPasse;
    private String motDePasse;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getNomPasse() {
        return NomPasse;
    }

    public void setNomPasse(String nomPasse) {
        NomPasse = nomPasse;
    }

}
