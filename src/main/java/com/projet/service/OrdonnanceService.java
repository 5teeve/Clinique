package com.projet.service;

import com.projet.model.Ordonnance;
import com.projet.repository.OrdonnanceRepository;
import org.springframework.stereotype.Service;

@Service
public class OrdonnanceService extends CrudService<Ordonnance> {

    public OrdonnanceService(OrdonnanceRepository repository) {
        super(repository);
    }
}
