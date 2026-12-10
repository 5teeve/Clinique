package com.projet.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultation")
public class Consultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "idPatient")
    private int idPatient;

    @Column(name = "idDocteur")
    private int idDocteur;

    @Column(name = "idEtablissement")
    private int idEtablissement;

    @Column(name = "date")
    private LocalDateTime date;

    public Consultation() {
    }

    public Consultation(int id, int idPatient, int idDocteur, int idEtablissement, LocalDateTime date) {
        this.id = id;
        this.idPatient = idPatient;
        this.idDocteur = idDocteur;
        this.idEtablissement = idEtablissement;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(int idPatient) {
        this.idPatient = idPatient;
    }

    public int getIdDocteur() {
        return idDocteur;
    }

    public void setIdDocteur(int idDocteur) {
        this.idDocteur = idDocteur;
    }

    public int getIdEtablissement() {
        return idEtablissement;
    }

    public void setIdEtablissement(int idEtablissement) {
        this.idEtablissement = idEtablissement;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
