package com.projet.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ordonnanceFille")
public class OrdonnanceFille {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "idOrdonnance")
    private int idOrdonnance;

    @Column(name = "idMedicament")
    private int idMedicament;

    @Column(name = "quantite")
    private int quantite;

    public OrdonnanceFille() {
    }

    public OrdonnanceFille(int id, int idOrdonnance, int idMedicament, int quantite) {
        this.id = id;
        this.idOrdonnance = idOrdonnance;
        this.idMedicament = idMedicament;
        this.quantite = quantite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdOrdonnance() {
        return idOrdonnance;
    }

    public void setIdOrdonnance(int idOrdonnance) {
        this.idOrdonnance = idOrdonnance;
    }

    public int getIdMedicament() {
        return idMedicament;
    }

    public void setIdMedicament(int idMedicament) {
        this.idMedicament = idMedicament;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
