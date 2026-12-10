<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.projet.model.Etablissement" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Etablissement</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        Etablissement etablissement = (Etablissement) request.getAttribute("etablissement");
        boolean edition = etablissement != null && etablissement.getId() > 0;
        String erreur = (String) request.getAttribute("erreur");
    %>
    <h1><%= edition ? "Modifier l'etablissement #" + etablissement.getId() : "Nouvel etablissement" %></h1>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <div class="carte">
        <form method="post" action="<%= request.getContextPath() %>/app/etablissements/save" class="champ">
            <% if (edition) { %><input type="hidden" name="id" value="<%= etablissement.getId() %>"><% } %>
            <div class="ligne">
                <label for="nom">Nom</label>
                <input type="text" id="nom" name="nom" maxlength="255" required value="<%= Html.escape(etablissement == null ? null : etablissement.getNom()) %>">
            </div>
            <div class="ligne">
                <label for="adresse">Adresse</label>
                <input type="text" id="adresse" name="adresse" maxlength="255" value="<%= Html.escape(etablissement == null ? null : etablissement.getAdresse()) %>">
            </div>
            <div class="actions">
                <button type="submit">Enregistrer</button>
                <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/etablissements">Annuler</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
