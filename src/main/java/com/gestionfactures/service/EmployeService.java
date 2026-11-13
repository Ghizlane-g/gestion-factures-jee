package com.gestionfactures.service;

import com.gestionfactures.dao.EmployeDAO;
import com.gestionfactures.model.Employe;

public class EmployeService {

    private EmployeDAO employeDAO = new EmployeDAO();

    // Authentification d'un employé
    public Employe authentifier(String email, String motDePasse) {

        // Vérification des champs
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email obligatoire");
        }

        if (motDePasse == null || motDePasse.trim().isEmpty()) {
            throw new IllegalArgumentException("Mot de passe obligatoire");
        }

        // Appel du DAO
        return employeDAO.authentifier(email.trim(), motDePasse);
    }

    // Rechercher un employé par ID
    public Employe chercherParId(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        return employeDAO.chercherParId(id);
    }
}