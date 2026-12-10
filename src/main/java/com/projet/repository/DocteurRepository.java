package com.projet.repository;

import com.projet.model.Docteur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocteurRepository extends JpaRepository<Docteur, Integer> {
}
