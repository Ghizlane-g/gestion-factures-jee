
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Créer une facture</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f3f6fc;
            margin: 0;
            padding: 30px;
            color: #26354a;
        }

        .container {
            max-width: 1050px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 3px 12px rgba(0,0,0,.08);
        }

        h1, h2 {
            color: #19345c;
        }

        .form-group {
            display: flex;
            gap: 25px;
            margin-bottom: 25px;
        }

        .field {
            flex: 1;
        }

        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
        }

        input, select {
            width: 100%;
            padding: 11px;
            border: 1px solid #ccd5e0;
            border-radius: 6px;
            box-sizing: border-box;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }

        th, td {
            border: 1px solid #e0e5ed;
            padding: 10px;
            text-align: center;
        }

        th {
            background: #19345c;
            color: white;
        }

        .total {
            text-align: right;
            font-size: 20px;
            font-weight: bold;
            margin: 25px 0;
        }

        button {
            padding: 11px 18px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            color: white;
        }

        .add {
            background: #0d6efd;
        }

        .save {
            background: #198754;
        }

        .cancel {
            background: #6c757d;
            text-decoration: none;
            color: white;
            padding: 11px 18px;
            border-radius: 6px;
        }

        .delete {
            background: #dc3545;
        }

        .actions {
            display: flex;
            gap: 10px;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Créer une facture</h1>

    <form action="<%= request.getContextPath() %>/factures"
          method="post"
          id="factureForm">

        <input type="hidden" name="action" value="save">

        <!-- INFORMATIONS DE LA FACTURE -->

        <h2>Informations générales</h2>

        <div class="form-group">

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

                <input type="date"
                       name="date"
                       id="dateFacture"
                       required>
            </div>

        </div>

        <!-- LIGNES DE FACTURE -->

        <h2>Lignes de facture</h2>

        <table>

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
                        <input type="text"
                               name="designation"
                               placeholder="Produit / Service"
                               required>
                    </td>

                    <td>
                        <input type="number"
                               name="quantite"
                               class="quantite"
                               min="1"
                               value="1"
                               required>
                    </td>

                    <td>
                        <input type="number"
                               name="prixUnitaire"
                               class="prix"
                               min="0.01"
                               step="0.01"
                               placeholder="0.00"
                               required>
                    </td>

                    <td class="sousTotal">0.00 DH</td>

                    <td>
                        <button type="button"
                                class="delete"
                                onclick="supprimerLigne(this)">
                            X
                        </button>
                    </td>

                </tr>

            </tbody>

        </table>

        <br>

        <button type="button"
                class="add"
                onclick="ajouterLigne()">
            + Ajouter une ligne
        </button>

        <!-- TOTAL -->

        <div class="total">
            Total : <span id="total">0.00</span> DH
        </div>

        <!-- ACTIONS -->

        <div class="actions">

            <button type="submit" class="save">
                Enregistrer la facture
            </button>

            <a class="cancel"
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

        ligne.innerHTML = `
            <td>
                <input type="text"
                       name="designation"
                       placeholder="Produit / Service"
                       required>
            </td>

            <td>
                <input type="number"
                       name="quantite"
                       class="quantite"
                       min="1"
                       value="1"
                       required>
            </td>

            <td>
                <input type="number"
                       name="prixUnitaire"
                       class="prix"
                       min="0.01"
                       step="0.01"
                       placeholder="0.00"
                       required>
            </td>

            <td class="sousTotal">0.00 DH</td>

            <td>
                <button type="button"
                        class="delete"
                        onclick="supprimerLigne(this)">
                    X
                </button>
            </td>
        `;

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

        document.querySelectorAll(".ligne").forEach(ligne => {

            const quantite =
                parseFloat(ligne.querySelector(".quantite").value) || 0;

            const prix =
                parseFloat(ligne.querySelector(".prix").value) || 0;

            const sousTotal = quantite * prix;

            ligne.querySelector(".sousTotal").textContent =
                sousTotal.toFixed(2) + " DH";

            total += sousTotal;
        });

        document.getElementById("total").textContent =
            total.toFixed(2);
    }

    document.addEventListener("input", function(e) {

        if (e.target.classList.contains("quantite") ||
            e.target.classList.contains("prix")) {

            calculerTotal();
        }
    });

    // Date du jour par défaut
    document.getElementById("dateFacture").value =
        new Date().toISOString().split("T")[0];

</script>

</body>
</html>