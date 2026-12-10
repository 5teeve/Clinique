package com.projet.controller;

import com.projet.config.SpringContext;
import com.projet.model.Medicament;
import com.projet.service.MedicamentService;
import mg.itu.framework.annotation.Controller;
import mg.itu.framework.annotation.UrlMapping;
import mg.itu.framework.vue.ModelAndView;

@Controller
public class MedicamentController {

    private final MedicamentService medicamentService;

    public MedicamentController() {
        this.medicamentService = SpringContext.getBean(MedicamentService.class);
    }

    @UrlMapping(url = "/medicaments")
    public ModelAndView liste() {
        return vueListe(null, false);
    }

    @UrlMapping(url = "/medicaments/new")
    public ModelAndView nouveau() {
        return vueFormulaire(new Medicament(), null);
    }

    @UrlMapping(url = "/medicaments/edit")
    public ModelAndView modifier(String id) {
        try {
            Medicament medicament = medicamentService.parId(ControllerSupport.identifiant(id))
                    .orElseThrow(() -> new IllegalArgumentException("Medicament introuvable."));
            return vueFormulaire(medicament, null);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/medicaments/save", method = "POST")
    public ModelAndView enregistrer(Medicament medicament) {
        try {
            if (medicament.getId() > 0 && medicamentService.parId(medicament.getId()).isEmpty()) {
                throw new IllegalArgumentException("Medicament introuvable.");
            }
            medicamentService.enregistrer(medicament);
            return vueListe("Medicament enregistre avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueFormulaire(medicament, e.getMessage());
        } catch (RuntimeException e) {
            return vueFormulaire(medicament, "Erreur lors de l'enregistrement : " + e.getMessage());
        }
    }

    @UrlMapping(url = "/medicaments/delete", method = "POST")
    public ModelAndView supprimer(String id) {
        try {
            medicamentService.supprimer(ControllerSupport.identifiant(id));
            return vueListe("Medicament supprime avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        } catch (RuntimeException e) {
            return vueListe("Erreur lors de la suppression : " + e.getMessage(), true);
        }
    }

    private ModelAndView vueListe(String message, boolean erreur) {
        ModelAndView mav = new ModelAndView("medicaments");
        try {
            mav.addAttribute("medicaments", medicamentService.tous());
        } catch (RuntimeException e) {
            mav.addAttribute("erreur", "Impossible de lire les medicaments : " + e.getMessage());
        }
        if (message != null) {
            mav.addAttribute(erreur ? "erreur" : "message", message);
        }
        return mav;
    }

    private ModelAndView vueFormulaire(Medicament medicament, String erreur) {
        ModelAndView mav = new ModelAndView("medicament-form");
        mav.addAttribute("medicament", medicament == null ? new Medicament() : medicament);
        if (erreur != null) {
            mav.addAttribute("erreur", erreur);
        }
        return mav;
    }
}
