
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.gestionfactures.model.Client" %>

<%
    Client client = (Client) request.getAttribute("client");

    boolean modification = (client != null);

    String action = modification ? "update" : "save";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= modification ? "Modifier un client" : "Ajouter un client" %></title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f6fa;
            margin: 30px;
        }

        .container {
            width: 450px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 8px;
        }

        h1 {
            color: #2c3e50;
            text-align: center;
        }

        label {
            display: block;
            margin-top: 15px;
        }

        input {
            width: 100%;
            padding: 9px;
            margin-top: 5px;
            box-sizing: border-box;
        }

        button, a {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 15px;
            border: none;
            border-radius: 5px;
            text-decoration: none;
            cursor: pointer;
        }

        button {
            background-color: #27ae60;
            color: white;
        }

        a {
            background-color: #7f8c8d;
            color: white;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>
        <%= modification ? "Modifier un client" : "Ajouter un client" %>
    </h1>

    <form action="<%= request.getContextPath() %>/clients" method="post">

        <input type="hidden" name="action" value="<%= action %>">

        <% if (modification) { %>
            <input type="hidden" name="id" value="<%= client.getId() %>">
        <% } %>

        <label>Nom :</label>
        <input type="text" name="nom"
               value="<%= modification ? client.getNom() : "" %>"
               required>

        <label>Prénom :</label>
        <input type="text" name="prenom"
               value="<%= modification ? client.getPrenom() : "" %>"
               required>

        <label>Email :</label>
        <input type="email" name="email"
               value="<%= modification ? client.getEmail() : "" %>"
               required>

        <label>Téléphone :</label>
        <input type="text" name="telephone"
               value="<%= modification ? client.getTelephone() : "" %>">

        <label>Adresse :</label>
        <input type="text" name="adresse"
               value="<%= modification ? client.getAdresse() : "" %>">

        <button type="submit">
            <%= modification ? "Enregistrer les modifications" : "Ajouter" %>
        </button>

        <a href="<%= request.getContextPath() %>/clients">
            Annuler
        </a>

    </form>

</div>

</body>
</html>
