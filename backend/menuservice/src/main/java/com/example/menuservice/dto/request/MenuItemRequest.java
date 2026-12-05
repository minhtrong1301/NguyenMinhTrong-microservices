package com.example.menuservice.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class MenuItemRequest {

    @NotBlank(message = "Ten mon khong duoc de trong")
    @Size(max = 150, message = "Ten mon khong duoc vuot qua 150 ky tu")
    private String name;

    @Size(max = 1000, message = "Mo ta khong duoc vuot qua 1000 ky tu")
    private String description;

    @NotNull(message = "Gia mon khong duoc de trong")
    @DecimalMin(value = "0.01", message = "Gia mon phai lon hon 0")
    private BigDecimal price;

    @NotNull(message = "Trang thai khong duoc de trong")
    private Integer status;

    @NotNull(message = "Danh muc khong duoc de trong")
    private Long categoryId;

    public MenuItemRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}