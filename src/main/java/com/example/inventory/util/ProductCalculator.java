package com.example.inventory.util;

public class ProductCalculator {

    public double calculateDiscountedPrice(double originalPrice, double discountRate) {
        if (discountRate < 0 || discountRate > 100) {
            throw new IllegalArgumentException("Invalid discount rate");
        }
        return originalPrice - (originalPrice * (discountRate / 100));
    }

    public boolean isQuantitySufficient(int currentQuantity, int requiredQuantity) {
        return currentQuantity >= requiredQuantity;
    }
}
