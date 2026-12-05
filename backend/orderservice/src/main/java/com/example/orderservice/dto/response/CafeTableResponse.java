
package com.example.orderservice.dto.response;

public class CafeTableResponse {

    private Long id;
    private String tableNumber;
    private Integer capacity;
    private Integer status;

    public CafeTableResponse() {
    }

    public CafeTableResponse(
            Long id,
            String tableNumber,
            Integer capacity,
            Integer status) {

        this.id = id;
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
