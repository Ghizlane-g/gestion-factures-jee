
package com.gestionfactures.service;

import com.gestionfactures.dao.ClientDAO;
import com.gestionfactures.model.Client;

import java.util.List;

public class ClientService {

    private ClientDAO clientDAO = new ClientDAO();

    // Ajouter un client
    public void ajouterClient(Client client) {

        if (client == null) {
            throw new IllegalArgumentException(
                    "Le client est obligatoire"
            );
        }

        if (client.getNom() == null ||
                client.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom est obligatoire"
            );
        }

        if (client.getEmail() == null ||
                client.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "L'email est obligatoire"
            );
        }

        clientDAO.ajouter(client);
    }

    // Afficher tous les clients
    public List<Client> afficherClients() {
        return clientDAO.getAll();
    }

    // Chercher un client par ID
    public Client chercherClient(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "ID invalide"
            );
        }

        return clientDAO.getById(id);
    }
}

