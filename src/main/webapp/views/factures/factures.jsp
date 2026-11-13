<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<%
    String pageTitle = "Gestion des Factures";
    String active = "factures";
%>
<%@ include file="/includes/header.jspf" %>

<div class="card">

    <div class="card-head">
        <h1>Liste des factures</h1>
        <a class="btn btn-primary"
           href="<%= request.getContextPath() %>/factures?action=new">
            + Nouvelle facture
        </a>
    </div>

    <c:if test="${not empty erreur}">
        <div class="alert-error">${erreur}</div>
    </c:if>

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
                        <fmt:formatDate value="${f.date}" pattern="dd/MM/yyyy"/>
                    </td>

                    <td>${f.client.nom} ${f.client.prenom}</td>

                    <td class="actions-cell">

                        <a class="btn btn-primary btn-sm"
                           href="<%= request.getContextPath() %>/factures?action=edit&id=${f.id}">
                            ✏️ Modifier
                        </a>

                        <form action="<%= request.getContextPath() %>/factures"
                              method="post">

                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="id" value="${f.id}">

                            <button class="btn btn-danger btn-sm" type="submit"
                                    onclick="return confirm('Voulez-vous supprimer cette facture ?');">
                                🗑️ Supprimer
                            </button>

                        </form>

                    </td>
                </tr>
            </c:forEach>

            <c:if test="${empty factures}">
                <tr>
                    <td colspan="4" class="empty">Aucune facture trouvée.</td>
                </tr>
            </c:if>

        </tbody>
    </table>

</div>

<%@ include file="/includes/footer.jspf" %>