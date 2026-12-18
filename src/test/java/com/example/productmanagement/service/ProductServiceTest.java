package com.example.productmanagement.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.example.productmanagement.dto.ProductRequest;
import com.example.productmanagement.dto.ProductResponse;
import com.example.productmanagement.entity.Product;
import com.example.productmanagement.exception.DuplicateResourceException;
import com.example.productmanagement.exception.ResourceNotFoundException;
import com.example.productmanagement.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private ProductRequest sampleRequest() {
        return new ProductRequest("Laptop", "Gaming laptop", new BigDecimal("55000.00"), 10, "Electronics");
    }

    @Test
    void create_shouldSaveAndReturnProduct() {
        when(repository.existsByNameIgnoreCase("Laptop")).thenReturn(false);
        when(repository.save(any(Product.class))).thenAnswer(inv -> {
            Product p = inv.getArgument(0);
            p.setId(1L);
            return p;
        });

        ProductResponse response = service.create(sampleRequest());

        assertEquals(1L, response.id());
        assertEquals("Laptop", response.name());
        verify(repository).save(any(Product.class));
    }

    @Test
    void create_shouldThrowWhenNameAlreadyExists() {
        when(repository.existsByNameIgnoreCase("Laptop")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> service.create(sampleRequest()));
        verify(repository, never()).save(any());
    }

    @Test
    void getById_shouldReturnProduct() {
        Product p = new Product();
        p.setId(1L);
        p.setName("Laptop");
        p.setPrice(new BigDecimal("55000"));
        p.setQuantity(10);
        when(repository.findById(1L)).thenReturn(Optional.of(p));

        ProductResponse response = service.getById(1L);

        assertEquals("Laptop", response.name());
    }

    @Test
    void getById_shouldThrowWhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.getById(99L));
    }

    @Test
    void update_shouldChangeFields() {
        Product existing = new Product();
        existing.setId(1L);
        existing.setName("Old");
        existing.setPrice(new BigDecimal("10"));
        existing.setQuantity(1);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));

        ProductResponse response = service.update(1L, sampleRequest());

        assertEquals("Laptop", response.name());
        assertEquals(10, response.quantity());
    }

    @Test
    void delete_shouldRemoveProduct() {
        Product p = new Product();
        p.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(p));

        service.delete(1L);

        verify(repository).delete(p);
    }

    @Test
    void delete_shouldThrowWhenNotFound() {
        when(repository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.delete(5L));
    }
}
