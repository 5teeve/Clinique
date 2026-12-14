package com.projet.service;

import com.projet.model.Consultation;
import com.projet.model.Medicament;
import com.projet.model.Ordonnance;
import com.projet.model.OrdonnanceFille;
import com.projet.repository.ConsultationRepository;
import com.projet.repository.MedicamentRepository;
import com.projet.repository.OrdonnanceFilleRepository;
import com.projet.repository.OrdonnanceRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ConsultationService extends CrudService<Consultation> {

    private final ConsultationRepository consultationRepository;
    private final OrdonnanceRepository ordonnanceRepository;
    private final OrdonnanceFilleRepository ordonnanceFilleRepository;
    private final MedicamentRepository medicamentRepository;

    public ConsultationService(ConsultationRepository repository, OrdonnanceRepository ordonnanceRepository,
                               OrdonnanceFilleRepository ordonnanceFilleRepository, MedicamentRepository medicamentRepository) {
        super(repository);
        this.consultationRepository = repository;
        this.ordonnanceRepository = ordonnanceRepository;
        this.ordonnanceFilleRepository = ordonnanceFilleRepository;
        this.medicamentRepository = medicamentRepository;
    }

    @Transactional
    public Consultation enregistrerAvecOrdonnance(Consultation consultation, List<Integer> idMedicaments, List<Integer> quantites) {
        if (idMedicaments == null || idMedicaments.isEmpty()) {
            throw new IllegalArgumentException("Ajoutez au moins un medicament a l'ordonnance.");
        }
        if (quantites == null || quantites.size() != idMedicaments.size()) {
            throw new IllegalArgumentException("La quantite doit etre renseignee pour chaque medicament.");
        }

        List<Medicament> medicaments = new ArrayList<>();
        for (int i = 0; i < idMedicaments.size(); i++) {
            Integer idMedicament = idMedicaments.get(i);
            Integer quantite = quantites.get(i);
            if (idMedicament == null || idMedicament <= 0 || quantite == null || quantite <= 0) {
                throw new IllegalArgumentException("Selectionnez un medicament et une quantite superieure a zero pour chaque ligne.");
            }
            medicaments.add(medicamentRepository.findById(idMedicament)
                    .orElseThrow(() -> new IllegalArgumentException("Un medicament selectionne est introuvable.")));
        }

        Consultation consultationEnregistree = consultationRepository.save(consultation);
        Ordonnance ordonnance = ordonnanceRepository.findByIdConsultation(consultationEnregistree.getId())
                .orElseGet(() -> ordonnanceRepository.save(new Ordonnance(0, consultationEnregistree.getId())));
        List<OrdonnanceFille> anciennesLignes = ordonnanceFilleRepository.findByIdOrdonnance(ordonnance.getId());
        ordonnanceFilleRepository.deleteAll(anciennesLignes);
        for (int i = 0; i < medicaments.size(); i++) {
            ordonnanceFilleRepository.save(new OrdonnanceFille(0, ordonnance.getId(), medicaments.get(i).getId(), quantites.get(i)));
        }
        return consultationEnregistree;
    }

    public List<OrdonnanceFille> lignesOrdonnance(int idConsultation) {
        return ordonnanceRepository.findByIdConsultation(idConsultation)
                .map(ordonnance -> ordonnanceFilleRepository.findByIdOrdonnance(ordonnance.getId()))
                .orElseGet(List::of);
    }
}
