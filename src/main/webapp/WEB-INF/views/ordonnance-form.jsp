<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="com.projet.model.Ordonnance" %>
<%@ page import="com.projet.model.Consultation" %>
<%@ page import="com.projet.model.Patient" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Ordonnance</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        Ordonnance ordonnance = (Ordonnance) request.getAttribute("ordonnance");
        boolean edition = ordonnance != null && ordonnance.getId() > 0;
        String erreur = (String) request.getAttribute("erreur");
        @SuppressWarnings("unchecked")
        List<Consultation> consultations = (List<Consultation>) request.getAttribute("consultations");
        @SuppressWarnings("unchecked") List<Patient> patients = (List<Patient>) request.getAttribute("patients");
        Map<Integer, String> patientsParId = new HashMap<>();
        if (patients != null) for (Patient patient : patients) patientsParId.put(patient.getId(), patient.getNom());
    %>
    <h1><%= edition ? "Modifier l'ordonnance #" + ordonnance.getId() : "Nouvelle ordonnance" %></h1>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <div class="carte">
        <form method="post" action="<%= request.getContextPath() %>/app/ordonnances/save" class="champ">
            <% if (edition) { %><input type="hidden" name="id" value="<%= ordonnance.getId() %>"><% } %>
            <div class="ligne">
                <label for="idConsultation">Consultation</label>
                <select id="idConsultation" name="idConsultation" required>
                    <option value="">Choisir une consultation</option>
                    <% if (consultations != null) { for (Consultation consultation : consultations) { %>
                        <option value="<%= consultation.getId() %>" <%= ordonnance != null && ordonnance.getIdConsultation() == consultation.getId() ? "selected" : "" %>>
                            Consultation du <%= Html.escape(consultation.getDate() == null ? "" : consultation.getDate().toString()) %> — <%= Html.escape(patientsParId.getOrDefault(consultation.getIdPatient(), "Patient #" + consultation.getIdPatient())) %>
                        </option>
                    <% } } %>
                </select>
            </div>
            <div class="actions">
                <button type="submit">Enregistrer</button>
                <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/ordonnances">Annuler</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
