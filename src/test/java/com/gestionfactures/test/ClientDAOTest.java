
package com.gestionfactures.test;

import com.gestionfactures.dao.ClientDAO;
import com.gestionfactures.model.Client;

public class ClientDAOTest {

    public static void main(String[] args) {

        ClientDAO clientDAO = new ClientDAO();

        Client client = new Client(
                "Amrani",
                "Sara",
                "sara@gmail.com",
                "0600000000",
                "Agadir"
        );

        clientDAO.ajouter(client);

        System.out.println("Client ajouté avec succès !");
    }
}
