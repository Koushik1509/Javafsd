package com.example.fakestore.controller;

import com.example.fakestore.dto.FakeStoreProduct;
import com.example.fakestore.service.FakeStoreService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fakestore")
public class FakeStoreController {
    private final FakeStoreService service;
    public FakeStoreController(FakeStoreService service) { this.service = service; }

    @GetMapping("/products")
    public List<FakeStoreProduct> getExternalProducts() { return service.getProducts(); }

    @GetMapping("/products/{id}")
    public FakeStoreProduct getExternalProduct(@PathVariable Long id) { return service.getProduct(id); }
}
