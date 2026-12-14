<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.OrdonnanceFille" %>
<%@ page import="com.projet.model.Ordonnance" %>
<%@ page import="com.projet.model.Medicament" %>
<%@ page import="com.projet.model.Consultation" %>
<%@ page import="com.projet.model.Patient" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Ligne d'ordonnance</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        OrdonnanceFille ligne = (OrdonnanceFille) request.getAttribute("ligne");
        boolean edition = ligne != null && ligne.getId() > 0;
        String erreur = (String) request.getAttribute("erreur");
        @SuppressWarnings("unchecked")
        List<Ordonnance> ordonnances = (List<Ordonnance>) request.getAttribute("ordonnances");
        @SuppressWarnings("unchecked")
        List<Medicament> medicaments = (List<Medicament>) request.getAttribute("medicaments");
        @SuppressWarnings("unchecked") List<Consultation> consultations = (List<Consultation>) request.getAttribute("consultations");
        @SuppressWarnings("unchecked") List<Patient> patients = (List<Patient>) request.getAttribute("patients");
        java.util.Map<Integer, Consultation> consultationsParId = new java.util.HashMap<>();
        java.util.Map<Integer, String> patientsParId = new java.util.HashMap<>();
        if (consultations != null) for (Consultation consultation : consultations) consultationsParId.put(consultation.getId(), consultation);
        if (patients != null) for (Patient patient : patients) patientsParId.put(patient.getId(), patient.getNom());
    %>
    <h1><%= edition ? "Modifier la ligne #" + ligne.getId() : "Nouvelle ligne d'ordonnance" %></h1>
    <% if (erreur != null) { %><div class="alerte alerte-erreur"><%= Html.escape(erreur) %></div><% } %>
    <div class="carte">
        <form method="post" action="<%= request.getContextPath() %>/app/ordonnance-lignes/save" class="champ">
            <% if (edition) { %><input type="hidden" name="id" value="<%= ligne.getId() %>"><% } %>
            <div class="ligne">
                <label for="idOrdonnance">Ordonnance</label>
                <select id="idOrdonnance" name="idOrdonnance" required>
                    <option value="">Choisir une ordonnance</option>
                    <% if (ordonnances != null) { for (Ordonnance ordonnance : ordonnances) { %>
                        <option value="<%= ordonnance.getId() %>" <%= ligne != null && ligne.getIdOrdonnance() == ordonnance.getId() ? "selected" : "" %>>
                            <% Consultation consultation = consultationsParId.get(ordonnance.getIdConsultation()); %>
                            <% if (consultation == null) { %>Ordonnance #<%= ordonnance.getId() %><% } else { %>
                                Ordonnance #<%= ordonnance.getId() %> — <%= Html.escape(patientsParId.getOrDefault(consultation.getIdPatient(), "Patient #" + consultation.getIdPatient())) %>, <%= Html.escape(consultation.getDate() == null ? "" : consultation.getDate().toString()) %>
                            <% } %>
                        </option>
                    <% } } %>
                </select>
            </div>
            <div class="ligne">
                <label for="idMedicament">Medicament</label>
                <select id="idMedicament" name="idMedicament" required>
                    <option value="">Choisir un medicament</option>
                    <% if (medicaments != null) { for (Medicament medicament : medicaments) { %>
                        <option value="<%= medicament.getId() %>" <%= ligne != null && ligne.getIdMedicament() == medicament.getId() ? "selected" : "" %>>
                            <%= Html.escape(medicament.getNom()) %> — <%= Html.escape(medicament.getPosologie()) %>
                        </option>
                    <% } } %>
                </select>
            </div>
            <div class="ligne">
                <label for="quantite">Quantite</label>
                <input type="number" id="quantite" name="quantite" min="1" required value="<%= ligne == null ? "" : ligne.getQuantite() %>">
            </div>
            <div class="actions">
                <button type="submit">Enregistrer</button>
                <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/ordonnance-lignes">Annuler</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
