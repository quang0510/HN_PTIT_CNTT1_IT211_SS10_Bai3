package com.example.ss10_bai3.service;

import com.example.ss10_bai3.dto.ProductRequest;
import com.example.ss10_bai3.entity.Product;
import com.example.ss10_bai3.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product createProduct(ProductRequest request) {

        Product product = Product.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .build();

        return productRepository.save(product);
    }
}