
package com.example.orderservice.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderResponse {

    private Long id;
    private String orderCode;
    private BigDecimal totalAmount;
    private Integer status;
    private LocalDateTime orderDate;
    private Long tableId;
    private String tableNumber;

    public OrderResponse() {
    }

    public OrderResponse(
            Long id,
            String orderCode,
            BigDecimal totalAmount,
            Integer status,
            LocalDateTime orderDate,
            Long tableId,
            String tableNumber) {

        this.id = id;
        this.orderCode = orderCode;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
        this.tableId = tableId;
        this.tableNumber = tableNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public String getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(String tableNumber) {
        this.tableNumber = tableNumber;
    }
}
