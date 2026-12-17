package com.example.inventoryservice.dto;

import java.math.BigDecimal;

public record IngredientResponse(
        Long id,
        String name,
        String unit,
        BigDecimal quantityInStock,
        BigDecimal reservedQuantity,
        BigDecimal availableQuantity
) {
}