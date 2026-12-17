package com.example.inventoryservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record IngredientRequest(

        @NotBlank(message = "Ten nguyen lieu khong duoc de trong")
        String name,

        @NotBlank(message = "Don vi tinh khong duoc de trong")
        String unit,

        @NotNull(message = "So luong ton kho khong duoc de trong")
        @DecimalMin(value = "0.0", message = "So luong ton kho khong duoc am")
        BigDecimal quantityInStock

) {
}