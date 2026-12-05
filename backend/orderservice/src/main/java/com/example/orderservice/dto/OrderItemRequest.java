
package com.example.orderservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// DTO nhận thông tin một món ăn trong đơn hàng mới
public record OrderItemRequest(

        // ID món ăn lấy từ Menu Service
        @NotNull(message = "ID mon an khong duoc de trong")
        @Positive(message = "ID mon an phai lon hon 0")
        Long menuItemId,

        // Số lượng món ăn
        @NotNull(message = "So luong khong duoc de trong")
        @Min(value = 1, message = "So luong phai lon hon hoac bang 1")
        Integer quantity

) {}
