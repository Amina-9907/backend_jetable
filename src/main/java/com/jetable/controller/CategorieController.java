package com.jetable.controller;

import com.jetable.model.Categorie;
import com.jetable.service.CategorieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorie")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CategorieController {
    private final CategorieService service;

    @GetMapping
    public List<Categorie> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Categorie getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Categorie create(@RequestBody Categorie categorie) {
        return service.create(categorie);
    }

    @PutMapping("/{id}")
    public Categorie update(@PathVariable Long id, @RequestBody Categorie categorie) {
        return service.update(id, categorie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
