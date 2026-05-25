package com.example.ss10_bai3.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class KeeperRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    private String staffCode;
}