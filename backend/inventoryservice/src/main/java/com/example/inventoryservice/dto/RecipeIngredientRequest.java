package com.example.inventoryservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RecipeIngredientRequest(

        @NotNull(message = "Ma mon khong duoc de trong")
        Long menuItemId,

        @NotNull(message = "Ma nguyen lieu khong duoc de trong")
        Long ingredientId,

        @NotNull(message = "So luong nguyen lieu khong duoc de trong")
        @DecimalMin(value = "0.01", message = "So luong phai lon hon 0")
        BigDecimal quantityRequired

) {
}