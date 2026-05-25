package com.example.ss10_bai3.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryRequest {

    @NotBlank
    private String sku;

    @NotNull
    @Min(1)
    private Long quantity;

    @NotNull
    private Long keeperId;
}