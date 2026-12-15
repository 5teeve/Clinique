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

    @Column(name = "temperature")
    private Double temperature;

    @Column(name = "poids")
    private Double poids;

    @Column(name = "age")
    private Integer age;

    @Column(name = "bpm")
    private Integer bpm;

    @Column(name = "tensionHaute")
    private Integer tensionHaute;

    @Column(name = "tensionBasse")
    private Integer tensionBasse;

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

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getPoids() {
        return poids;
    }

    public void setPoids(Double poids) {
        this.poids = poids;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getBpm() {
        return bpm;
    }

    public void setBpm(Integer bpm) {
        this.bpm = bpm;
    }

    public Integer getTensionHaute() {
        return tensionHaute;
    }

    public void setTensionHaute(Integer tensionHaute) {
        this.tensionHaute = tensionHaute;
    }

    public Integer getTensionBasse() {
        return tensionBasse;
    }

    public void setTensionBasse(Integer tensionBasse) {
        this.tensionBasse = tensionBasse;
    }
}
