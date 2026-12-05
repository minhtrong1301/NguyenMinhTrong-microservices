
package com.example.orderservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

// DTO nhận thông tin tạo đơn hàng mới
public record CreateOrderRequest(

        // Danh sách món ăn trong đơn hàng
        @NotEmpty(message = "Don hang phai co it nhat mot mon an")
        List<@NotNull @Valid OrderItemRequest> items,

        // ID bàn được chọn (có thể để trống)
        Long tableId

) {}
