package com.jetable.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Panier {

    @Id
    @GeneratedValue
    private int id;
    private List<Product> products = new  ArrayList<>();
    private Double totalPrix;

    public Panier(int id, List<Product> products, Double totalPrix) {
        this.id = id;
        this.products = products;
        this.totalPrix = totalPrix;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public Double getTotalPrix() {
        return totalPrix;
    }

    public void setTotalPrix(Double totalPrix) {
        this.totalPrix = totalPrix;
    }

    @Override
    public String toString() {
        return "Panier{" +
                "id=" + id +
                ", products=" + products +
                ", totalPrix=" + totalPrix +
                '}';
    }
}
