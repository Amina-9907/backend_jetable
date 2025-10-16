package com.jetable.service;

import com.jetable.exceptions.ProductNotFoundException;
import com.jetable.model.Produit;
import com.jetable.repository.CategorieRepository;
import com.jetable.repository.ProduitRepository;

import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class ProduitService {
    private final ProduitRepository repo;
    private final CategorieRepository categorieRepo;

    public ProduitService(ProduitRepository repo, CategorieRepository categorieRepo) {
        this.repo = repo;
        this.categorieRepo = categorieRepo;
    }

    public List<Produit> getAll() {
        return repo.findAll();
    }

    public Produit getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }

    public List<Produit> getByCategorie(Long categorieId) {
        return repo.findByCategorieId(categorieId);
    }

    public List<Produit> searchByNom(String nom) {
        return repo.findByNomContainingIgnoreCase(nom);
    }

    public Produit create(Produit produit) {
        return repo.save(produit);
    }

    public Produit update(Long id, Produit produit) {
        Produit existing = getById(id);
        existing.setNom(produit.getNom());
        existing.setDescription(produit.getDescription());
        existing.setPrix(produit.getPrix());
        existing.setStock(produit.getStock());
        existing.setImageUrl(produit.getImageUrl());
        existing.setCategorie(produit.getCategorie());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
