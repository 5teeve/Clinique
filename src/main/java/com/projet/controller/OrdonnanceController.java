package com.projet.controller;

import com.projet.config.SpringContext;
import com.projet.model.Ordonnance;
import com.projet.service.ConsultationService;
import com.projet.service.OrdonnanceService;
import com.projet.service.PatientService;
import mg.itu.framework.annotation.Controller;
import mg.itu.framework.annotation.UrlMapping;
import mg.itu.framework.vue.ModelAndView;

@Controller
public class OrdonnanceController {

    private final OrdonnanceService ordonnanceService;
    private final ConsultationService consultationService;
    private final PatientService patientService;

    public OrdonnanceController() {
        this.ordonnanceService = SpringContext.getBean(OrdonnanceService.class);
        this.consultationService = SpringContext.getBean(ConsultationService.class);
        this.patientService = SpringContext.getBean(PatientService.class);
    }

    @UrlMapping(url = "/ordonnances")
    public ModelAndView liste() {
        return vueListe(null, false);
    }

    @UrlMapping(url = "/ordonnances/new")
    public ModelAndView nouveau() {
        return vueFormulaire(new Ordonnance(), null);
    }

    @UrlMapping(url = "/ordonnances/edit")
    public ModelAndView modifier(String id) {
        try {
            Ordonnance ordonnance = ordonnanceService.parId(ControllerSupport.identifiant(id))
                    .orElseThrow(() -> new IllegalArgumentException("Ordonnance introuvable."));
            return vueFormulaire(ordonnance, null);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/ordonnances/save", method = "POST")
    public ModelAndView enregistrer(Ordonnance ordonnance) {
        try {
            if (ordonnance.getId() > 0 && ordonnanceService.parId(ordonnance.getId()).isEmpty()) {
                throw new IllegalArgumentException("Ordonnance introuvable.");
            }
            ordonnanceService.enregistrer(ordonnance);
            return vueListe("Ordonnance enregistree avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueFormulaire(ordonnance, e.getMessage());
        } catch (RuntimeException e) {
            return vueFormulaire(ordonnance, "Erreur lors de l'enregistrement : " + e.getMessage());
        }
    }

    @UrlMapping(url = "/ordonnances/delete", method = "POST")
    public ModelAndView supprimer(String id) {
        try {
            ordonnanceService.supprimer(ControllerSupport.identifiant(id));
            return vueListe("Ordonnance supprimee avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        } catch (RuntimeException e) {
            return vueListe("Erreur lors de la suppression : " + e.getMessage(), true);
        }
    }

    private ModelAndView vueListe(String message, boolean erreur) {
        ModelAndView mav = new ModelAndView("ordonnances");
        try {
            mav.addAttribute("ordonnances", ordonnanceService.tous());
            mav.addAttribute("consultations", consultationService.tous());
            mav.addAttribute("patients", patientService.tous());
        } catch (RuntimeException e) {
            mav.addAttribute("erreur", "Impossible de lire les ordonnances : " + e.getMessage());
        }
        if (message != null) {
            mav.addAttribute(erreur ? "erreur" : "message", message);
        }
        return mav;
    }

    private ModelAndView vueFormulaire(Ordonnance ordonnance, String erreur) {
        ModelAndView mav = new ModelAndView("ordonnance-form");
        mav.addAttribute("ordonnance", ordonnance == null ? new Ordonnance() : ordonnance);
        mav.addAttribute("consultations", consultationService.tous());
        mav.addAttribute("patients", patientService.tous());
        if (erreur != null) {
            mav.addAttribute("erreur", erreur);
        }
        return mav;
    }
}
