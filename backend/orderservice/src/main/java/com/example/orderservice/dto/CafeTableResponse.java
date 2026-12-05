package com.example.orderservice.dto;

// DTO trả về thông tin bàn
public record CafeTableResponse(
        Long id,
        String tableNumber,
        Integer capacity,
        Integer status
) {}