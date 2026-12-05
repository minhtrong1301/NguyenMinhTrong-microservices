
package com.example.orderservice.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CafeTableRequest {

    // So hieu ban, khong duoc de trong
    @NotBlank(message = "So hieu ban khong duoc de trong")
    @Size(max = 20, message = "So hieu ban khong duoc vuot qua 20 ky tu")
    private String tableNumber;

    // Suc chua toi thieu la 1 nguoi
    @NotNull(message = "Suc chua khong duoc de trong")
    @Min(value = 1, message = "Suc chua phai lon hon hoac bang 1")
    private Integer capacity;

    // Trang thai ban khong duoc de trong
    @NotNull(message = "Trang thai ban khong duoc de trong")
    private Integer status;

    public CafeTableRequest() {
    }

    public String getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(String tableNumber) {
        this.tableNumber = tableNumber;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
