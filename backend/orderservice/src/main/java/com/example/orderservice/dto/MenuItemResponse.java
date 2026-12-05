package com.example.orderservice.dto;

import java.math.BigDecimal;

// DTO nhận thông tin món ăn từ Menu Service
public record MenuItemResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer status,
        Long categoryId,
        String categoryName
) {}