package com.example.inventory.model;

public class Product {
    private Long id;
    private String sku;
    private String name;
    private int quantity;

    public Product(Long id, String sku, String name, int quantity) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.quantity = quantity;
    }

    public Long getId() { return id; }
    public String getSku() { return sku; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
