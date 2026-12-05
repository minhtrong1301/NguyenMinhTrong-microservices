
package com.example.orderservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class OrderRequest {

    // Ma don hang
    @NotBlank(message = "Ma don hang khong duoc de trong")
    @Size(max = 50, message = "Ma don hang khong duoc vuot qua 50 ky tu")
    private String orderCode;

    // Tong tien
    @NotNull(message = "Tong tien khong duoc de trong")
    @DecimalMin(value = "0.00", message = "Tong tien khong duoc am")
    private BigDecimal totalAmount;

    // Trang thai don hang
    @NotNull(message = "Trang thai don hang khong duoc de trong")
    private Integer status;

    // ID ban
    private Long tableId;

    public OrderRequest() {
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }
}
