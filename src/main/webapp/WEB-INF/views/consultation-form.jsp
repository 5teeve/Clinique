<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.projet.model.Consultation" %>
<%@ page import="com.projet.model.Patient" %>
<%@ page import="com.projet.model.Docteur" %>
<%@ page import="com.projet.model.Etablissement" %>
<%@ page import="com.projet.model.Medicament" %>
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
        @SuppressWarnings("unchecked")
        List<Medicament> medicaments = (List<Medicament>) request.getAttribute("medicaments");
        @SuppressWarnings("unchecked")
        List<Integer> idMedicaments = (List<Integer>) request.getAttribute("idMedicaments");
        @SuppressWarnings("unchecked")
        List<Integer> quantites = (List<Integer>) request.getAttribute("quantites");
        @SuppressWarnings("unchecked")
        java.util.Map<String, String> parametres = (java.util.Map<String, String>) request.getAttribute("parametres");
        if (parametres == null) parametres = new java.util.HashMap<>();
        int nombreLignes = Math.max(1, Math.max(idMedicaments == null ? 0 : idMedicaments.size(), quantites == null ? 0 : quantites.size()));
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
            <section class="ligne" aria-labelledby="titre-parametres">
                <h2 id="titre-parametres">Paramètres</h2>
                <div class="actions" style="align-items: end;">
                    <div style="width: 150px;">
                        <label for="paramTemperature">Température (°C)</label>
                        <input id="paramTemperature" name="paramTemperature" type="number" step="0.1" min="30" max="45" required value="<%= Html.escape(parametres.getOrDefault("temperature", "")) %>">
                    </div>
                    <div style="width: 150px;">
                        <label for="paramPoids">Poids (kg)</label>
                        <input id="paramPoids" name="paramPoids" type="number" step="0.1" min="0.1" max="500" required value="<%= Html.escape(parametres.getOrDefault("poids", "")) %>">
                    </div>
                    <div style="width: 120px;">
                        <label for="paramAge">Âge (ans)</label>
                        <input id="paramAge" name="paramAge" type="number" min="0" max="150" required value="<%= Html.escape(parametres.getOrDefault("age", "")) %>">
                    </div>
                    <div style="width: 120px;">
                        <label for="paramBpm">Rythme (bpm)</label>
                        <input id="paramBpm" name="paramBpm" type="number" min="20" max="300" required value="<%= Html.escape(parametres.getOrDefault("bpm", "")) %>">
                    </div>
                    <div style="width: 120px;">
                        <label for="paramTensionHaute">Tension haute</label>
                        <input id="paramTensionHaute" name="paramTensionHaute" type="number" min="1" required value="<%= Html.escape(parametres.getOrDefault("tensionHaute", "")) %>">
                    </div>
                    <div style="width: 120px;">
                        <label for="paramTensionBasse">Tension basse</label>
                        <input id="paramTensionBasse" name="paramTensionBasse" type="number" min="1" required value="<%= Html.escape(parametres.getOrDefault("tensionBasse", "")) %>">
                    </div>
                </div>
            </section>
            <section class="ligne" aria-labelledby="titre-medicaments">
                <h2 id="titre-medicaments">Ordonnance</h2>
                <p class="meta">Ajoutez un ou plusieurs médicaments. L’ordonnance sera créée avec la consultation.</p>
                <div id="lignes-medicaments">
                    <% for (int i = 0; i < nombreLignes; i++) {
                        Integer selectedId = idMedicaments != null && i < idMedicaments.size() ? idMedicaments.get(i) : null;
                        Integer quantite = quantites != null && i < quantites.size() ? quantites.get(i) : 1;
                    %>
                    <div class="medicament-row actions" style="margin: 0 0 .75rem; align-items: end;">
                        <div style="flex: 1 1 300px;">
                            <label for="idMedicament-<%= i %>">Médicament</label>
                            <select id="idMedicament-<%= i %>" name="idMedicaments" required>
                                <option value="">Choisir un médicament</option>
                                <% if (medicaments != null) { for (Medicament medicament : medicaments) { %>
                                    <option value="<%= medicament.getId() %>" <%= selectedId != null && selectedId == medicament.getId() ? "selected" : "" %>>
                                        <%= Html.escape(medicament.getNom()) %> — <%= Html.escape(medicament.getPosologie()) %>
                                    </option>
                                <% } } %>
                            </select>
                        </div>
                        <div style="width: 150px;">
                            <label for="quantite-<%= i %>">Quantité</label>
                            <input id="quantite-<%= i %>" name="quantites" type="number" min="1" required value="<%= quantite == null || quantite <= 0 ? 1 : quantite %>">
                        </div>
                        <button type="button" class="btn-secondaire supprimer-medicament" aria-label="Retirer cette ligne">Retirer</button>
                    </div>
                    <% } %>
                </div>
                <button type="button" class="btn-secondaire" id="ajouter-medicament">+ Ajouter un médicament</button>
            </section>
            <div class="actions">
                <button type="submit">Enregistrer</button>
                <a class="btn btn-secondaire" href="<%= request.getContextPath() %>/app/consultations">Annuler</a>
            </div>
        </form>
    </div>
</main>
<script>
(() => {
    const conteneur = document.getElementById('lignes-medicaments');
    document.getElementById('ajouter-medicament').addEventListener('click', () => {
        const ligne = conteneur.querySelector('.medicament-row').cloneNode(true);
        ligne.querySelector('select').selectedIndex = 0;
        ligne.querySelector('input').value = '1';
        conteneur.appendChild(ligne);
    });
    conteneur.addEventListener('click', (event) => {
        const bouton = event.target.closest('.supprimer-medicament');
        if (bouton && conteneur.querySelectorAll('.medicament-row').length > 1) bouton.closest('.medicament-row').remove();
    });
})();
</script>
</body>
</html>
