
package com.example.menuservice.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record MenuItemRequest(

        // Tên món không được để trống và tối đa 150 ký tự
        @NotBlank(message = "Ten mon khong duoc de trong")
        @Size(max = 150, message = "Ten mon khong duoc vuot qua 150 ky tu")
        String name,

        // Mô tả tối đa 1000 ký tự
        @Size(max = 1000, message = "Mo ta khong duoc vuot qua 1000 ky tu")
        String description,

        // Giá phải lớn hơn 0
        @NotNull(message = "Gia mon khong duoc de trong")
        @Positive(message = "Gia mon phai lon hon 0")
        BigDecimal price,

        // Trạng thái và danh mục không được để trống
        @NotNull(message = "Trang thai khong duoc de trong")
        Integer status,

        @NotNull(message = "Danh muc khong duoc de trong")
        Long categoryId

) {}
