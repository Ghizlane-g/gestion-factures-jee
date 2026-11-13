<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ page import="java.util.List" %>
<%@ page import="com.gestionfactures.model.Client" %>

<%
    List<Client> liste = (List<Client>) request.getAttribute("clients");
    String pageTitle = "Gestion des Clients";
    String active = "clients";
%>
<%@ include file="/includes/header.jspf" %>

<div class="card">

    <div class="card-head">
        <h1>Liste des clients</h1>
        <a class="btn btn-primary"
           href="<%= request.getContextPath() %>/clients?action=new">
            + Ajouter un client
        </a>
    </div>

    <table>
        <thead>
            <tr>
                <th>#</th>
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

                <td class="actions-cell">
                    <a class="btn btn-primary btn-sm"
                       href="<%= request.getContextPath() %>/clients?action=edit&id=<%= c.getId() %>">
                        ✏️ Modifier
                    </a>

                    <form action="<%= request.getContextPath() %>/clients"
                          method="post"
                          onsubmit="return confirm('Voulez-vous vraiment supprimer ce client ?');">

                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= c.getId() %>">

                        <button type="submit" class="btn btn-danger btn-sm">
                            🗑️ Supprimer
                        </button>
                    </form>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="7" class="empty">Aucun client trouvé. Cliquez sur « Ajouter un client » pour commencer.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>

</div>

<%@ include file="/includes/footer.jspf" %>