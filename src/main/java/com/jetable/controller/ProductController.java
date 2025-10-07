package com.jetable.controller;

import com.jetable.exceptions.ProductNotFoundException;
import com.jetable.model.Product;
import com.jetable.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class ProductController {
    @Autowired
    ProductRepository productRepository;

    @GetMapping(value = "/Produits")
    public List<Product> listeDesProduits() {
        List<Product> products = productRepository.findAll();
        if (products.isEmpty()) throw new ProductNotFoundException("Aucun produit n'est disponible");
        return products;
    }
}
