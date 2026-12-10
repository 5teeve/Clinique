package com.projet.service;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

abstract class CrudService<T> {

    private final JpaRepository<T, Integer> repository;

    CrudService(JpaRepository<T, Integer> repository) {
        this.repository = repository;
    }

    public List<T> tous() {
        return repository.findAll();
    }

    public Optional<T> parId(int id) {
        if (id <= 0) {
            return Optional.empty();
        }
        return repository.findById(id);
    }

    public int total() {
        return Math.toIntExact(repository.count());
    }

    public T enregistrer(T entite) {
        if (entite == null) {
            throw new IllegalArgumentException("Les informations sont manquantes.");
        }
        return repository.save(entite);
    }

    public void supprimer(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Aucun enregistrement ne correspond a l'identifiant " + id + ".");
        }
        repository.deleteById(id);
    }
}
