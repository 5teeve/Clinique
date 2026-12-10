package com.projet.service;

import com.projet.model.Medicament;
import com.projet.repository.MedicamentRepository;
import org.springframework.stereotype.Service;

@Service
public class MedicamentService extends CrudService<Medicament> {

    public MedicamentService(MedicamentRepository repository) {
        super(repository);
    }
}
