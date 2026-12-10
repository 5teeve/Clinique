package com.projet.service;

import com.projet.model.Consultation;
import com.projet.repository.ConsultationRepository;
import org.springframework.stereotype.Service;

@Service
public class ConsultationService extends CrudService<Consultation> {

    public ConsultationService(ConsultationRepository repository) {
        super(repository);
    }
}
