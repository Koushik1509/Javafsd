package com.example.fakestore.service;

import com.example.fakestore.exception.ResourceNotFoundException;
import com.example.fakestore.model.Product;
import com.example.fakestore.repository.ProductRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }

    public Product create(Product product) { product.setId(null); return repository.save(product); }
    public Page<Product> getAll(int page, int size, String sortBy, String direction) {
        if (page < 0) throw new IllegalArgumentException("Page index cannot be negative");
        if (size < 1 || size > 100) throw new IllegalArgumentException("Page size must be between 1 and 100");
        Sort sort = "desc".equalsIgnoreCase(direction) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return repository.findAll(PageRequest.of(page, size, sort));
    }
    public Product getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }
    public Product update(Long id, Product input) {
        Product existing = getById(id);
        existing.setTitle(input.getTitle()); existing.setPrice(input.getPrice());
        existing.setDescription(input.getDescription()); existing.setCategory(input.getCategory());
        existing.setImage(input.getImage());
        return repository.save(existing);
    }
    public void delete(Long id) {
        Product existing = getById(id);
        repository.delete(existing);
    }
}
