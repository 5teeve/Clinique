<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="com.projet.model.OrdonnanceFille" %>
<%@ page import="com.projet.model.Ordonnance" %>
<%@ page import="com.projet.model.Consultation" %>
<%@ page import="com.projet.model.Patient" %>
<%@ page import="com.projet.model.Medicament" %>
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
        @SuppressWarnings("unchecked") List<Ordonnance> ordonnances = (List<Ordonnance>) request.getAttribute("ordonnances");
        @SuppressWarnings("unchecked") List<Consultation> consultations = (List<Consultation>) request.getAttribute("consultations");
        @SuppressWarnings("unchecked") List<Patient> patients = (List<Patient>) request.getAttribute("patients");
        @SuppressWarnings("unchecked") List<Medicament> medicaments = (List<Medicament>) request.getAttribute("medicaments");
        Map<Integer, Ordonnance> ordonnancesParId = new HashMap<>();
        Map<Integer, Consultation> consultationsParId = new HashMap<>();
        Map<Integer, String> patientsParId = new HashMap<>();
        Map<Integer, String> medicamentsParId = new HashMap<>();
        if (ordonnances != null) for (Ordonnance ordonnance : ordonnances) ordonnancesParId.put(ordonnance.getId(), ordonnance);
        if (consultations != null) for (Consultation consultation : consultations) consultationsParId.put(consultation.getId(), consultation);
        if (patients != null) for (Patient patient : patients) patientsParId.put(patient.getId(), patient.getNom());
        if (medicaments != null) for (Medicament medicament : medicaments) medicamentsParId.put(medicament.getId(), medicament.getNom());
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
                        <% Ordonnance ordonnance = ordonnancesParId.get(ligne.getIdOrdonnance()); %>
                        <% Consultation consultation = ordonnance == null ? null : consultationsParId.get(ordonnance.getIdConsultation()); %>
                        <td><%= consultation == null ? "Ordonnance #" + ligne.getIdOrdonnance() : "Ordonnance #" + ligne.getIdOrdonnance() + " — " + Html.escape(patientsParId.getOrDefault(consultation.getIdPatient(), "Patient #" + consultation.getIdPatient())) %></td>
                        <td><%= Html.escape(medicamentsParId.getOrDefault(ligne.getIdMedicament(), "Médicament #" + ligne.getIdMedicament())) %></td>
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
