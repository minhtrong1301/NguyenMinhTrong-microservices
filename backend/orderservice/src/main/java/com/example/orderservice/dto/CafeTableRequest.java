package com.example.orderservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// DTO nhận dữ liệu yêu cầu tạo hoặc cập nhật bàn
public record CafeTableRequest(

        // Số hiệu bàn, không được để trống
        @NotBlank(message = "So hieu ban khong duoc de trong")
        @Size(max = 20, message = "So hieu ban khong duoc vuot qua 20 ky tu")
        String tableNumber,

        // Sức chứa tối thiểu là 1 người
        @NotNull(message = "Suc chua khong duoc de trong")
        @Min(value = 1, message = "Suc chua phai lon hon hoac bang 1")
        Integer capacity,

        // Trạng thái bàn không được để trống
        @NotNull(message = "Trang thai ban khong duoc de trong")
        Integer status

) {}