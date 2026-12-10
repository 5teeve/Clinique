package com.projet.service;

import com.projet.messaging.QrProducer;
import com.projet.messaging.RabbitConfig;
import com.projet.model.Patient;
import com.projet.repository.PatientRepository;
import org.springframework.amqp.AmqpException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository repository;
    private final QrProducer qrProducer;

    public PatientService(PatientRepository repository, QrProducer qrProducer) {
        this.repository = repository;
        this.qrProducer = qrProducer;
    }

    public List<Patient> tous() {
        return repository.findAll();
    }

    public int total() {
        return Math.toIntExact(repository.count());
    }

    public Optional<Patient> parId(int id) {
        if (id <= 0) {
            return Optional.empty();
        }
        return repository.findById(id);
    }

    public Patient creer(Patient patient) {
        valider(patient);
        Patient patientEnregistre = repository.save(patient);
        int id = patientEnregistre.getId();
        String phpLink = RabbitConfig.PHP_STRING;
        try {
            qrProducer.demanderQr(id, phpLink + id);
        } catch (AmqpException e) {
            throw new IllegalStateException("Erreur RabbitMQ: " + e.getMessage(), e);
        }
        return patientEnregistre;
    }

    public Patient modifier(Patient patient) {
        if (patient.getId() <= 0) {
            throw new IllegalArgumentException("Identifiant du patient invalide.");
        }
        valider(patient);

        Patient patientExistant = repository.findById(patient.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Aucun patient ne correspond a l'identifiant " + patient.getId() + "."));
        patientExistant.setNom(patient.getNom());
        patientExistant.setTelephone(patient.getTelephone());
        return repository.save(patientExistant);
    }

    public void supprimer(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Identifiant du patient invalide.");
        }
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Aucun patient ne correspond a l'identifiant " + id + ".");
        }
        repository.deleteById(id);
    }

    private void valider(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Les informations du patient sont manquantes.");
        }
        if (patient.getNom() == null || patient.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du patient est obligatoire.");
        }
        if (patient.getTelephone() == null || patient.getTelephone().isBlank()) {
            throw new IllegalArgumentException("Le telephone du patient est obligatoire.");
        }
        patient.setNom(patient.getNom().trim());
        patient.setTelephone(patient.getTelephone().trim());
    }
}
