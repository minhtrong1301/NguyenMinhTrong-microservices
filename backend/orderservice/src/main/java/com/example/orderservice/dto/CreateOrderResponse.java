
package com.example.orderservice.dto;

import java.math.BigDecimal;

// DTO trả kết quả sau khi tạo đơn hàng thành công
public record CreateOrderResponse(

        // ID đơn hàng vừa được tạo
        Long id,

        // Tổng tiền của đơn hàng
        BigDecimal totalAmount

) {}
