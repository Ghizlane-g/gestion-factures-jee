package com.gestionfactures.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.List;

import com.gestionfactures.dao.ClientDAO;
import com.gestionfactures.dao.FactureDAO;
import com.gestionfactures.model.Client;
import com.gestionfactures.model.Facture;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/accueil")
public class AccueilServlet extends HttpServlet {

    private final ClientDAO clientDAO = new ClientDAO();
    private final FactureDAO factureDAO = new FactureDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Client> clients = clientDAO.lister();
            List<Facture> factures = factureDAO.lister();

            // Nombre de factures du mois en cours
            Calendar maintenant = Calendar.getInstance();
            int facturesMois = 0;

            for (Facture f : factures) {
                if (f.getDate() != null) {
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(f.getDate());

                    if (cal.get(Calendar.YEAR) == maintenant.get(Calendar.YEAR)
                            && cal.get(Calendar.MONTH) == maintenant.get(Calendar.MONTH)) {
                        facturesMois++;
                    }
                }
            }

            // Montant total calculé directement par la base de données
            BigDecimal montantTotal = factureDAO.calculerMontantTotal();

            // 5 dernières factures (les plus récentes d'abord)
            List<Facture> dernieres = new ArrayList<>(factures);
            dernieres.sort(Comparator.comparing(Facture::getId).reversed());
            if (dernieres.size() > 5) {
                dernieres = dernieres.subList(0, 5);
            }

            request.setAttribute("totalClients", clients.size());
            request.setAttribute("totalFactures", factures.size());
            request.setAttribute("facturesMois", facturesMois);
            request.setAttribute("dernieresFactures", dernieres);
            request.setAttribute("montantTotal", montantTotal);

            request.getRequestDispatcher("/views/accueil/accueil.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Erreur lors de l'affichage du tableau de bord", e);
        }
    }
}