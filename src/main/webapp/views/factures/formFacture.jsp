<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%
    String pageTitle = "Créer une Facture";
    String active = "factures";
%>
<%@ include file="/includes/header.jspf" %>

<style>
    .form-row { display: flex; gap: 24px; margin-bottom: 24px; }
    .form-row .field { flex: 1; }
    .lignes-table th, .lignes-table td { text-align: center; }
    .lignes-table td { padding: 8px; }
    .total-box {
        text-align: right;
        font-size: 20px;
        font-weight: bold;
        color: var(--navy);
        margin: 24px 0;
        padding-top: 16px;
        border-top: 2px solid var(--border);
    }
    .section-title { margin: 0 0 14px; font-size: 16px; color: var(--navy); }
</style>

<div class="card">

    <form action="<%= request.getContextPath() %>/factures"
          method="post"
          id="factureForm">

        <input type="hidden" name="action" value="save">

        <h3 class="section-title">Informations générales</h3>

        <div class="form-row">

            <div class="field">
                <label>Client :</label>

                <select name="clientId" required>
                    <option value="">-- Sélectionner un client --</option>

                    <c:forEach var="c" items="${clients}">
                        <option value="${c.id}">
                            ${c.nom} ${c.prenom}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="field">
                <label>Date de facture :</label>
                <input type="date" name="date" id="dateFacture" required>
            </div>

        </div>

        <h3 class="section-title">Lignes de facture</h3>

        <table class="lignes-table">

            <thead>
                <tr>
                    <th>Désignation</th>
                    <th>Quantité</th>
                    <th>Prix unitaire (DH)</th>
                    <th>Sous-total (DH)</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody id="lignes">

                <tr class="ligne">

                    <td>
                        <input type="text" name="designation"
                               placeholder="Produit / Service" required>
                    </td>

                    <td>
                        <input type="number" name="quantite" class="quantite"
                               min="1" value="1" required>
                    </td>

                    <td>
                        <input type="number" name="prixUnitaire" class="prix"
                               min="0.01" step="0.01" placeholder="0.00" required>
                    </td>

                    <td class="sousTotal">0.00 DH</td>

                    <td>
                        <button type="button" class="btn btn-danger btn-sm"
                                onclick="supprimerLigne(this)">X</button>
                    </td>

                </tr>

            </tbody>

        </table>

        <div style="margin-top:16px;">
            <button type="button" class="btn btn-primary" onclick="ajouterLigne()">
                + Ajouter une ligne
            </button>
        </div>

        <div class="total-box">
            Total : <span id="total">0.00</span> DH
        </div>

        <div style="display:flex; gap:10px;">
            <button type="submit" class="btn btn-success">
                Enregistrer la facture
            </button>

            <a class="btn btn-grey"
               href="<%= request.getContextPath() %>/factures">
                Annuler
            </a>
        </div>

    </form>

</div>

<script>

    function ajouterLigne() {

        const tbody = document.getElementById("lignes");
        const ligne = document.createElement("tr");
        ligne.className = "ligne";

        ligne.innerHTML =
            '<td><input type="text" name="designation" placeholder="Produit / Service" required></td>' +
            '<td><input type="number" name="quantite" class="quantite" min="1" value="1" required></td>' +
            '<td><input type="number" name="prixUnitaire" class="prix" min="0.01" step="0.01" placeholder="0.00" required></td>' +
            '<td class="sousTotal">0.00 DH</td>' +
            '<td><button type="button" class="btn btn-danger btn-sm" onclick="supprimerLigne(this)">X</button></td>';

        tbody.appendChild(ligne);
        calculerTotal();
    }

    function supprimerLigne(bouton) {

        const lignes = document.querySelectorAll(".ligne");

        if (lignes.length > 1) {
            bouton.closest("tr").remove();
            calculerTotal();
        } else {
            alert("Une facture doit contenir au moins une ligne.");
        }
    }

    function calculerTotal() {

        let total = 0;

        document.querySelectorAll(".ligne").forEach(function (ligne) {

            const quantite = parseFloat(ligne.querySelector(".quantite").value) || 0;
            const prix = parseFloat(ligne.querySelector(".prix").value) || 0;
            const sousTotal = quantite * prix;

            ligne.querySelector(".sousTotal").textContent = sousTotal.toFixed(2) + " DH";
            total += sousTotal;
        });

        document.getElementById("total").textContent = total.toFixed(2);
    }

    document.addEventListener("input", function (e) {
        if (e.target.classList.contains("quantite") ||
            e.target.classList.contains("prix")) {
            calculerTotal();
        }
    });

    // Date du jour par défaut
    document.getElementById("dateFacture").value =
        new Date().toISOString().split("T")[0];

</script>

<%@ include file="/includes/footer.jspf" %>