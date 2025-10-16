package com.jetable.service;

import com.jetable.model.Panier;
import com.jetable.model.PanierItem;
import com.jetable.model.Produit;
import com.jetable.model.User;
import com.jetable.repository.PanierItemRepository;
import com.jetable.repository.PanierRepository;
import com.jetable.repository.ProduitRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PanierService {
        private final PanierRepository panierRepo;
        private final PanierItemRepository itemRepo;
        private final ProduitRepository produitRepo;

        public PanierService(PanierRepository panierRepo, PanierItemRepository itemRepo, ProduitRepository produitRepo) {
            this.panierRepo = panierRepo;
            this.itemRepo = itemRepo;
            this.produitRepo = produitRepo;
        }

        public Panier getPanierByUser(User user) {
            return panierRepo.findByUserId(user.getId())
                    .orElseGet(() -> {
                        Panier panier = Panier.builder()
                                .user(user)
                                .createdAt(LocalDateTime.now())
                                .build();
                        return panierRepo.save(panier);
                    });
        }

        public Panier ajouterProduit(User user, Long produitId, Integer quantite) {
            Panier panier = getPanierByUser(user);
            Produit produit = produitRepo.findById(produitId)
                    .orElseThrow(() -> new RuntimeException("Produit introuvable"));

            Optional<PanierItem> existingItem = itemRepo.findByPanierAndProduit(panier, produit);

            if (existingItem.isPresent()) {
                PanierItem item = existingItem.get();
                item.setQuantite(item.getQuantite() + quantite);
                itemRepo.save(item);
            } else {
                PanierItem item = PanierItem.builder()
                        .panier(panier)
                        .produit(produit)
                        .quantite(quantite)
                        .build();
                itemRepo.save(item);
            }

            return getPanierByUser(user);
        }

        public Panier updateQuantite(User user, Long itemId, Integer quantite) {
            PanierItem item = itemRepo.findById(itemId)
                    .orElseThrow(() -> new RuntimeException("Item introuvable"));

            if (quantite <= 0) {
                itemRepo.delete(item);
            } else {
                item.setQuantite(quantite);
                itemRepo.save(item);
            }

            return getPanierByUser(user);
        }

        public void viderPanier(User user) {
            Panier panier = getPanierByUser(user);
            panier.getItems().clear();
            panierRepo.save(panier);
        }
    }



