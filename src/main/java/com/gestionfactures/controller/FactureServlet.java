
package com.gestionfactures.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.gestionfactures.model.Facture;
import com.gestionfactures.model.LigneFacture;
import com.gestionfactures.model.Client;
import com.gestionfactures.model.Employe;

import com.gestionfactures.service.FactureService;
import com.gestionfactures.service.ClientService;

@WebServlet("/factures")
public class FactureServlet extends HttpServlet {

    private FactureService factureService;
    private ClientService clientService;

    // ==========================================
    // INITIALISATION
    // ==========================================

    @Override
    public void init() throws ServletException {

        factureService = new FactureService();
        clientService = new ClientService();

    }

    // ==========================================
    // VERIFIER LA CONNEXION
    // ==========================================

    private boolean verifierConnexion(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("employe") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );

            return false;
        }

        return true;
    }

    // ==========================================
    // DO GET : LIST / NEW / EDIT
    // ==========================================

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Protection de toutes les actions GET
        if (!verifierConnexion(request, response)) {
            return;
        }

        String action = request.getParameter("action");

        try {

            // 1. AFFICHER LA LISTE

            if (action == null || action.equals("list")) {

                List<Facture> factures =
                        factureService.afficherFactures();

                request.setAttribute("factures", factures);

                request.getRequestDispatcher(
                        "/views/factures/factures.jsp"
                ).forward(request, response);

            }

            // 2. NOUVELLE FACTURE

            else if (action.equals("new")) {

                List<Client> clients =
                        clientService.afficherClients();

                request.setAttribute("clients", clients);

                request.getRequestDispatcher(
                        "/views/factures/formFacture.jsp"
                ).forward(request, response);

            }

            // 3. MODIFIER UNE FACTURE

            else if (action.equals("edit")) {

                Long id = Long.parseLong(
                        request.getParameter("id")
                );

                Facture facture =
                        factureService.chercherFacture(id);

                if (facture == null) {

                    response.sendRedirect(
                            request.getContextPath() + "/factures"
                    );

                    return;
                }

                List<Client> clients =
                        clientService.afficherClients();

                request.setAttribute("facture", facture);
                request.setAttribute("clients", clients);

                request.getRequestDispatcher(
                        "/views/factures/formFacture.jsp"
                ).forward(request, response);

            }

            else {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND
                );

            }

        } catch (Exception e) {

            throw new ServletException(
                    "Erreur lors de l'affichage des factures", e
            );

        }
    }

    // ==========================================
    // DO POST : SAVE / UPDATE / DELETE
    // ==========================================

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Protection de toutes les actions POST
        if (!verifierConnexion(request, response)) {
            return;
        }

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {

            // 1. AJOUTER UNE FACTURE

            if ("save".equals(action)) {

                Facture facture = creerFacture(request);

                factureService.ajouterFacture(facture);

            }

            // 2. MODIFIER UNE FACTURE

            else if ("update".equals(action)) {

                Long id = Long.parseLong(
                        request.getParameter("id")
                );

                Facture facture =
                        factureService.chercherFacture(id);

                if (facture == null) {

                    throw new ServletException(
                            "Facture introuvable"
                    );

                }

                remplirFacture(facture, request);

                factureService.modifierFacture(facture);

            }

            // 3. SUPPRIMER UNE FACTURE

            else if ("delete".equals(action)) {

                Long id = Long.parseLong(
                        request.getParameter("id")
                );

                Facture facture =
                        factureService.chercherFacture(id);

                if (facture != null) {

                    factureService.supprimerFacture(id);

                }

            }

            else {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Action inconnue"
                );

                return;
            }

            // RETOUR A LA LISTE

            response.sendRedirect(
                    request.getContextPath() + "/factures"
            );

        } catch (Exception e) {

            throw new ServletException(
                    "Erreur lors du traitement de la facture", e
            );

        }
    }

    // ==========================================
    // CREER UNE FACTURE
    // ==========================================

    private Facture creerFacture(HttpServletRequest request)
            throws Exception {

        Facture facture = new Facture();

        remplirFacture(facture, request);

        return facture;
    }

    // ==========================================
    // REMPLIR LA FACTURE
    // ==========================================

    private void remplirFacture(
            Facture facture,
            HttpServletRequest request)
            throws Exception {

        // 1. RECUPERER LA DATE

        String dateString = request.getParameter("date");

        if (dateString == null || dateString.isBlank()) {
            throw new Exception("La date est obligatoire");
        }

        SimpleDateFormat format =
                new SimpleDateFormat("yyyy-MM-dd");

        format.setLenient(false);

        Date date = format.parse(dateString);

        facture.setDate(date);

        // 2. RECUPERER LE CLIENT

        String clientIdString =
                request.getParameter("clientId");

        if (clientIdString == null || clientIdString.isBlank()) {
            throw new Exception("Veuillez sélectionner un client");
        }

        int clientId = Integer.parseInt(clientIdString);

        Client client = clientService.chercherClient(clientId);

        if (client == null) {
            throw new Exception("Client introuvable");
        }

        facture.setClient(client);

        // 3. RECUPERER L'EMPLOYE CONNECTE

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("employe") == null) {

            throw new Exception("Employé non connecté");
        }

        Employe employe =
                (Employe) session.getAttribute("employe");

        facture.setEmploye(employe);

        // 4. RECUPERER LES LIGNES

        String[] designations =
                request.getParameterValues("designation");

        String[] quantites =
                request.getParameterValues("quantite");

        String[] prixUnitaires =
                request.getParameterValues("prixUnitaire");

        if (designations == null ||
                quantites == null ||
                prixUnitaires == null ||
                designations.length == 0 ||
                designations.length != quantites.length ||
                quantites.length != prixUnitaires.length) {

            throw new Exception("Lignes de facture invalides");

        }

        // 5. INITIALISER LE MONTANT TOTAL

        BigDecimal montantTotal = BigDecimal.ZERO;

        // Supprimer les anciennes lignes lors d'une modification
        facture.getLignes().clear();

        // 6. PARCOURIR LES LIGNES

        for (int i = 0; i < designations.length; i++) {

            String designation = designations[i].trim();

            if (quantites[i] == null ||
                    quantites[i].isBlank() ||
                    prixUnitaires[i] == null ||
                    prixUnitaires[i].isBlank()) {

                throw new Exception("Quantité ou prix manquant");
            }

            int quantite = Integer.parseInt(quantites[i]);

            BigDecimal prixUnitaire =
                    new BigDecimal(prixUnitaires[i]);

            // Vérifier la désignation

            if (designation.isEmpty()) {
                throw new Exception(
                        "La désignation est obligatoire"
                );
            }

            // Vérifier la quantité

            if (quantite <= 0) {
                throw new Exception(
                        "La quantité doit être positive"
                );
            }

            // Vérifier le prix

            if (prixUnitaire.compareTo(BigDecimal.ZERO) <= 0) {
                throw new Exception(
                        "Le prix unitaire doit être positif"
                );
            }

            // Calculer le sous-total

            BigDecimal sousTotal =
                    prixUnitaire.multiply(
                            BigDecimal.valueOf(quantite)
                    );

            montantTotal = montantTotal.add(sousTotal);

            // Créer une ligne

            LigneFacture ligne = new LigneFacture(
                    designation,
                    quantite,
                    prixUnitaire
            );

            // Ajouter la ligne à la facture

            facture.ajouterLigne(ligne);

        }

        // 7. AFFECTER LE MONTANT TOTAL

        facture.setMontant(
                montantTotal.doubleValue()
        );

    }
}
