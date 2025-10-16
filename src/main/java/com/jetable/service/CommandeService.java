package com.jetable.service;

import com.jetable.model.*;
import com.jetable.repository.CommandeItemRepository;
import com.jetable.repository.CommandeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommandeService {
    private final CommandeRepository commandeRepo;
    private final CommandeItemRepository itemRepo;
    private final PanierService panierService;


    public List<Commande> getAll() {
        return commandeRepo.findAll();
    }

    public Commande getById(Long id) {
        return commandeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande introuvable"));
    }

    public List<Commande> getByUser(Long userId) {
        return commandeRepo.findByUserId(userId);
    }

    public Commande creerCommande(User user, String adresse) {
        Panier panier = panierService.getPanierByUser(user);

        if (panier.getItems().isEmpty()) {
            throw new RuntimeException("Le panier est vide");
        }

        Commande commande = Commande.builder()
                .user(user)
                .total(panier.getTotal())
                .statut(Commande.StatutCommande.EN_ATTENTE)
                .adresseLivraison(adresse)
                .dateCommande(LocalDateTime.now())
                .build();

        commande = commandeRepo.save(commande);

        for (PanierItem panierItem : panier.getItems()) {
            CommandeItem item = CommandeItem.builder()
                    .commande(commande)
                    .produit(panierItem.getProduit())
                    .quantite(panierItem.getQuantite())
                    .prixUnitaire(panierItem.getProduit().getPrix())
                    .build();
            itemRepo.save(item);
        }

        panierService.viderPanier(commande.getUser());

        return getById(commande.getId());
    }

    public Commande updateStatut(Long id, Commande.StatutCommande statut) {
        Commande commande = getById(id);
        commande.setStatut(statut);
        return commandeRepo.save(commande);
    }

    public void annuler(Long id) {
        Commande commande = getById(id);
        commande.setStatut(Commande.StatutCommande.ANNULEE);
        commandeRepo.save(commande);
    }
}