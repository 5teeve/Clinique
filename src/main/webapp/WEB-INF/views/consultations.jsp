<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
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
    <title>Clinique - Consultations</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        @SuppressWarnings("unchecked")
        List<Consultation> consultations = (List<Consultation>) request.getAttribute("consultations");
        @SuppressWarnings("unchecked") List<Patient> patients = (List<Patient>) request.getAttribute("patients");
        @SuppressWarnings("unchecked") List<Docteur> docteurs = (List<Docteur>) request.getAttribute("docteurs");
        @SuppressWarnings("unchecked") List<Etablissement> etablissements = (List<Etablissement>) request.getAttribute("etablissements");
        Map<Integer, String> nomsPatients = new HashMap<>();
        Map<Integer, String> nomsDocteurs = new HashMap<>();
        Map<Integer, String> nomsEtablissements = new HashMap<>();
        if (patients != null) for (Patient patient : patients) nomsPatients.put(patient.getId(), patient.getNom());
        if (docteurs != null) for (Docteur docteur : docteurs) nomsDocteurs.put(docteur.getId(), docteur.getNom());
        if (etablissements != null) for (Etablissement etablissement : etablissements) nomsEtablissements.put(etablissement.getId(), etablissement.getNom());
        String message = (String) request.getAttribute("message");
        String erreur = (String) request.getAttribute("erreur");
    %>
    <div class="entete-liste">
        <h1>Consultations</h1>
        <a class="btn" href="<%= request.getContextPath() %>/app/consultations/new">+ Nouvelle consultation</a>
    </div>
    <% if (message != null) { %><div class="alerte alerte-succes"><%= Html.escape(message) %></div><% } %>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <% if (consultations == null || consultations.isEmpty()) { %>
        <div class="carte"><p class="vide">Aucune consultation enregistree.</p></div>
    <% } else { %>
        <div class="carte table-responsive" role="region" aria-label="Liste des consultations" tabindex="0">
            <table class="table-liste table-consultations">
                <thead><tr><th>#</th><th>Patient</th><th>Docteur</th><th>Etablissement</th><th>Date</th><th>Paramètres</th><th>Actions</th></tr></thead>
                <tbody>
                <% for (Consultation consultation : consultations) { %>
                    <tr>
                        <td><%= consultation.getId() %></td>
                        <td><%= Html.escape(nomsPatients.getOrDefault(consultation.getIdPatient(), "Patient #" + consultation.getIdPatient())) %></td>
                        <td><%= Html.escape(nomsDocteurs.getOrDefault(consultation.getIdDocteur(), "Docteur #" + consultation.getIdDocteur())) %></td>
                        <td><%= Html.escape(nomsEtablissements.getOrDefault(consultation.getIdEtablissement(), "Établissement #" + consultation.getIdEtablissement())) %></td>
                        <td><%= Html.escape(consultation.getDate() == null ? "" : consultation.getDate().toString()) %></td>
                        <td><%= consultation.getTemperature() == null ? "-" : consultation.getTemperature() + " °C · " + consultation.getPoids() + " kg · " + consultation.getAge() + " ans · " + consultation.getBpm() + " bpm · " + consultation.getTensionHaute() + "/" + consultation.getTensionBasse() %></td>
                        <td><div class="actions">
                            <a class="btn" href="<%= request.getContextPath() %>/app/consultations/show?id=<%= consultation.getId() %>">Detail</a>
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
