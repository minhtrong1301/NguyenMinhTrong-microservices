
package com.example.inventoryservice.dto;

import java.math.BigDecimal;

public record IngredientReservationResponse(
        Long id,
        Long orderId,
        String orderCode,
        Long ingredientId,
        String ingredientName,
        String unit,
        BigDecimal reservedQuantity,
        String status
) {
}
