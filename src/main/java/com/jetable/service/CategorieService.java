package com.jetable.service;

import com.jetable.model.Categorie;
import com.jetable.repository.CategorieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CategorieService {

    private final CategorieRepository repo;

    public CategorieService(CategorieRepository repo) {
        this.repo = repo;
    }
    public List<Categorie> getAll() {
        return repo.findAll();
    }

    public Categorie getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
    }

    public Categorie create(Categorie categorie) {
        return repo.save(categorie);
    }

    public Categorie update(Long id, Categorie categorie) {
        Categorie existing = getById(id);
        existing.setNom(categorie.getNom());
        existing.setDescription(categorie.getDescription());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

}
