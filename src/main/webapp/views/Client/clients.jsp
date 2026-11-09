
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.gestionfactures.model.Client" %>

<%
    List<Client> liste = (List<Client>) request.getAttribute("clients");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des clients</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
            background-color: #f5f6fa;
        }

        h1 {
            color: #2c3e50;
        }

        .btn {
            display: inline-block;
            padding: 9px 14px;
            margin: 5px;
            text-decoration: none;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            color: white;
        }

        .ajouter { background-color: #27ae60; }
        .modifier { background-color: #2980b9; }
        .supprimer { background-color: #e74c3c; }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            margin-top: 20px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: left;
        }

        th {
            background-color: #34495e;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        form {
            display: inline;
        }
    </style>
</head>

<body>

<h1>Gestion des clients</h1>

<a class="btn ajouter"
   href="<%= request.getContextPath() %>/clients?action=new">
    + Ajouter un client
</a>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Email</th>
            <th>Téléphone</th>
            <th>Adresse</th>
            <th>Actions</th>
        </tr>
    </thead>

    <tbody>
    <%
        if (liste != null && !liste.isEmpty()) {
            for (Client c : liste) {
    %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getNom() %></td>
            <td><%= c.getPrenom() %></td>
            <td><%= c.getEmail() %></td>
            <td><%= c.getTelephone() %></td>
            <td><%= c.getAdresse() %></td>

            <td>
                <a class="btn modifier"
                   href="<%= request.getContextPath() %>/clients?action=edit&id=<%= c.getId() %>">
                    Modifier
                </a>

                <form action="<%= request.getContextPath() %>/clients"
                      method="post"
                      onsubmit="return confirm('Voulez-vous vraiment supprimer ce client ?');">

                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="<%= c.getId() %>">

                    <button type="submit" class="btn supprimer">
                        Supprimer
                    </button>
                </form>
            </td>
        </tr>
    <%
            }
        } else {
    %>
        <tr>
            <td colspan="7">Aucun client trouvé.</td>
        </tr>
    <%
        }
    %>
    </tbody>
</table>

</body>
</html>
