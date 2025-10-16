package com.jetable.controller;

import com.jetable.exceptions.ProductNotFoundException;
import com.jetable.model.Produit;
import com.jetable.repository.ProduitRepository;
import com.jetable.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProduitController {
    private final ProduitService service;

    @GetMapping
    public List<Produit> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Produit getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/categorie/{categorieId}")
    public List<Produit> getByCategorie(@PathVariable Long categorieId) {
        return service.getByCategorie(categorieId);
    }

    @GetMapping("/search")
    public List<Produit> search(@RequestParam String nom) {
        return service.searchByNom(nom);
    }

    @PostMapping
    public Produit create(@RequestBody Produit produit) {
        return service.create(produit);
    }

    @PutMapping("/{id}")
    public Produit update(@PathVariable Long id, @RequestBody Produit produit) {
        return service.update(id, produit);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

