package com.jetable.repository;

import com.jetable.model.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaiementRepository extends JpaRepository<Paiement, Integer> {
    Paiement findByidCommande (int idCommande);
}
