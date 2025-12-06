package com.example.inventory.repository;

import com.example.inventory.model.Product;

import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findBySku(String sku);
    Product save(Product product);
}
