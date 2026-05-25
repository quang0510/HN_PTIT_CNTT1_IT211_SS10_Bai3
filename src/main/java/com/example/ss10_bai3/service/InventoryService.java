package com.example.ss10_bai3.service;

import com.example.ss10_bai3.dto.InventoryRequest;
import com.example.ss10_bai3.entity.Product;
import com.example.ss10_bai3.repository.ProductRepository;
import com.example.ss10_bai3.repository.WarehouseKeeperRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;

    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public String importInventory(InventoryRequest request) {

        keeperRepository.findById(request.getKeeperId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã nhân viên kho"));

        productRepository.findBySku(request.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU"));

        productRepository.importStock(request.getSku(), request.getQuantity());

        return "Import thành công";
    }

    @Transactional
    public String exportInventory(InventoryRequest request) {

        keeperRepository.findById(request.getKeeperId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã nhân viên kho"));

        Product product = productRepository
                .findBySku(request.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU"));

        if (product.getQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        productRepository.exportStock(request.getSku(), request.getQuantity());

        return "Export thành công";
    }

    public List<Product> lowStockProducts() {
        return productRepository.findByQuantityLessThan(5L);
    }
}