<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.Ordonnance" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Ordonnances</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        @SuppressWarnings("unchecked")
        List<Ordonnance> ordonnances = (List<Ordonnance>) request.getAttribute("ordonnances");
        String message = (String) request.getAttribute("message");
        String erreur = (String) request.getAttribute("erreur");
    %>
    <div class="actions" style="justify-content: space-between; margin-bottom: 1rem;">
        <h1 style="margin: 0;">Ordonnances</h1>
        <a class="btn" href="<%= request.getContextPath() %>/app/ordonnances/new">+ Nouvelle ordonnance</a>
    </div>
    <% if (message != null) { %><div class="alerte alerte-succes"><%= Html.escape(message) %></div><% } %>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <% if (ordonnances == null || ordonnances.isEmpty()) { %>
        <div class="carte"><p class="vide">Aucune ordonnance enregistree.</p></div>
    <% } else { %>
        <div class="carte" style="padding: 0; overflow-x: auto;">
            <table>
                <thead><tr><th>#</th><th>Consultation</th><th>Actions</th></tr></thead>
                <tbody>
                <% for (Ordonnance ordonnance : ordonnances) { %>
                    <tr>
                        <td><%= ordonnance.getId() %></td>
                        <td><%= ordonnance.getIdConsultation() %></td>
                        <td><div class="actions">
                            <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/ordonnances/edit?id=<%= ordonnance.getId() %>">Modifier</a>
                            <form method="post" action="<%= request.getContextPath() %>/app/ordonnances/delete" onsubmit="return confirm('Supprimer cette ordonnance ?');">
                                <input type="hidden" name="id" value="<%= ordonnance.getId() %>">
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
