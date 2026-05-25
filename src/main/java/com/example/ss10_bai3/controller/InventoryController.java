package com.example.ss10_bai3.controller;

import com.example.ss10_bai3.dto.InventoryRequest;
import com.example.ss10_bai3.entity.Product;
import com.example.ss10_bai3.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public String importInventory(@Valid @RequestBody InventoryRequest request) {
        return inventoryService.importInventory(request);
    }

    @PostMapping("/export")
    public String exportInventory(@Valid @RequestBody InventoryRequest request) {
        return inventoryService.exportInventory(request);
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {
        return inventoryService.lowStockProducts();
    }
}