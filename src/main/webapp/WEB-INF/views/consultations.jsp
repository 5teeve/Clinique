<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.Consultation" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Consultations</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        @SuppressWarnings("unchecked")
        List<Consultation> consultations = (List<Consultation>) request.getAttribute("consultations");
        String message = (String) request.getAttribute("message");
        String erreur = (String) request.getAttribute("erreur");
    %>
    <div class="actions" style="justify-content: space-between; margin-bottom: 1rem;">
        <h1 style="margin: 0;">Consultations</h1>
        <a class="btn" href="<%= request.getContextPath() %>/app/consultations/new">+ Nouvelle consultation</a>
    </div>
    <% if (message != null) { %><div class="alerte alerte-succes"><%= Html.escape(message) %></div><% } %>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <% if (consultations == null || consultations.isEmpty()) { %>
        <div class="carte"><p class="vide">Aucune consultation enregistree.</p></div>
    <% } else { %>
        <div class="carte" style="padding: 0; overflow-x: auto;">
            <table>
                <thead><tr><th>#</th><th>Patient</th><th>Docteur</th><th>Etablissement</th><th>Date</th><th>Actions</th></tr></thead>
                <tbody>
                <% for (Consultation consultation : consultations) { %>
                    <tr>
                        <td><%= consultation.getId() %></td>
                        <td><%= consultation.getIdPatient() %></td>
                        <td><%= consultation.getIdDocteur() %></td>
                        <td><%= consultation.getIdEtablissement() %></td>
                        <td><%= Html.escape(consultation.getDate() == null ? "" : consultation.getDate().toString()) %></td>
                        <td><div class="actions">
                            <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/consultations/edit?id=<%= consultation.getId() %>">Modifier</a>
                            <form method="post" action="<%= request.getContextPath() %>/app/consultations/delete" onsubmit="return confirm('Supprimer cette consultation ?');">
                                <input type="hidden" name="id" value="<%= consultation.getId() %>">
                                <button type="submit" class="danger">Supprimer</button>
                            </form>
                        </div></td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        </div>
    <% } %>
</main>
</body>
</html>
