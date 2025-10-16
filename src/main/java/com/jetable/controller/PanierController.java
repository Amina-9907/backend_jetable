package com.jetable.controller;

import com.jetable.model.Panier;
import com.jetable.model.User;
import com.jetable.service.PanierService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/panier")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PanierController {
    private final PanierService service;

    @GetMapping("/{userId}")
    public Panier getPanier(@PathVariable User user) {
        return service.getPanierByUser(user);
    }

    @PostMapping("/{userId}/items")
    public Panier ajouterProduit(
            @PathVariable User user,
            @RequestBody AjouterProduitRequest request
    ) {
        return service.ajouterProduit(user, request.getProduitId(), request.getQuantite());
    }

    @PutMapping("/{userId}/items/{itemId}")
    public Panier updateQuantite(
            @PathVariable User user,
            @PathVariable Long itemId,
            @RequestBody UpdateQuantiteRequest request
    ) {
        return service.updateQuantite(user, itemId, request.getQuantite());
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> vider(@PathVariable User user) {
        service.viderPanier(user);
        return ResponseEntity.noContent().build();
    }

    @Data
    static class AjouterProduitRequest {
        private Long produitId;
        private Integer quantite;
    }

    @Data
    static class UpdateQuantiteRequest {
        private Integer quantite;
    }
}

