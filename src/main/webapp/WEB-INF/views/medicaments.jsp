<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.Medicament" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Medicaments</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        @SuppressWarnings("unchecked")
        List<Medicament> medicaments = (List<Medicament>) request.getAttribute("medicaments");
        String message = (String) request.getAttribute("message");
        String erreur = (String) request.getAttribute("erreur");
    %>
    <div class="actions" style="justify-content: space-between; margin-bottom: 1rem;">
        <h1 style="margin: 0;">Medicaments</h1>
        <a class="btn" href="<%= request.getContextPath() %>/app/medicaments/new">+ Nouveau medicament</a>
    </div>
    <% if (message != null) { %><div class="alerte alerte-succes"><%= Html.escape(message) %></div><% } %>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <% if (medicaments == null || medicaments.isEmpty()) { %>
        <div class="carte"><p class="vide">Aucun medicament enregistre.</p></div>
    <% } else { %>
        <div class="carte" style="padding: 0; overflow-x: auto;">
            <table>
                <thead><tr><th>#</th><th>Nom</th><th>Posologie</th><th>Actions</th></tr></thead>
                <tbody>
                <% for (Medicament medicament : medicaments) { %>
                    <tr>
                        <td><%= medicament.getId() %></td>
                        <td><%= Html.escape(medicament.getNom()) %></td>
                        <td><%= Html.escape(medicament.getPosologie()) %></td>
                        <td><div class="actions">
                            <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/medicaments/edit?id=<%= medicament.getId() %>">Modifier</a>
                            <form method="post" action="<%= request.getContextPath() %>/app/medicaments/delete" onsubmit="return confirm('Supprimer ce medicament ?');">
                                <input type="hidden" name="id" value="<%= medicament.getId() %>">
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
