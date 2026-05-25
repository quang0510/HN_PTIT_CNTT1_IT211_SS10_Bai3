package com.example.ss10_bai3.service;

import com.example.ss10_bai3.dto.KeeperRequest;
import com.example.ss10_bai3.entity.WarehouseKeeper;
import com.example.ss10_bai3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WarehouseKeeperService {

    private final WarehouseKeeperRepository keeperRepository;

    public WarehouseKeeper createKeeper(KeeperRequest request) {

        WarehouseKeeper keeper = WarehouseKeeper.builder()
                .fullName(request.getFullName())
                .staffCode(request.getStaffCode())
                .build();

        return keeperRepository.save(keeper);
    }
}