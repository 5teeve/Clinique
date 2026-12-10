<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.projet.model.Medicament" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Medicament</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        Medicament medicament = (Medicament) request.getAttribute("medicament");
        boolean edition = medicament != null && medicament.getId() > 0;
        String erreur = (String) request.getAttribute("erreur");
    %>
    <h1><%= edition ? "Modifier le medicament #" + medicament.getId() : "Nouveau medicament" %></h1>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <div class="carte">
        <form method="post" action="<%= request.getContextPath() %>/app/medicaments/save" class="champ">
            <% if (edition) { %><input type="hidden" name="id" value="<%= medicament.getId() %>"><% } %>
            <div class="ligne">
                <label for="nom">Nom</label>
                <input type="text" id="nom" name="nom" maxlength="255" required value="<%= Html.escape(medicament == null ? null : medicament.getNom()) %>">
            </div>
            <div class="ligne">
                <label for="posologie">Posologie</label>
                <input type="text" id="posologie" name="posologie" maxlength="255" value="<%= Html.escape(medicament == null ? null : medicament.getPosologie()) %>">
            </div>
            <div class="actions">
                <button type="submit">Enregistrer</button>
                <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/medicaments">Annuler</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
