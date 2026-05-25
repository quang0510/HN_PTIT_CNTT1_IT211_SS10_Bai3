package com.example.ss10_bai3.controller;

import com.example.ss10_bai3.dto.ProductRequest;
import com.example.ss10_bai3.entity.Product;
import com.example.ss10_bai3.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product create(@Valid @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }
}