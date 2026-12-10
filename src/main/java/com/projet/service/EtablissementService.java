package com.projet.service;

import com.projet.model.Etablissement;
import com.projet.repository.EtablissementRepository;
import org.springframework.stereotype.Service;

@Service
public class EtablissementService extends CrudService<Etablissement> {

    public EtablissementService(EtablissementRepository repository) {
        super(repository);
    }
}
