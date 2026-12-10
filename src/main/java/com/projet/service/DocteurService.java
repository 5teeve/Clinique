package com.projet.service;

import com.projet.model.Docteur;
import com.projet.repository.DocteurRepository;
import org.springframework.stereotype.Service;

@Service
public class DocteurService extends CrudService<Docteur> {

    public DocteurService(DocteurRepository repository) {
        super(repository);
    }
}
