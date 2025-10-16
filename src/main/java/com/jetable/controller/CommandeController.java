package com.jetable.controller;


import com.jetable.model.Commande;
import com.jetable.model.User;
import com.jetable.service.CommandeService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commandes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CommandeController {
    private final CommandeService service;

    @GetMapping
    public List<Commande> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Commande getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Commande> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    @PostMapping
    public Commande creer(@RequestBody CreerCommandeRequest request) {
        return service.creerCommande(request.getUser(), request.getAdresseLivraison());
    }

    @PatchMapping("/{id}/statut")
    public Commande updateStatut(
            @PathVariable Long id,
            @RequestBody UpdateStatutRequest request
    ) {
        return service.updateStatut(id, request.getStatut());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> annuler(@PathVariable Long id) {
        service.annuler(id);
        return ResponseEntity.noContent().build();
    }

    @Data
    static class CreerCommandeRequest {
        private User user;
        private String adresseLivraison;
    }

    @Data
    static class UpdateStatutRequest {
        private Commande.StatutCommande statut;
    }
}