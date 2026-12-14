package com.projet.controller;

import com.projet.config.SpringContext;
import com.projet.model.Consultation;
import com.projet.model.OrdonnanceFille;
import com.projet.service.ConsultationService;
import com.projet.service.DocteurService;
import com.projet.service.EtablissementService;
import com.projet.service.MedicamentService;
import com.projet.service.PatientService;
import mg.itu.framework.annotation.Controller;
import mg.itu.framework.annotation.UrlMapping;
import mg.itu.framework.vue.ModelAndView;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ConsultationController {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private final ConsultationService consultationService;
    private final PatientService patientService;
    private final DocteurService docteurService;
    private final EtablissementService etablissementService;
    private final MedicamentService medicamentService;

    public ConsultationController() {
        this.consultationService = SpringContext.getBean(ConsultationService.class);
        this.patientService = SpringContext.getBean(PatientService.class);
        this.docteurService = SpringContext.getBean(DocteurService.class);
        this.etablissementService = SpringContext.getBean(EtablissementService.class);
        this.medicamentService = SpringContext.getBean(MedicamentService.class);
    }

    @UrlMapping(url = "/consultations")
    public ModelAndView liste() {
        return vueListe(null, false);
    }

    @UrlMapping(url = "/consultations/new")
    public ModelAndView nouveau() {
        return vueFormulaire(new Consultation(), null, "", List.of(), List.of());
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
            return vueFormulaire(consultation, null, date, ids, quantites);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/consultations/save", method = "POST")
    public ModelAndView enregistrer(Consultation consultation, String date, List<Integer> idMedicaments, List<Integer> quantites) {
        try {
            if (consultation.getId() > 0 && consultationService.parId(consultation.getId()).isEmpty()) {
                throw new IllegalArgumentException("Consultation introuvable.");
            }
            consultation.setDate(lireDate(date));
            consultationService.enregistrerAvecOrdonnance(consultation, idMedicaments, quantites);
            return vueListe("Consultation et ordonnance enregistrees avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueFormulaire(consultation, e.getMessage(), date, idMedicaments, quantites);
        } catch (RuntimeException e) {
            return vueFormulaire(consultation, "Erreur lors de l'enregistrement : " + e.getMessage(), date, idMedicaments, quantites);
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
                                       List<Integer> idMedicaments, List<Integer> quantites) {
        ModelAndView mav = new ModelAndView("consultation-form");
        mav.addAttribute("consultation", consultation == null ? new Consultation() : consultation);
        mav.addAttribute("patients", patientService.tous());
        mav.addAttribute("docteurs", docteurService.tous());
        mav.addAttribute("etablissements", etablissementService.tous());
        mav.addAttribute("medicaments", medicamentService.tous());
        mav.addAttribute("idMedicaments", idMedicaments == null ? List.of() : idMedicaments);
        mav.addAttribute("quantites", quantites == null ? List.of() : quantites);
        mav.addAttribute("dateValue", date == null ? "" : date);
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
}
