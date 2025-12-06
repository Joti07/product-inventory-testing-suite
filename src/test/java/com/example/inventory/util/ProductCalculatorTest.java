package com.example.inventory.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductCalculatorTest {

    ProductCalculator calculator = new ProductCalculator();

    @Test
    void testDiscountNoDiscount() {
        double result = calculator.calculateDiscountedPrice(100, 0);
        assertEquals(100, result);
    }

    @Test
    void testDiscountHalfPrice() {
        double result = calculator.calculateDiscountedPrice(200, 50);
        assertEquals(100, result);
    }

    @Test
    void testDiscountFull() {
        double result = calculator.calculateDiscountedPrice(300, 100);
        assertEquals(0, result);
    }

    @Test
    void testQuantitySufficient() {
        assertTrue(calculator.isQuantitySufficient(10, 5));
    }

    @Test
    void testQuantityInsufficient() {
        assertFalse(calculator.isQuantitySufficient(3, 5));
    }

    @Test
    void testInvalidDiscountRate() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscountedPrice(100, -10));
    }
}
