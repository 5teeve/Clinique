package com.projet.controller;

final class ControllerSupport {

    private ControllerSupport() {
    }

    static int identifiant(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException("Identifiant manquant.");
        }
        try {
            int id = Integer.parseInt(valeur.trim());
            if (id <= 0) {
                throw new IllegalArgumentException("Identifiant invalide.");
            }
            return id;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Identifiant invalide : " + valeur, e);
        }
    }
}
