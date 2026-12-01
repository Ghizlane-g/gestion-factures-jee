<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<%
    String pageTitle = "Tableau de Bord";
    String active = "accueil";
%>
<%@ include file="/includes/header.jspf" %>

<style>
    .dash-grid {
        display: grid;
        grid-template-columns: 2fr 1fr;
        gap: 22px;
        align-items: start;
    }

    .welcome {
        background: linear-gradient(120deg, #2f6fed 0%, #5b9bff 100%);
        color: #fff;
        border-radius: 12px;
        padding: 28px 30px;
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 20px;
        box-shadow: 0 2px 10px rgba(20, 40, 75, .12);
    }
    .welcome h1 { margin: 0 0 8px; font-size: 22px; }
    .welcome p  { margin: 0; font-size: 14px; opacity: .92; }
    .welcome .deco { font-size: 64px; }

    .stats {
        display: grid;
        grid-template-columns: repeat(4, 1fr);
        gap: 16px;
        margin-top: 22px;
    }
    .stat {
        background: #fff;
        border-radius: 12px;
        padding: 18px 14px;
        display: flex;
        align-items: center;
        gap: 12px;
        box-shadow: 0 2px 10px rgba(20, 40, 75, .07);
    }
    .stat .icon {
        width: 46px; height: 46px;
        border-radius: 10px;
        display: flex; align-items: center; justify-content: center;
        font-size: 22px;
        flex-shrink: 0;
    }
    .stat .label { font-size: 12px; color: var(--muted); margin-bottom: 4px; }
    .stat .value { font-size: 20px; font-weight: 700; color: var(--navy); }

    .i-blue   { background: #e3edff; }
    .i-green  { background: #def5e8; }
    .i-orange { background: #fff0d6; }
    .i-purple { background: #ece4ff; }

    .last-head {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 14px;
    }
    .last-head h3 { margin: 0; font-size: 16px; color: var(--navy); }
    .last-head a  { font-size: 13px; color: var(--blue); text-decoration: none; }

    .last-item {
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 10px;
        padding: 11px 0;
        border-bottom: 1px solid var(--border);
        font-size: 14px;
    }
    .last-item:last-child { border-bottom: none; }
    .last-item .num  { font-weight: 600; color: var(--navy); }
    .last-item .meta { font-size: 12px; color: var(--muted); }
    .badge {
        background: #e3edff;
        color: var(--blue);
        padding: 4px 10px;
        border-radius: 20px;
        font-size: 12px;
        font-weight: 600;
        white-space: nowrap;
    }

    @media (max-width: 1100px) {
        .dash-grid { grid-template-columns: 1fr; }
        .stats { grid-template-columns: repeat(2, 1fr); }
    }
</style>

<div class="dash-grid">

    <!-- COLONNE GAUCHE -->
    <div>

        <div class="welcome">
            <div>
                <h1>Bienvenue sur votre application de Gestion des Factures !</h1>
                <p>Gérez vos clients, vos factures et consultez vos statistiques facilement.</p>
            </div>
            <div class="deco">🧾</div>
        </div>

        <div class="stats">

            <div class="stat">
                <div class="icon i-blue">👥</div>
                <div>
                    <div class="label">Total Clients</div>
                    <div class="value">${empty totalClients ? 0 : totalClients}</div>
                </div>
            </div>

            <div class="stat">
                <div class="icon i-green">📄</div>
                <div>
                    <div class="label">Total Factures</div>
                    <div class="value">${empty totalFactures ? 0 : totalFactures}</div>
                </div>
            </div>

            <div class="stat">
                <div class="icon i-orange">💰</div>
                <div>
                    <div class="label">Montant Total</div>
                    <div class="value">
                        <fmt:formatNumber value="${empty montantTotal ? 0 : montantTotal}"
                                          minFractionDigits="2" maxFractionDigits="2"/> DH
                    </div>
                </div>
            </div>

            <div class="stat">
                <div class="icon i-purple">📈</div>
                <div>
                    <div class="label">Factures ce mois</div>
                    <div class="value">${empty facturesMois ? 0 : facturesMois}</div>
                </div>
            </div>

        </div>

    </div>

    <!-- COLONNE DROITE : DERNIÈRES FACTURES -->
    <div class="card">

        <div class="last-head">
            <h3>Dernières Factures</h3>
            <a href="<%= request.getContextPath() %>/factures">Voir tout</a>
        </div>

        <c:forEach var="f" items="${dernieresFactures}">
            <div class="last-item">
                <div>
                    <div class="num">FAC-${f.id}</div>
                    <div class="meta">
                        <fmt:formatDate value="${f.date}" pattern="dd/MM/yyyy"/>
                        - ${f.client.nom} ${f.client.prenom}
                    </div>
                </div>
                <span class="badge">Facture</span>
            </div>
        </c:forEach>

        <c:if test="${empty dernieresFactures}">
            <div class="empty">Aucune facture pour le moment.</div>
        </c:if>

    </div>

</div>
S
<%@ include file="/includes/footer.jspf" %>