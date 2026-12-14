package com.projet.repository;

import com.projet.model.Ordonnance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OrdonnanceRepository extends JpaRepository<Ordonnance, Integer> {
    Optional<Ordonnance> findByIdConsultation(int idConsultation);
}
