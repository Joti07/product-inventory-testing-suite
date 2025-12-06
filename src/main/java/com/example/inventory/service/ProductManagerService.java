package com.example.inventory.service;

import com.example.inventory.exception.ProductNotFoundException;
import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductManagerService {

    private final ProductRepository repository;

    public ProductManagerService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product findProductBySku(String sku) {
        return repository.findBySku(sku)
                .orElseThrow(() -> new ProductNotFoundException(sku));
    }

    public Product restockProduct(String sku, int quantityToAdd) {
        Product product = repository.findBySku(sku)
                .orElseThrow(() -> new ProductNotFoundException(sku));

        product.setQuantity(product.getQuantity() + quantityToAdd);
        return repository.save(product);
    }
}
