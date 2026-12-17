package com.example.inventoryservice.dto;

import java.math.BigDecimal;

public record RecipeIngredientResponse(

        Long id,
        Long menuItemId,
        Long ingredientId,
        String ingredientName,
        String unit,
        BigDecimal quantityRequired

) {
}
