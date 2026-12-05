
package com.example.menuservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// DTO nhận dữ liệu danh mục
public record CategoryRequest(

        @NotBlank(message = "Ten danh muc khong duoc de trong")
        @Size(max = 100, message = "Ten danh muc khong duoc vuot qua 100 ky tu")
        String name,

        @Size(max = 500, message = "Mo ta khong duoc vuot qua 500 ky tu")
        String description

) {}
