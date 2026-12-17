
package com.example.inventoryservice.dto;

import java.util.List;

public record OrderConfirmedMessage(
        Long orderId,
        String orderCode,
        List<OrderItemMessage> items
) {

    // Thông tin từng món uống trong đơn hàng
    public record OrderItemMessage(
            Long menuItemId,
            Integer quantity
    ) {
    }
}
