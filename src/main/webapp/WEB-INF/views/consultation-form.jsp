<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.Consultation" %>
<%@ page import="com.projet.model.Patient" %>
<%@ page import="com.projet.model.Docteur" %>
<%@ page import="com.projet.model.Etablissement" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Consultation</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        Consultation consultation = (Consultation) request.getAttribute("consultation");
        boolean edition = consultation != null && consultation.getId() > 0;
        String erreur = (String) request.getAttribute("erreur");
        String dateValue = (String) request.getAttribute("dateValue");
        @SuppressWarnings("unchecked")
        List<Patient> patients = (List<Patient>) request.getAttribute("patients");
        @SuppressWarnings("unchecked")
        List<Docteur> docteurs = (List<Docteur>) request.getAttribute("docteurs");
        @SuppressWarnings("unchecked")
        List<Etablissement> etablissements = (List<Etablissement>) request.getAttribute("etablissements");
    %>
    <h1><%= edition ? "Modifier la consultation #" + consultation.getId() : "Nouvelle consultation" %></h1>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <div class="carte">
        <form method="post" action="<%= request.getContextPath() %>/app/consultations/save" class="champ">
            <% if (edition) { %><input type="hidden" name="id" value="<%= consultation.getId() %>"><% } %>
            <div class="ligne">
                <label for="idPatient">Patient</label>
                <select id="idPatient" name="idPatient" required>
                    <option value="">Choisir un patient</option>
                    <% if (patients != null) { for (Patient patient : patients) { %>
                        <option value="<%= patient.getId() %>" <%= consultation != null && consultation.getIdPatient() == patient.getId() ? "selected" : "" %>>
                            #<%= patient.getId() %> - <%= Html.escape(patient.getNom()) %>
                        </option>
                    <% } } %>
                </select>
            </div>
            <div class="ligne">
                <label for="idDocteur">Docteur</label>
                <select id="idDocteur" name="idDocteur" required>
                    <option value="">Choisir un docteur</option>
                    <% if (docteurs != null) { for (Docteur docteur : docteurs) { %>
                        <option value="<%= docteur.getId() %>" <%= consultation != null && consultation.getIdDocteur() == docteur.getId() ? "selected" : "" %>>
                            #<%= docteur.getId() %> - <%= Html.escape(docteur.getNom()) %>
                        </option>
                    <% } } %>
                </select>
            </div>
            <div class="ligne">
                <label for="idEtablissement">Etablissement</label>
                <select id="idEtablissement" name="idEtablissement" required>
                    <option value="">Choisir un etablissement</option>
                    <% if (etablissements != null) { for (Etablissement etablissement : etablissements) { %>
                        <option value="<%= etablissement.getId() %>" <%= consultation != null && consultation.getIdEtablissement() == etablissement.getId() ? "selected" : "" %>>
                            #<%= etablissement.getId() %> - <%= Html.escape(etablissement.getNom()) %>
                        </option>
                    <% } } %>
                </select>
            </div>
            <div class="ligne">
                <label for="date">Date</label>
                <input type="datetime-local" id="date" name="date" required value="<%= Html.escape(dateValue) %>">
            </div>
            <div class="actions">
                <button type="submit">Enregistrer</button>
                <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/consultations">Annuler</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
