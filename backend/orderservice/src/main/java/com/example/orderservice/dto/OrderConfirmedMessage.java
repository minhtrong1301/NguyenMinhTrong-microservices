package com.example.orderservice.dto;

import java.util.List;

public record OrderConfirmedMessage(

        Long orderId,

        String orderCode,

        List<OrderItemMessage> items

) {
    public record OrderItemMessage(
            Long menuItemId,
            Integer quantity
    ) {
    }
}