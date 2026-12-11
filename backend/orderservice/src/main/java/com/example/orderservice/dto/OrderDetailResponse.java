
package com.example.orderservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

// DTO trả về thông tin chi tiết đơn hàng
public record OrderDetailResponse(
        Long id,
        String orderCode,
        BigDecimal totalAmount,
        Integer status,
        LocalDateTime orderDate,
        Long tableId,
        String tableNumber,
        List<OrderItemResponse> items
) {}
