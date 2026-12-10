package com.projet.service;

import com.projet.model.OrdonnanceFille;
import com.projet.repository.OrdonnanceFilleRepository;
import org.springframework.stereotype.Service;

@Service
public class OrdonnanceFilleService extends CrudService<OrdonnanceFille> {

    public OrdonnanceFilleService(OrdonnanceFilleRepository repository) {
        super(repository);
    }
}
