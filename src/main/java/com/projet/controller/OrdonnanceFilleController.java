package com.projet.controller;

import com.projet.config.SpringContext;
import com.projet.model.OrdonnanceFille;
import com.projet.service.MedicamentService;
import com.projet.service.ConsultationService;
import com.projet.service.OrdonnanceFilleService;
import com.projet.service.OrdonnanceService;
import com.projet.service.PatientService;
import mg.itu.framework.annotation.Controller;
import mg.itu.framework.annotation.UrlMapping;
import mg.itu.framework.vue.ModelAndView;

@Controller
public class OrdonnanceFilleController {

    private final OrdonnanceFilleService ordonnanceFilleService;
    private final OrdonnanceService ordonnanceService;
    private final MedicamentService medicamentService;
    private final ConsultationService consultationService;
    private final PatientService patientService;

    public OrdonnanceFilleController() {
        this.ordonnanceFilleService = SpringContext.getBean(OrdonnanceFilleService.class);
        this.ordonnanceService = SpringContext.getBean(OrdonnanceService.class);
        this.medicamentService = SpringContext.getBean(MedicamentService.class);
        this.consultationService = SpringContext.getBean(ConsultationService.class);
        this.patientService = SpringContext.getBean(PatientService.class);
    }

    @UrlMapping(url = "/ordonnance-lignes")
    public ModelAndView liste() {
        return vueListe(null, false);
    }

    @UrlMapping(url = "/ordonnance-lignes/new")
    public ModelAndView nouveau() {
        return vueFormulaire(new OrdonnanceFille(), null);
    }

    @UrlMapping(url = "/ordonnance-lignes/edit")
    public ModelAndView modifier(String id) {
        try {
            OrdonnanceFille ligne = ordonnanceFilleService.parId(ControllerSupport.identifiant(id))
                    .orElseThrow(() -> new IllegalArgumentException("Ligne d'ordonnance introuvable."));
            return vueFormulaire(ligne, null);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/ordonnance-lignes/save", method = "POST")
    public ModelAndView enregistrer(OrdonnanceFille ligne) {
        try {
            if (ligne.getId() > 0 && ordonnanceFilleService.parId(ligne.getId()).isEmpty()) {
                throw new IllegalArgumentException("Ligne d'ordonnance introuvable.");
            }
            if (ligne.getQuantite() <= 0) {
                throw new IllegalArgumentException("La quantite doit etre superieure a zero.");
            }
            ordonnanceFilleService.enregistrer(ligne);
            return vueListe("Ligne d'ordonnance enregistree avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueFormulaire(ligne, e.getMessage());
        } catch (RuntimeException e) {
            return vueFormulaire(ligne, "Erreur lors de l'enregistrement : " + e.getMessage());
        }
    }

    @UrlMapping(url = "/ordonnance-lignes/delete", method = "POST")
    public ModelAndView supprimer(String id) {
        try {
            ordonnanceFilleService.supprimer(ControllerSupport.identifiant(id));
            return vueListe("Ligne d'ordonnance supprimee avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        } catch (RuntimeException e) {
            return vueListe("Erreur lors de la suppression : " + e.getMessage(), true);
        }
    }

    private ModelAndView vueListe(String message, boolean erreur) {
        ModelAndView mav = new ModelAndView("ordonnance-lignes");
        try {
            mav.addAttribute("lignes", ordonnanceFilleService.tous());
            mav.addAttribute("ordonnances", ordonnanceService.tous());
            mav.addAttribute("consultations", consultationService.tous());
            mav.addAttribute("patients", patientService.tous());
            mav.addAttribute("medicaments", medicamentService.tous());
        } catch (RuntimeException e) {
            mav.addAttribute("erreur", "Impossible de lire les lignes d'ordonnance : " + e.getMessage());
        }
        if (message != null) {
            mav.addAttribute(erreur ? "erreur" : "message", message);
        }
        return mav;
    }

    private ModelAndView vueFormulaire(OrdonnanceFille ligne, String erreur) {
        ModelAndView mav = new ModelAndView("ordonnance-ligne-form");
        mav.addAttribute("ligne", ligne == null ? new OrdonnanceFille() : ligne);
        mav.addAttribute("ordonnances", ordonnanceService.tous());
        mav.addAttribute("medicaments", medicamentService.tous());
        mav.addAttribute("consultations", consultationService.tous());
        mav.addAttribute("patients", patientService.tous());
        if (erreur != null) {
            mav.addAttribute("erreur", erreur);
        }
        return mav;
    }
}
