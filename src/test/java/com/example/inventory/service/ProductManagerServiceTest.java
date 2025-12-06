package com.example.inventory.service;

import com.example.inventory.exception.ProductNotFoundException;
import com.example.inventory.model.Product;
import com.example.inventory.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductManagerServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductManagerService service;

    @Test
    void testFindProductSuccess() {
        Product product = new Product(1L, "SKU-123", "Laptop", 50);
        when(repository.findBySku("SKU-123")).thenReturn(Optional.of(product));

        Product result = service.findProductBySku("SKU-123");

        assertEquals("Laptop", result.getName());
        verify(repository).findBySku("SKU-123");
    }

    @Test
    void testFindProductNotFound() {
        when(repository.findBySku("BAD-SKU")).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> service.findProductBySku("BAD-SKU"));
    }

    @Test
    void testRestockProductSuccess() {
        Product product = new Product(1L, "SKU-123", "Laptop", 10);
        when(repository.findBySku("SKU-123")).thenReturn(Optional.of(product));

        Product restocked = service.restockProduct("SKU-123", 5);

        assertEquals(15, restocked.getQuantity());
        verify(repository).save(product);
        verify(repository).findBySku("SKU-123");
    }

    @Test
    void testRestockProductNotFound() {
        when(repository.findBySku("BAD-SKU")).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> service.restockProduct("BAD-SKU", 5));
    }
}
