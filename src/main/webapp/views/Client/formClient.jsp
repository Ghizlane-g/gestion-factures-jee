<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ page import="com.gestionfactures.model.Client" %>

<%
    Client client = (Client) request.getAttribute("client");

    boolean modification = (client != null);

    String action = modification ? "update" : "save";

    String pageTitle = modification ? "Modifier un client" : "Ajouter un client";
    String active = "clients";
%>
<%@ include file="/includes/header.jspf" %>

<div class="card" style="max-width: 560px; margin: auto;">

    <div class="card-head">
        <h1><%= pageTitle %></h1>
    </div>

    <form action="<%= request.getContextPath() %>/clients" method="post">

        <input type="hidden" name="action" value="<%= action %>">

        <% if (modification) { %>
            <input type="hidden" name="id" value="<%= client.getId() %>">
        <% } %>

        <div style="margin-bottom:16px;">
            <label>Nom :</label>
            <input type="text" name="nom"
                   value="<%= modification ? client.getNom() : "" %>"
                   required>
        </div>

        <div style="margin-bottom:16px;">
            <label>Prénom :</label>
            <input type="text" name="prenom"
                   value="<%= modification ? client.getPrenom() : "" %>"
                   required>
        </div>

        <div style="margin-bottom:16px;">
            <label>Email :</label>
            <input type="email" name="email"
                   value="<%= modification ? client.getEmail() : "" %>"
                   required>
        </div>

        <div style="margin-bottom:16px;">
            <label>Téléphone :</label>
            <input type="text" name="telephone"
                   value="<%= modification ? client.getTelephone() : "" %>">
        </div>

        <div style="margin-bottom:22px;">
            <label>Adresse :</label>
            <input type="text" name="adresse"
                   value="<%= modification ? client.getAdresse() : "" %>">
        </div>

        <div style="display:flex; gap:10px;">
            <button type="submit" class="btn btn-success">
                <%= modification ? "Enregistrer les modifications" : "Ajouter" %>
            </button>

            <a class="btn btn-grey"
               href="<%= request.getContextPath() %>/clients">
                Annuler
            </a>
        </div>

    </form>

</div>

<%@ include file="/includes/footer.jspf" %>