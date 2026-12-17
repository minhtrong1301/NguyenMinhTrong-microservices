package com.example.orderservice.dto;

public record OrderPreparationCompletedMessage(
        Long orderId,
        String orderCode
) {}