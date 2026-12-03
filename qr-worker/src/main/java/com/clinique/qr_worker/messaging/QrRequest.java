package com.clinique.qr_worker.messaging;

public class QrRequest {
    private int patientId;
    private String contenu;

    public QrRequest() {}
    public QrRequest(int patientId, String contenu) {
        this.patientId = patientId;
        this.contenu = contenu;
    }

    public int getPatientId(){
        return  this.patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }
}