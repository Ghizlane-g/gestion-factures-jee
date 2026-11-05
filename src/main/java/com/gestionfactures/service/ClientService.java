package com.gestionfactures.service;

import com.gestionfactures.dao.ClientDAO;
import com.gestionfactures.model.Client;

import java.util.List;
import java.util.regex.Pattern;

public class ClientService {

    private ClientDAO clientDAO = new ClientDAO();

    // Expressions régulières
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern TELEPHONE_PATTERN =
            Pattern.compile("^\\+?[0-9\\s().-]+$");

    private static final Pattern NOM_PATTERN =
            Pattern.compile("^[\\p{L}][\\p{L} '\\-]*$");


    // ==========================================
    // 1. AJOUTER UN CLIENT
    // ==========================================

    public void ajouterClient(Client client) {

        // Vérifier que le client existe comme objet
        if (client == null) {
            throw new IllegalArgumentException(
                    "Les informations du client sont obligatoires");
        }

        // Vérifier les champs obligatoires
        verifierChampsObligatoires(client);

        // Vérifier nom et prénom
        verifierNomPrenom(client);

        // Vérifier le format de l'email
        verifierEmail(client.getEmail());

        // Vérifier que l'email n'existe pas déjà
        if (clientDAO.existsByEmail(client.getEmail().trim())) {
            throw new IllegalArgumentException(
                    "Cet email est déjà utilisé");
        }

        // Vérifier le téléphone
        verifierTelephone(client.getTelephone());

        // Enregistrement avec DAO
        clientDAO.ajouter(client);
    }


    // ==========================================
    // 2. CHERCHER UN CLIENT PAR ID
    // ==========================================

    public Client chercherClient(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Identifiant invalide");
        }

        Client client = clientDAO.chercherParId(id);

        if (client == null) {
            throw new IllegalArgumentException(
                    "Client introuvable");
        }

        return client;
    }


    // ==========================================
    // 3. MODIFIER UN CLIENT
    // ==========================================

    public void modifierClient(Client client) {

        if (client == null) {
            throw new IllegalArgumentException(
                    "Les informations du client sont obligatoires");
        }

        // Vérifier l'identifiant
        if (client.getId() == null || client.getId() <= 0) {
            throw new IllegalArgumentException(
                    "Identifiant invalide");
        }

        // Vérifier que le client existe
        Client ancienClient = clientDAO.chercherParId(client.getId());

        if (ancienClient == null) {
            throw new IllegalArgumentException(
                    "Le client à modifier n'existe pas");
        }

        // Vérifier les champs obligatoires
        verifierChampsObligatoires(client);

        // Vérifier nom et prénom
        verifierNomPrenom(client);

        // Vérifier le format de l'email
        verifierEmail(client.getEmail());

        // Vérifier si l'email est utilisé par un autre client
        if (clientDAO.existsByEmailExceptId(
                client.getEmail().trim(), client.getId())) {

            throw new IllegalArgumentException(
                    "Cet email est déjà utilisé par un autre client");
        }

        // Vérifier le téléphone
        verifierTelephone(client.getTelephone());

        // Modification avec DAO
        clientDAO.modifier(client);
    }


    // ==========================================
    // 4. SUPPRIMER UN CLIENT
    // ==========================================

    public void supprimerClient(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Identifiant invalide");
        }

        // Vérifier que le client existe
        Client client = clientDAO.chercherParId(id);

        if (client == null) {
            throw new IllegalArgumentException(
                    "Le client n'existe pas");
        }

        // Suppression avec DAO
        clientDAO.supprimer(id);
    }


    // ==========================================
    // 5. AFFICHER TOUS LES CLIENTS
    // ==========================================

    public List<Client> afficherClients() {

        return clientDAO.lister();
    }


    // ==========================================
    // 6. METHODES DE VALIDATION
    // ==========================================

    private void verifierChampsObligatoires(Client client) {

        if (client.getNom() == null ||
                client.getNom().trim().isEmpty() ||

                client.getPrenom() == null ||
                client.getPrenom().trim().isEmpty() ||

                client.getEmail() == null ||
                client.getEmail().trim().isEmpty() ||

                client.getTelephone() == null ||
                client.getTelephone().trim().isEmpty() ||

                client.getAdresse() == null ||
                client.getAdresse().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Tous les champs sont obligatoires");
        }
    }


    private void verifierNomPrenom(Client client) {

        if (!NOM_PATTERN.matcher(client.getNom().trim()).matches()) {
            throw new IllegalArgumentException(
                    "Le nom contient des caractères invalides");
        }

        if (!NOM_PATTERN.matcher(client.getPrenom().trim()).matches()) {
            throw new IllegalArgumentException(
                    "Le prénom contient des caractères invalides");
        }
    }


    private void verifierEmail(String email) {

        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw new IllegalArgumentException(
                    "Format d'email invalide");
        }
    }


    private void verifierTelephone(String telephone) {

        String tel = telephone.trim();

        int nombreChiffres = tel.replaceAll("\\D", "").length();

        if (!TELEPHONE_PATTERN.matcher(tel).matches()
                || nombreChiffres < 8
                || nombreChiffres > 15) {

            throw new IllegalArgumentException(
                    "Numéro de téléphone invalide");
        }
    }
}