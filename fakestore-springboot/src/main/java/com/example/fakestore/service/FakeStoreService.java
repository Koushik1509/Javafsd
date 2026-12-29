package com.example.fakestore.service;

import com.example.fakestore.dto.FakeStoreProduct;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.Arrays;
import java.util.List;

@Service
public class FakeStoreService {
    private final RestClient client = RestClient.builder().baseUrl("https://fakestoreapi.com").build();

    public List<FakeStoreProduct> getProducts() {
        FakeStoreProduct[] result = client.get().uri("/products").retrieve().body(FakeStoreProduct[].class);
        return result == null ? List.of() : Arrays.asList(result);
    }
    public FakeStoreProduct getProduct(Long id) {
        return client.get().uri("/products/{id}", id).retrieve().body(FakeStoreProduct.class);
    }
}
