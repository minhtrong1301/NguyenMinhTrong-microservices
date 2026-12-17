
package com.example.orderservice.dto;

// Thong tin don hang da bi huy
public record OrderCancelledMessage(
        Long orderId,
        String orderCode
) {
}
