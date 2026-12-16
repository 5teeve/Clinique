<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="com.projet.model.Consultation" %>
<%@ page import="com.projet.model.Patient" %>
<%@ page import="com.projet.model.Docteur" %>
<%@ page import="com.projet.model.Etablissement" %>
<%@ page import="com.projet.model.Medicament" %>
<%@ page import="com.projet.model.OrdonnanceFille" %>
<%@ page import="com.projet.util.Html" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinique - Detail consultation</title>
</head>
<body>
<%@ include file="_menu.jspf" %>
<main>
    <%
        Consultation consultation = (Consultation) request.getAttribute("consultation");
        Patient patient = (Patient) request.getAttribute("patient");
        Docteur docteur = (Docteur) request.getAttribute("docteur");
        Etablissement etablissement = (Etablissement) request.getAttribute("etablissement");
        @SuppressWarnings("unchecked")
        List<OrdonnanceFille> lignesOrdonnance = (List<OrdonnanceFille>) request.getAttribute("lignesOrdonnance");
        @SuppressWarnings("unchecked")
        List<Medicament> medicaments = (List<Medicament>) request.getAttribute("medicaments");
        Map<Integer, Medicament> medicamentsParId = new HashMap<>();
        if (medicaments != null) {
            for (Medicament medicament : medicaments) {
                medicamentsParId.put(medicament.getId(), medicament);
            }
        }
    %>

    <% if (consultation == null) { %>
        <div class="alerte alerte-erreur">Consultation introuvable.</div>
        <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/consultations">Retour a la liste</a>
    <% } else { %>
        <h1>Consultation #<%= consultation.getId() %></h1>

        <div class="carte">
            <h2>Informations generales</h2>
            <table>
                <tbody>
                <tr>
                    <th>Patient</th>
                    <td><%= patient == null ? "Patient #" + consultation.getIdPatient() : Html.escape(patient.getNom()) %></td>
                </tr>
                <tr>
                    <th>Docteur</th>
                    <td><%= docteur == null ? "Docteur #" + consultation.getIdDocteur() : Html.escape(docteur.getNom()) %></td>
                </tr>
                <tr>
                    <th>Etablissement</th>
                    <td>
                        <%= etablissement == null ? "Etablissement #" + consultation.getIdEtablissement() : Html.escape(etablissement.getNom()) %>
                        <% if (etablissement != null && etablissement.getAdresse() != null && !etablissement.getAdresse().isBlank()) { %>
                            - <%= Html.escape(etablissement.getAdresse()) %>
                        <% } %>
                    </td>
                </tr>
                <tr>
                    <th>Date</th>
                    <td><%= Html.escape(consultation.getDate() == null ? "" : consultation.getDate().toString()) %></td>
                </tr>
                </tbody>
            </table>

            <h2>Parametres</h2>
            <table>
                <tbody>
                <tr><th>Temperature</th><td><%= consultation.getTemperature() == null ? "-" : consultation.getTemperature() + " °C" %></td></tr>
                <tr><th>Poids</th><td><%= consultation.getPoids() == null ? "-" : consultation.getPoids() + " kg" %></td></tr>
                <tr><th>Age</th><td><%= consultation.getAge() == null ? "-" : consultation.getAge() + " ans" %></td></tr>
                <tr><th>Rythme cardiaque</th><td><%= consultation.getBpm() == null ? "-" : consultation.getBpm() + " bpm" %></td></tr>
                <tr><th>Tension</th><td><%= consultation.getTensionHaute() == null || consultation.getTensionBasse() == null ? "-" : consultation.getTensionHaute() + "/" + consultation.getTensionBasse() %></td></tr>
                </tbody>
            </table>

            <h2>Ordonnance</h2>
            <% if (lignesOrdonnance == null || lignesOrdonnance.isEmpty()) { %>
                <p class="vide">Aucun medicament prescrit.</p>
            <% } else { %>
                <table>
                    <thead><tr><th>Medicament</th><th>Posologie</th><th>Quantite</th></tr></thead>
                    <tbody>
                    <% for (OrdonnanceFille ligne : lignesOrdonnance) {
                        Medicament medicament = medicamentsParId.get(ligne.getIdMedicament());
                    %>
                        <tr>
                            <td><%= medicament == null ? "Medicament #" + ligne.getIdMedicament() : Html.escape(medicament.getNom()) %></td>
                            <td><%= medicament == null || medicament.getPosologie() == null ? "-" : Html.escape(medicament.getPosologie()) %></td>
                            <td><%= ligne.getQuantite() %></td>
                        </tr>
                    <% } %>
                    </tbody>
                </table>
            <% } %>

            <div class="actions" style="margin-top: 1rem;">
                <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/consultations">Retour</a>
                <a class="btn"
                   href="<%= request.getContextPath() %>/app/consultations/edit?id=<%= consultation.getId() %>">Modifier</a>
                <form method="post"
                      action="<%= request.getContextPath() %>/app/consultations/delete"
                      onsubmit="return confirm('Supprimer cette consultation ?');">
                    <input type="hidden" name="id" value="<%= consultation.getId() %>">
                    <button type="submit" class="danger">Supprimer</button>
                </form>
            </div>
        </div>
    <% } %>
</main>
</body>
</html>
