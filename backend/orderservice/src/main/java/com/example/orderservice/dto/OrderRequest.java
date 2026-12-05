
package com.example.orderservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

// DTO nhận dữ liệu đơn hàng
public record OrderRequest(

        // Mã đơn hàng
        @NotBlank(message = "Mã đơn hàng không được để trống")
        @Size(max = 50, message = "Ma don hang khong duoc vuot qua 50 ky tu")
        String orderCode,

        // Tổng tiền
        @NotNull(message = "Tong tien khong duoc de trong")
        @DecimalMin(value = "0.00", message = "Tong tien khong duoc am")
        BigDecimal totalAmount,

        // Trạng thái đơn hàng
        @NotNull(message = "Trang thai don hang khong duoc de trong")
        Integer status,

        // ID bàn
        Long tableId

) {}
