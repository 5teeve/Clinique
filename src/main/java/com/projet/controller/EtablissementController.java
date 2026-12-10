package com.projet.controller;

import com.projet.config.SpringContext;
import com.projet.model.Etablissement;
import com.projet.service.EtablissementService;
import mg.itu.framework.annotation.Controller;
import mg.itu.framework.annotation.UrlMapping;
import mg.itu.framework.vue.ModelAndView;

@Controller
public class EtablissementController {

    private final EtablissementService etablissementService;

    public EtablissementController() {
        this.etablissementService = SpringContext.getBean(EtablissementService.class);
    }

    @UrlMapping(url = "/etablissements")
    public ModelAndView liste() {
        return vueListe(null, false);
    }

    @UrlMapping(url = "/etablissements/new")
    public ModelAndView nouveau() {
        return vueFormulaire(new Etablissement(), null);
    }

    @UrlMapping(url = "/etablissements/edit")
    public ModelAndView modifier(String id) {
        try {
            Etablissement etablissement = etablissementService.parId(ControllerSupport.identifiant(id))
                    .orElseThrow(() -> new IllegalArgumentException("Etablissement introuvable."));
            return vueFormulaire(etablissement, null);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        }
    }

    @UrlMapping(url = "/etablissements/save", method = "POST")
    public ModelAndView enregistrer(Etablissement etablissement) {
        try {
            if (etablissement.getId() > 0 && etablissementService.parId(etablissement.getId()).isEmpty()) {
                throw new IllegalArgumentException("Etablissement introuvable.");
            }
            etablissementService.enregistrer(etablissement);
            return vueListe("Etablissement enregistre avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueFormulaire(etablissement, e.getMessage());
        } catch (RuntimeException e) {
            return vueFormulaire(etablissement, "Erreur lors de l'enregistrement : " + e.getMessage());
        }
    }

    @UrlMapping(url = "/etablissements/delete", method = "POST")
    public ModelAndView supprimer(String id) {
        try {
            etablissementService.supprimer(ControllerSupport.identifiant(id));
            return vueListe("Etablissement supprime avec succes.", false);
        } catch (IllegalArgumentException e) {
            return vueListe(e.getMessage(), true);
        } catch (RuntimeException e) {
            return vueListe("Erreur lors de la suppression : " + e.getMessage(), true);
        }
    }

    private ModelAndView vueListe(String message, boolean erreur) {
        ModelAndView mav = new ModelAndView("etablissements");
        try {
            mav.addAttribute("etablissements", etablissementService.tous());
        } catch (RuntimeException e) {
            mav.addAttribute("erreur", "Impossible de lire les etablissements : " + e.getMessage());
        }
        if (message != null) {
            mav.addAttribute(erreur ? "erreur" : "message", message);
        }
        return mav;
    }

    private ModelAndView vueFormulaire(Etablissement etablissement, String erreur) {
        ModelAndView mav = new ModelAndView("etablissement-form");
        mav.addAttribute("etablissement", etablissement == null ? new Etablissement() : etablissement);
        if (erreur != null) {
            mav.addAttribute("erreur", erreur);
        }
        return mav;
    }
}
