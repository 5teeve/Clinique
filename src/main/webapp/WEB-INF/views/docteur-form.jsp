<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.projet.model.Docteur" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Docteur</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        Docteur docteur = (Docteur) request.getAttribute("docteur");
        boolean edition = docteur != null && docteur.getId() > 0;
        String erreur = (String) request.getAttribute("erreur");
    %>
    <h1><%= edition ? "Modifier le docteur #" + docteur.getId() : "Nouveau docteur" %></h1>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <div class="carte">
        <form method="post" action="<%= request.getContextPath() %>/app/docteurs/save" class="champ">
            <% if (edition) { %><input type="hidden" name="id" value="<%= docteur.getId() %>"><% } %>
            <div class="ligne">
                <label for="nom">Nom</label>
                <input type="text" id="nom" name="nom" maxlength="255" required value="<%= Html.escape(docteur == null ? null : docteur.getNom()) %>">
            </div>
            <div class="actions">
                <button type="submit">Enregistrer</button>
                <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/docteurs">Annuler</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
