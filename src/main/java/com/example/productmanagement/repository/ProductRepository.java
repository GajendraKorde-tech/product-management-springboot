package com.example.productmanagement.repository;

import com.example.productmanagement.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA writes the implementation for us.
 * JpaRepository already gives: save, findById, findAll, deleteById, existsById...
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Spring builds the SQL from the method name:
    // SELECT * FROM products WHERE LOWER(name) LIKE %?%
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);

    boolean existsByNameIgnoreCase(String name);
}
