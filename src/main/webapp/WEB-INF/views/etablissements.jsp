<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.Etablissement" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Etablissements</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        @SuppressWarnings("unchecked")
        List<Etablissement> etablissements = (List<Etablissement>) request.getAttribute("etablissements");
        String message = (String) request.getAttribute("message");
        String erreur = (String) request.getAttribute("erreur");
    %>
    <div class="actions" style="justify-content: space-between; margin-bottom: 1rem;">
        <h1 style="margin: 0;">Etablissements</h1>
        <a class="btn" href="<%= request.getContextPath() %>/app/etablissements/new">+ Nouvel etablissement</a>
    </div>
    <% if (message != null) { %><div class="alerte alerte-succes"><%= Html.escape(message) %></div><% } %>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <% if (etablissements == null || etablissements.isEmpty()) { %>
        <div class="carte"><p class="vide">Aucun etablissement enregistre.</p></div>
    <% } else { %>
        <div class="carte" style="padding: 0; overflow-x: auto;">
            <table>
                <thead><tr><th>#</th><th>Nom</th><th>Adresse</th><th>Actions</th></tr></thead>
                <tbody>
                <% for (Etablissement etablissement : etablissements) { %>
                    <tr>
                        <td><%= etablissement.getId() %></td>
                        <td><%= Html.escape(etablissement.getNom()) %></td>
                        <td><%= Html.escape(etablissement.getAdresse()) %></td>
                        <td><div class="actions">
                            <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/etablissements/edit?id=<%= etablissement.getId() %>">Modifier</a>
                            <form method="post" action="<%= request.getContextPath() %>/app/etablissements/delete" onsubmit="return confirm('Supprimer cet etablissement ?');">
                                <input type="hidden" name="id" value="<%= etablissement.getId() %>">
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
