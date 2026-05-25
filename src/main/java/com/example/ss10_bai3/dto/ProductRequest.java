package com.example.ss10_bai3.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequest {

    @NotBlank
    private String name;

    @NotNull
    @Min(0)
    private Long quantity;

    @NotBlank
    private String sku;
}
