package com.projet.repository;

import com.projet.model.OrdonnanceFille;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdonnanceFilleRepository extends JpaRepository<OrdonnanceFille, Integer> {
    List<OrdonnanceFille> findByIdOrdonnance(int idOrdonnance);
}
