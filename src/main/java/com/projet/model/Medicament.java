package com.projet.model;

public class Medicament {
    private int id;
    private String nom;
    private String posologie;

    public Medicament() {
    }

    public Medicament(int id, String nom, String posologie) {
        this.id = id;
        this.nom = nom;
        this.posologie = posologie;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPosologie() {
        return posologie;
    }

    public void setPosologie(String posologie) {
        this.posologie = posologie;
    }
}
