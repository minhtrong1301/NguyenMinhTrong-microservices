package com.example.inventoryservice.dto;

// DTO nhan thong bao don hang da hoan thanh pha che
public record OrderPreparationCompletedMessage(
        Long orderId,
        String orderCode
) {}