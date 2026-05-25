package com.example.ss10_bai3.controller;

import com.example.ss10_bai3.dto.KeeperRequest;
import com.example.ss10_bai3.entity.WarehouseKeeper;
import com.example.ss10_bai3.service.WarehouseKeeperService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class WarehouseKeeperController {

    private final WarehouseKeeperService keeperService;

    @PostMapping
    public WarehouseKeeper create(@Valid @RequestBody KeeperRequest request) {

        return keeperService.createKeeper(request);
    }
}