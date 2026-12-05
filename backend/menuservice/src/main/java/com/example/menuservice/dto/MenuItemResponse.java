package com.example.menuservice.dto;

import java.math.BigDecimal;

// DTO trả thông tin món ăn
public record MenuItemResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer status,
        Long categoryId,
        String categoryName
) {}