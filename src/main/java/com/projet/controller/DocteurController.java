package com.projet.controller;

import com.projet.config.SpringContext;
import com.projet.model.Docteur;
import com.projet.service.DocteurService;
import mg.itu.framework.annotation.Controller;
import mg.itu.framework.annotation.UrlMapping;
import mg.itu.framework.vue.ModelAndView;

@Controller
public class DocteurController {

    private final DocteurService docteurService;

    public DocteurController() {
        this.docteurService = SpringContext.getBean(DocteurService.class);
    }

    @UrlMapping(url = "/docteurs")
    public ModelAndView liste() {
        return vueListe(null, false);
    }

    @UrlMapping(url = "/docteurs/new")
    public ModelAndView nouveau() {
        return vueFormulaire(new Docteur(), null);
    }

    @UrlMapping(url = "/docteurs/edit")
    public ModelAndView modifier(String id) {
        try {
            Docteur docteur = docteurService.parId(ControllerSupport.identifiant(id))
                    .orElseThrow(() -> new IllegalArgumentException("Docteur introuvable."));
            return vueFormulaire(docteur, null);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/docteurs/save", method = "POST")
    public ModelAndView enregistrer(Docteur docteur) {
        try {
            if (docteur.getId() > 0 && docteurService.parId(docteur.getId()).isEmpty()) {
                throw new IllegalArgumentException("Docteur introuvable.");
            }
            docteurService.enregistrer(docteur);
            return vueListe("Docteur enregistre avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueFormulaire(docteur, e.getMessage());
        } catch (RuntimeException e) {
            return vueFormulaire(docteur, "Erreur lors de l'enregistrement : " + e.getMessage());
        }
    }

    @UrlMapping(url = "/docteurs/delete", method = "POST")
    public ModelAndView supprimer(String id) {
        try {
            docteurService.supprimer(ControllerSupport.identifiant(id));
            return vueListe("Docteur supprime avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        } catch (RuntimeException e) {
            return vueListe("Erreur lors de la suppression : " + e.getMessage(), true);
        }
    }

    private ModelAndView vueListe(String message, boolean erreur) {
        ModelAndView mav = new ModelAndView("docteurs");
        try {
            mav.addAttribute("docteurs", docteurService.tous());
        } catch (RuntimeException e) {
            mav.addAttribute("erreur", "Impossible de lire les docteurs : " + e.getMessage());
        }
        if (message != null) {
            mav.addAttribute(erreur ? "erreur" : "message", message);
        }
        return mav;
    }

    private ModelAndView vueFormulaire(Docteur docteur, String erreur) {
        ModelAndView mav = new ModelAndView("docteur-form");
        mav.addAttribute("docteur", docteur == null ? new Docteur() : docteur);
        if (erreur != null) {
            mav.addAttribute("erreur", erreur);
        }
        return mav;
    }
}
