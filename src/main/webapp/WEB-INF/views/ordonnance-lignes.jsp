<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.OrdonnanceFille" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Lignes d'ordonnance</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        @SuppressWarnings("unchecked")
        List<OrdonnanceFille> lignes = (List<OrdonnanceFille>) request.getAttribute("lignes");
        String message = (String) request.getAttribute("message");
        String erreur = (String) request.getAttribute("erreur");
    %>
    <div class="actions" style="justify-content: space-between; margin-bottom: 1rem;">
        <h1 style="margin: 0;">Lignes d'ordonnance</h1>
        <a class="btn" href="<%= request.getContextPath() %>/app/ordonnance-lignes/new">+ Nouvelle ligne</a>
    </div>
    <% if (message != null) { %><div class="alerte alerte-succes"><%= Html.escape(message) %></div><% } %>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <% if (lignes == null || lignes.isEmpty()) { %>
        <div class="carte"><p class="vide">Aucune ligne d'ordonnance enregistree.</p></div>
    <% } else { %>
        <div class="carte" style="padding: 0; overflow-x: auto;">
            <table>
                <thead><tr><th>#</th><th>Ordonnance</th><th>Medicament</th><th>Quantite</th><th>Actions</th></tr></thead>
                <tbody>
                <% for (OrdonnanceFille ligne : lignes) { %>
                    <tr>
                        <td><%= ligne.getId() %></td>
                        <td><%= ligne.getIdOrdonnance() %></td>
                        <td><%= ligne.getIdMedicament() %></td>
                        <td><%= ligne.getQuantite() %></td>
                        <td><div class="actions">
                            <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/ordonnance-lignes/edit?id=<%= ligne.getId() %>">Modifier</a>
                            <form method="post" action="<%= request.getContextPath() %>/app/ordonnance-lignes/delete" onsubmit="return confirm('Supprimer cette ligne ?');">
                                <input type="hidden" name="id" value="<%= ligne.getId() %>">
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
