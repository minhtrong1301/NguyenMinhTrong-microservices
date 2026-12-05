
package com.example.orderservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// DTO trả thông tin đơn hàng
public record OrderResponse(
        Long id,
        String orderCode,
        BigDecimal totalAmount,
        Integer status,
        LocalDateTime orderDate,
        Long tableId,
        String tableNumber
) {}
