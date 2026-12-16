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
        validerParametres(consultation);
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
        List<Ordonnance> ordonnances = ordonnanceRepository.findAllByIdConsultation(consultationEnregistree.getId());
        Ordonnance ordonnance = ordonnances.isEmpty()
                ? ordonnanceRepository.save(new Ordonnance(0, consultationEnregistree.getId()))
                : ordonnances.get(0);
        for (Ordonnance existante : ordonnances) {
            ordonnanceFilleRepository.deleteAll(ordonnanceFilleRepository.findByIdOrdonnance(existante.getId()));
        }
        for (int i = 0; i < medicaments.size(); i++) {
            ordonnanceFilleRepository.save(new OrdonnanceFille(0, ordonnance.getId(), medicaments.get(i).getId(), quantites.get(i)));
        }
        return consultationEnregistree;
    }

    private void validerParametres(Consultation c) {
        if (c.getTemperature() == null || c.getTemperature() < 30 || c.getTemperature() > 45) {
            throw new IllegalArgumentException("La temperature doit etre comprise entre 30 et 45 °C.");
        }
        if (c.getPoids() == null || c.getPoids() <= 0 || c.getPoids() > 500) {
            throw new IllegalArgumentException("Le poids doit etre compris entre 0 et 500 kg.");
        }
        if (c.getAge() == null || c.getAge() < 0 || c.getAge() > 150) {
            throw new IllegalArgumentException("L'age doit etre compris entre 0 et 150 ans.");
        }
        if (c.getBpm() == null || c.getBpm() < 20 || c.getBpm() > 300) {
            throw new IllegalArgumentException("Le rythme cardiaque doit etre compris entre 20 et 300 bpm.");
        }
        if (c.getTensionHaute() == null || c.getTensionBasse() == null
                || c.getTensionBasse() <= 0 || c.getTensionHaute() <= c.getTensionBasse()) {
            throw new IllegalArgumentException("La tension est invalide : la haute doit etre superieure a la basse.");
        }
    }

    public List<OrdonnanceFille> lignesOrdonnance(int idConsultation) {
        List<OrdonnanceFille> lignes = new ArrayList<>();
        for (Ordonnance ordonnance : ordonnanceRepository.findAllByIdConsultation(idConsultation)) {
            lignes.addAll(ordonnanceFilleRepository.findByIdOrdonnance(ordonnance.getId()));
        }
        return lignes;
    }
}
