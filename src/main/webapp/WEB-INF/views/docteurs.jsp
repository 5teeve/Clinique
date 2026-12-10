<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.Docteur" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Docteurs</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        @SuppressWarnings("unchecked")
        List<Docteur> docteurs = (List<Docteur>) request.getAttribute("docteurs");
        String message = (String) request.getAttribute("message");
        String erreur = (String) request.getAttribute("erreur");
    %>
    <div class="actions" style="justify-content: space-between; margin-bottom: 1rem;">
        <h1 style="margin: 0;">Docteurs</h1>
        <a class="btn" href="<%= request.getContextPath() %>/app/docteurs/new">+ Nouveau docteur</a>
    </div>
    <% if (message != null) { %><div class="alerte alerte-succes"><%= Html.escape(message) %></div><% } %>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <% if (docteurs == null || docteurs.isEmpty()) { %>
        <div class="carte"><p class="vide">Aucun docteur enregistre.</p></div>
    <% } else { %>
        <div class="carte" style="padding: 0; overflow-x: auto;">
            <table>
                <thead><tr><th>#</th><th>Nom</th><th>Actions</th></tr></thead>
                <tbody>
                <% for (Docteur docteur : docteurs) { %>
                    <tr>
                        <td><%= docteur.getId() %></td>
                        <td><%= Html.escape(docteur.getNom()) %></td>
                        <td><div class="actions">
                            <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/docteurs/edit?id=<%= docteur.getId() %>">Modifier</a>
                            <form method="post" action="<%= request.getContextPath() %>/app/docteurs/delete" onsubmit="return confirm('Supprimer ce docteur ?');">
                                <input type="hidden" name="id" value="<%= docteur.getId() %>">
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
