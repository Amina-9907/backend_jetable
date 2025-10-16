package com.jetable.repository;

import com.jetable.model.Categorie;
import com.jetable.model.Produit;
//import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;


@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {
    List<Produit> findByCategorie(Categorie categorie);
    List<Produit> findByCategorieId(Long categoryId);
    List<Produit> findByNomContainingIgnoreCase(String nom);
}
