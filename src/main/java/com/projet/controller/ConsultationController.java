package com.projet.controller;

import com.projet.config.SpringContext;
import com.projet.model.Consultation;
import com.projet.service.ConsultationService;
import com.projet.service.DocteurService;
import com.projet.service.EtablissementService;
import com.projet.service.PatientService;
import mg.itu.framework.annotation.Controller;
import mg.itu.framework.annotation.UrlMapping;
import mg.itu.framework.vue.ModelAndView;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Controller
public class ConsultationController {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private final ConsultationService consultationService;
    private final PatientService patientService;
    private final DocteurService docteurService;
    private final EtablissementService etablissementService;

    public ConsultationController() {
        this.consultationService = SpringContext.getBean(ConsultationService.class);
        this.patientService = SpringContext.getBean(PatientService.class);
        this.docteurService = SpringContext.getBean(DocteurService.class);
        this.etablissementService = SpringContext.getBean(EtablissementService.class);
    }

    @UrlMapping(url = "/consultations")
    public ModelAndView liste() {
        return vueListe(null, false);
    }

    @UrlMapping(url = "/consultations/new")
    public ModelAndView nouveau() {
        return vueFormulaire(new Consultation(), null, "");
    }

    @UrlMapping(url = "/consultations/edit")
    public ModelAndView modifier(String id) {
        try {
            Consultation consultation = consultationService.parId(ControllerSupport.identifiant(id))
                    .orElseThrow(() -> new IllegalArgumentException("Consultation introuvable."));
            String date = consultation.getDate() == null ? "" : DATE_FORMAT.format(consultation.getDate());
            return vueFormulaire(consultation, null, date);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/consultations/save", method = "POST")
    public ModelAndView enregistrer(Consultation consultation, String date) {
        try {
            if (consultation.getId() > 0 && consultationService.parId(consultation.getId()).isEmpty()) {
                throw new IllegalArgumentException("Consultation introuvable.");
            }
            consultation.setDate(lireDate(date));
            consultationService.enregistrer(consultation);
            return vueListe("Consultation enregistree avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueFormulaire(consultation, e.getMessage(), date);
        } catch (RuntimeException e) {
            return vueFormulaire(consultation, "Erreur lors de l'enregistrement : " + e.getMessage(), date);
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
        } catch (RuntimeException e) {
            mav.addAttribute("erreur", "Impossible de lire les consultations : " + e.getMessage());
        }
        if (message != null) {
            mav.addAttribute(erreur ? "erreur" : "message", message);
        }
        return mav;
    }

    private ModelAndView vueFormulaire(Consultation consultation, String erreur, String date) {
        ModelAndView mav = new ModelAndView("consultation-form");
        mav.addAttribute("consultation", consultation == null ? new Consultation() : consultation);
        mav.addAttribute("patients", patientService.tous());
        mav.addAttribute("docteurs", docteurService.tous());
        mav.addAttribute("etablissements", etablissementService.tous());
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
