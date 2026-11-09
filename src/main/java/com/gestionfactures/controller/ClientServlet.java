package com.gestionfactures.controller;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.gestionfactures.model.Client;
import com.gestionfactures.service.ClientService;

@WebServlet("/clients")
public class ClientServlet extends HttpServlet {

    private ClientService clientService;

    @Override
    public void init() throws ServletException {
        clientService = new ClientService();
    }

    // GET : afficher, nouveau formulaire, modifier
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null || action.equals("list")) {

            // Afficher tous les clients
            List<Client> clients = clientService.afficherClients();

            request.setAttribute("clients", clients);

            request.getRequestDispatcher("/views/Client/clients.jsp")
                    .forward(request, response);

        } else if (action.equals("new")) {

            // Afficher un formulaire
            request.getRequestDispatcher("/views/Client/formClient.jsp")
                    .forward(request, response);

        } else if (action.equals("edit")) {

            // Chercher le client à modifier
            int id = Integer.parseInt(request.getParameter("id"));

            Client client = clientService.chercherClient(id);

            request.setAttribute("client", client);

            request.getRequestDispatcher("/views/Client/formClient.jsp")
                    .forward(request, response);
        }
    }

    // POST : ajouter, modifier, supprimer
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if ("save".equals(action)) {

            // Récupérer les données du formulaire
            Client client = new Client();

            client.setNom(request.getParameter("nom"));
            client.setPrenom(request.getParameter("prenom"));
            client.setEmail(request.getParameter("email"));
            client.setTelephone(request.getParameter("telephone"));
            client.setAdresse(request.getParameter("adresse"));

            // Ajouter le client
            clientService.ajouterClient(client);

        } else if ("update".equals(action)) {

            // Récupérer les données du formulaire
            int id = Integer.parseInt(request.getParameter("id"));

            Client client = clientService.chercherClient(id);

            if (client != null) {
                client.setNom(request.getParameter("nom"));
                client.setPrenom(request.getParameter("prenom"));
                client.setEmail(request.getParameter("email"));
                client.setTelephone(request.getParameter("telephone"));
                client.setAdresse(request.getParameter("adresse"));

                // Modifier le client
                clientService.modifierClient(client);
            }

        } else if ("delete".equals(action)) {

            // Récupérer l'identifiant du client
            int id = Integer.parseInt(request.getParameter("id"));

            // Supprimer le client
            clientService.supprimerClient(id);
        }

        // Retourner à la liste des clients
        response.sendRedirect(request.getContextPath() + "/clients");
    }
}
