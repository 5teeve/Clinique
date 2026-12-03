package com.projet.messaging;

public class QrRequest {
    private Long patientId;
    private String contenu;

    public QrRequest() {}
    public QrRequest(Long patientId, String contenu) {
        this.patientId = patientId;
        this.contenu = contenu;
    }

    public Long getPatientId(){
        return  this.patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }
}