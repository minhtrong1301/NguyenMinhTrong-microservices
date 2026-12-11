
package com.example.orderservice.dto;

import java.math.BigDecimal;

// DTO trả về thông tin từng món ăn trong đơn hàng
public record OrderItemResponse(
        Long id,
        Long menuItemId,
        String menuItemName,
        Integer quantity,
        BigDecimal price,
        BigDecimal subtotal
) {}
