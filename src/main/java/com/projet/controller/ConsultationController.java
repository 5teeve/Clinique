package com.projet.controller;

import com.projet.config.SpringContext;
import com.projet.model.Consultation;
import com.projet.model.OrdonnanceFille;
import com.projet.service.ConsultationService;
import com.projet.service.DocteurService;
import com.projet.service.EtablissementService;
import com.projet.service.MedicamentService;
import com.projet.service.OrdonnanceFilleService;
import com.projet.service.OrdonnanceService;
import com.projet.service.PatientService;
import mg.itu.framework.annotation.Controller;
import mg.itu.framework.annotation.UrlMapping;
import mg.itu.framework.vue.ModelAndView;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class ConsultationController {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private final ConsultationService consultationService;
    private final PatientService patientService;
    private final DocteurService docteurService;
    private final EtablissementService etablissementService;
    private final MedicamentService medicamentService;
    private final OrdonnanceService ordonnanceService;
    private final OrdonnanceFilleService ordonnanceFilleService;

    public ConsultationController() {
        this.consultationService = SpringContext.getBean(ConsultationService.class);
        this.patientService = SpringContext.getBean(PatientService.class);
        this.docteurService = SpringContext.getBean(DocteurService.class);
        this.etablissementService = SpringContext.getBean(EtablissementService.class);
        this.medicamentService = SpringContext.getBean(MedicamentService.class);
        this.ordonnanceService = SpringContext.getBean(OrdonnanceService.class);
        this.ordonnanceFilleService = SpringContext.getBean(OrdonnanceFilleService.class);
    }

    @UrlMapping(url = "/consultations")
    public ModelAndView liste() {
        return vueListe(null, false);
    }

    @UrlMapping(url = "/consultations/new")
    public ModelAndView nouveau() {
        return vueFormulaire(new Consultation(), null, "", List.of(), List.of(), new LinkedHashMap<>());
    }

    @UrlMapping(url = "/consultations/show")
    public ModelAndView detail(String id) {
        try {
            Optional<Consultation> consultation = consultationService.parId(identifiant(id));
            if (consultation.isEmpty()) {
                return vueListe("Consultation introuvable", false);
            }
            Consultation consultationTrouvee = consultation.get();
            ModelAndView mav = new ModelAndView("consultation-detail");
            mav.addAttribute("consultation", consultationTrouvee);
            mav.addAttribute("patient", patientService.parId(consultationTrouvee.getIdPatient()).orElse(null));
            mav.addAttribute("docteur", docteurService.parId(consultationTrouvee.getIdDocteur()).orElse(null));
            mav.addAttribute("etablissement", etablissementService.parId(consultationTrouvee.getIdEtablissement()).orElse(null));
            mav.addAttribute("lignesOrdonnance", consultationService.lignesOrdonnance(consultationTrouvee.getId()));
            mav.addAttribute("medicaments", medicamentService.tous());
            return mav;
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        } catch (RuntimeException e) {
            return vueListe("Erreur lors de la lecture : " + e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/consultations/edit")
    public ModelAndView modifier(String id) {
        try {
            Consultation consultation = consultationService.parId(ControllerSupport.identifiant(id))
                    .orElseThrow(() -> new IllegalArgumentException("Consultation introuvable."));
            String date = consultation.getDate() == null ? "" : DATE_FORMAT.format(consultation.getDate());
            List<Integer> ids = new ArrayList<>();
            List<Integer> quantites = new ArrayList<>();
            for (OrdonnanceFille ligne : consultationService.lignesOrdonnance(consultation.getId())) {
                ids.add(ligne.getIdMedicament());
                quantites.add(ligne.getQuantite());
            }
            return vueFormulaire(consultation, null, date, ids, quantites, parametresDe(consultation));
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/consultations/save", method = "POST")
    public ModelAndView enregistrer(Consultation consultation, String date, List<Integer> idMedicaments,
            List<Integer> quantites,
            String paramTemperature, String paramPoids, String paramAge, String paramBpm,
            String paramTensionHaute, String paramTensionBasse) {
        Map<String, String> parametres = new LinkedHashMap<>();
        parametres.put("temperature", paramTemperature);
        parametres.put("poids", paramPoids);
        parametres.put("age", paramAge);
        parametres.put("bpm", paramBpm);
        parametres.put("tensionHaute", paramTensionHaute);
        parametres.put("tensionBasse", paramTensionBasse);
        try {
            if (consultation.getId() > 0 && consultationService.parId(consultation.getId()).isEmpty()) {
                throw new IllegalArgumentException("Consultation introuvable.");
            }
            consultation.setDate(lireDate(date));
            consultation.setTemperature(lireDecimal(paramTemperature, "La temperature"));
            consultation.setPoids(lireDecimal(paramPoids, "Le poids"));
            consultation.setAge(lireEntier(paramAge, "L'age"));
            consultation.setBpm(lireEntier(paramBpm, "Le rythme cardiaque"));
            consultation.setTensionHaute(lireEntier(paramTensionHaute, "La tension haute"));
            consultation.setTensionBasse(lireEntier(paramTensionBasse, "La tension basse"));
            consultationService.enregistrerAvecOrdonnance(consultation, idMedicaments, quantites);
            return vueListe("Consultation et ordonnance enregistrees avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueFormulaire(consultation, e.getMessage(), date, idMedicaments, quantites, parametres);
        } catch (RuntimeException e) {
            return vueFormulaire(consultation, "Erreur lors de l'enregistrement : " + e.getMessage(), date,
                    idMedicaments, quantites, parametres);
        }
    }

    @UrlMapping(url = "/consultations/delete", method = "POST")
    public ModelAndView supprimer(String id) {
        try {
            consultationService.supprimer(ControllerSupport.identifiant(id));
            return vueListe("Consultation supprimee avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        } catch (RuntimeException e) {
            return vueListe("Erreur lors de la suppression : " + e.getMessage(), true);
        }
    }

    private ModelAndView vueListe(String message, boolean erreur) {
        ModelAndView mav = new ModelAndView("consultations");
        try {
            mav.addAttribute("consultations", consultationService.tous());
            mav.addAttribute("patients", patientService.tous());
            mav.addAttribute("docteurs", docteurService.tous());
            mav.addAttribute("etablissements", etablissementService.tous());
        } catch (RuntimeException e) {
            mav.addAttribute("erreur", "Impossible de lire les consultations : " + e.getMessage());
        }
        if (message != null) {
            mav.addAttribute(erreur ? "erreur" : "message", message);
        }
        return mav;
    }

    private ModelAndView vueFormulaire(Consultation consultation, String erreur, String date,
            List<Integer> idMedicaments, List<Integer> quantites, Map<String, String> parametres) {
        ModelAndView mav = new ModelAndView("consultation-form");
        mav.addAttribute("consultation", consultation == null ? new Consultation() : consultation);
        mav.addAttribute("patients", patientService.tous());
        mav.addAttribute("docteurs", docteurService.tous());
        mav.addAttribute("etablissements", etablissementService.tous());
        mav.addAttribute("medicaments", medicamentService.tous());
        mav.addAttribute("idMedicaments", idMedicaments == null ? List.of() : idMedicaments);
        mav.addAttribute("quantites", quantites == null ? List.of() : quantites);
        mav.addAttribute("dateValue", date == null ? "" : date);
        mav.addAttribute("parametres", parametres == null ? new LinkedHashMap<String, String>() : parametres);
        if (erreur != null) {
            mav.addAttribute("erreur", erreur);
        }
        return mav;
    }

    private LocalDateTime lireDate(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException("La date de consultation est obligatoire.");
        }
        try {
            return LocalDateTime.parse(valeur.trim(), DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La date de consultation est invalide.", e);
        }
    }

    private Map<String, String> parametresDe(Consultation c) {
        Map<String, String> parametres = new LinkedHashMap<>();
        parametres.put("temperature", c.getTemperature() == null ? "" : String.valueOf(c.getTemperature()));
        parametres.put("poids", c.getPoids() == null ? "" : String.valueOf(c.getPoids()));
        parametres.put("age", c.getAge() == null ? "" : String.valueOf(c.getAge()));
        parametres.put("bpm", c.getBpm() == null ? "" : String.valueOf(c.getBpm()));
        parametres.put("tensionHaute", c.getTensionHaute() == null ? "" : String.valueOf(c.getTensionHaute()));
        parametres.put("tensionBasse", c.getTensionBasse() == null ? "" : String.valueOf(c.getTensionBasse()));
        return parametres;
    }

    private Double lireDecimal(String valeur, String libelle) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException(libelle + " est obligatoire.");
        }
        try {
            return Double.valueOf(valeur.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(libelle + " est invalide.", e);
        }
    }

    private Integer lireEntier(String valeur, String libelle) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException(libelle + " est obligatoire.");
        }
        try {
            return Integer.valueOf(valeur.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(libelle + " est invalide.", e);
        }
    }

    private int identifiant(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException("Identifiant de la consultation manquant.");
        }
        try {
            int id = Integer.parseInt(valeur.trim());
            if (id <= 0) {
                throw new IllegalArgumentException("Identifiant de la consultation invalide.");
            }
            return id;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Identifiant de la consultation invalide : " + valeur);
        }
    }
}
