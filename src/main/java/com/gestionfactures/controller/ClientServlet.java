package com.gestionfactures.controller;

import com.gestionfactures.dao.ClientDAO;
import com.gestionfactures.model.Client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/clients")
public class ClientServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Créer le DAO
        ClientDAO clientDAO = new ClientDAO();

        // 2. Récupérer la liste des clients
        List<Client> clients = clientDAO.lister();

        // 3. Envoyer la liste à la page JSP
        request.setAttribute("clients", clients);

        // 4. Rediriger vers la page JSP
        request.getRequestDispatcher("/WEB-INF/views/clients.jsp")
                .forward(request, response);
    }
}