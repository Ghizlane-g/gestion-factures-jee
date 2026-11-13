
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des factures</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
            background: #f5f6fa;
        }

        h1 {
            color: #26354a;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background: #26354a;
            color: white;
        }

        a, button {
            padding: 8px 12px;
            text-decoration: none;
            border: none;
            cursor: pointer;
            border-radius: 4px;
        }

        .new {
            display: inline-block;
            background: #198754;
            color: white;
            margin-bottom: 20px;
        }

        .edit {
            background: #0d6efd;
            color: white;
        }

        .delete {
            background: #dc3545;
            color: white;
        }
    </style>
</head>

<body>

<h1>Gestion des factures</h1>

<c:if test="${not empty erreur}">
    <p style="color:red;">${erreur}</p>
</c:if>

<a class="new"
   href="<%= request.getContextPath() %>/factures?action=new">
    + Nouvelle facture
</a>

<table>

    <thead>
        <tr>
            <th>ID</th>
            <th>Date</th>
            <th>Client</th>
            <th>Actions</th>
        </tr>
    </thead>

    <tbody>

        <c:forEach var="f" items="${factures}">

            <tr>
                <td>${f.id}</td>

                <td>
                    <fmt:formatDate value="${f.date}"
                                    pattern="dd/MM/yyyy"/>
                </td>

                <td>
                    ${f.client.nom} ${f.client.prenom}
                </td>

                <td>

                    <a class="edit"
                       href="<%= request.getContextPath() %>/factures?action=edit&id=${f.id}">
                        Modifier
                    </a>

                    <form action="<%= request.getContextPath() %>/factures"
                          method="post"
                          style="display:inline;">

                        <input type="hidden"
                               name="action"
                               value="delete">

                        <input type="hidden"
                               name="id"
                               value="${f.id}">

                        <button class="delete" type="submit"
                                onclick="return confirm('Voulez-vous supprimer cette facture ?');">
                            Supprimer
                        </button>

                    </form>

                </td>
            </tr>

        </c:forEach>

        <c:if test="${empty factures}">
            <tr>
                <td colspan="4">Aucune facture trouvée.</td>
            </tr>
        </c:if>

    </tbody>

</table>

<br>

<a href="<%= request.getContextPath() %>/clients">
    Retour aux clients
</a>

</body>
</html>