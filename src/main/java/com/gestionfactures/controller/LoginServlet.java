package com.gestionfactures.controller;

import java.io.IOException;

import com.gestionfactures.model.Employe;
import com.gestionfactures.service.EmployeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private EmployeService employeService;

    @Override
    public void init() {
        employeService = new EmployeService();
    }

    // Afficher le formulaire
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/views/auth/login.jsp")
                .forward(request, response);
    }

    // Traiter la connexion
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        try {

            Employe employe = employeService.authentifier(email, motDePasse);

            if (employe != null) {

                // Créer une session pour l'employé connecté
                HttpSession session = request.getSession();
                session.setAttribute("employe", employe);

                // Rediriger vers la liste des factures
                response.sendRedirect(
                        request.getContextPath() + "/factures"
                );

            } else {

                request.setAttribute(
                        "erreur",
                        "Email ou mot de passe incorrect"
                );

                request.getRequestDispatcher("/views/auth/login.jsp")
                        .forward(request, response);
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("erreur", e.getMessage());

            request.getRequestDispatcher("/views/auth/login.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            throw new ServletException(
                    "Erreur lors de l'authentification",
                    e
            );
        }
    }
}