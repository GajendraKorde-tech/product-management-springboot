package com.example.productmanagement.service;

import com.example.productmanagement.dto.PageResponse;
import com.example.productmanagement.dto.ProductRequest;
import com.example.productmanagement.dto.ProductResponse;
import com.example.productmanagement.entity.Product;
import com.example.productmanagement.exception.DuplicateResourceException;
import com.example.productmanagement.exception.ResourceNotFoundException;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Business logic lives here (not in the controller).
 */
@Service
public class ProductService {

    private final ProductRepository repository;

    // Constructor injection (preferred over @Autowired on fields)
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // ---------- CREATE ----------
    @Transactional
    public ProductResponse create(ProductRequest request) {
        if (repository.existsByNameIgnoreCase(request.name())) {
            throw new DuplicateResourceException("Product already exists: " + request.name());
        }
        Product product = new Product();
        copyFields(request, product);
        return ProductResponse.from(repository.save(product));
    }

    // ---------- READ ----------
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getAll(String name, Pageable pageable) {
        Page<Product> page = (name == null || name.isBlank())
                ? repository.findAll(pageable)
                : repository.findByNameContainingIgnoreCase(name, pageable);
        return PageResponse.from(page.map(ProductResponse::from));
    }

    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        return ProductResponse.from(findOrThrow(id));
    }

    // ---------- UPDATE ----------
    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = findOrThrow(id);
        copyFields(request, product);
        return ProductResponse.from(repository.save(product));
    }

    // ---------- DELETE ----------
    @Transactional
    public void delete(Long id) {
        Product product = findOrThrow(id);
        repository.delete(product);
    }

    // ---------- helpers ----------
    private Product findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    private void copyFields(ProductRequest r, Product p) {
        p.setName(r.name());
        p.setDescription(r.description());
        p.setPrice(r.price());
        p.setQuantity(r.quantity());
        p.setCategory(r.category());
    }
}
