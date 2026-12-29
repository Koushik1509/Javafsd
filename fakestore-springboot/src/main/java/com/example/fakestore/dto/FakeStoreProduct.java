package com.example.fakestore.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FakeStoreProduct(Long id, String title, Double price, String description, String category, String image) {}
