
package com.example.inventoryservice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(
    name = "ingredient_reservations",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"order_id", "ingredient_id"}
        )
    }
)
public class IngredientReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID đơn hàng từ Order Service
    @Column(name = "order_id", nullable = false)
    private Long orderId;

    // Mã đơn hàng
    @Column(name = "order_code", nullable = false, length = 50)
    private String orderCode;

    // Nguyên liệu được giữ chỗ
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id", nullable = false)
    private Ingredient ingredient;

    // Số lượng nguyên liệu đã giữ
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal reservedQuantity;

    // RESERVED, CONSUMED hoặc REJECTED
    @Column(nullable = false, length = 20)
    private String status;

    public IngredientReservation() {
    }

    public IngredientReservation(
            Long orderId,
            String orderCode,
            Ingredient ingredient,
            BigDecimal reservedQuantity,
            String status) {
        this.orderId = orderId;
        this.orderCode = orderCode;
        this.ingredient = ingredient;
        this.reservedQuantity = reservedQuantity;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
    }

    public BigDecimal getReservedQuantity() {
        return reservedQuantity;
    }

    public void setReservedQuantity(BigDecimal reservedQuantity) {
        this.reservedQuantity = reservedQuantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
