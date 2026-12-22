
package com.example.orderservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

// DTO nhận dữ liệu cập nhật đơn hàng
public record UpdateOrderRequest(

        // Danh sách món ăn cần cập nhật
        @NotEmpty(message = "Don hang phai co it nhat mot mon an")
        List<@NotNull @Valid OrderItemRequest> items,

        // ID bàn (có thể để null)
        Long tableId

) {}
