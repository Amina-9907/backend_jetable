package com.jetable.service;

import com.jetable.repository.PanierRepository;
import com.jetable.repository.ProductRepository;

public class PanierService {
    private  final PanierRepository panierRepository;
    private final  ProductRepository productRepository;

    public PanierService(PanierRepository panierRepository, ProductRepository productRepository) {
        this.panierRepository = panierRepository;
        this.productRepository = productRepository;
    }

}
