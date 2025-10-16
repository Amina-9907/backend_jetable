package com.jetable.repository;

import com.jetable.model.Panier;
import com.jetable.model.PanierItem;
import com.jetable.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PanierItemRepository extends JpaRepository<PanierItem, Long> {
    Optional<PanierItem> findByPanierAndProduit(Panier panier, Produit produit);
}
