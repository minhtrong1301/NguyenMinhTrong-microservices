
package com.example.inventoryservice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ingredients")
public class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tên nguyên liệu
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    // Đơn vị tính: ml, g, kg, ...
    @Column(nullable = false, length = 20)
    private String unit;

    // Số lượng tồn kho thực tế
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal quantityInStock;

    // Số lượng đã được giữ chỗ cho các đơn hàng
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal reservedQuantity;

    public Ingredient() {
    }

    public Ingredient(String name, String unit,
                      BigDecimal quantityInStock,
                      BigDecimal reservedQuantity) {
        this.name = name;
        this.unit = unit;
        this.quantityInStock = quantityInStock;
        this.reservedQuantity = reservedQuantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(BigDecimal quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public BigDecimal getReservedQuantity() {
        return reservedQuantity;
    }

    public void setReservedQuantity(BigDecimal reservedQuantity) {
        this.reservedQuantity = reservedQuantity;
    }
}
