
package com.example.orderservice.controller;

import com.example.orderservice.service.OrderService;
import com.example.orderservice.dto.MenuItemResponse;
import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.dto.CreateOrderRequest;
import com.example.orderservice.dto.CreateOrderResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.orderservice.dto.OrderDetailResponse;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Lay danh sach don hang
    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // Lay don hang theo ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long id) {

        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    // Lấy chi tiết đơn hàng kèm danh sách món ăn
    @GetMapping("/{id}/detail")
    public ResponseEntity<OrderDetailResponse> getOrderDetail(
            @PathVariable Long id) {

        return ResponseEntity.ok(orderService.getOrderDetail(id));
    }

    // Lay thong tin mon an tu Menu Service
    @GetMapping("/menu-item/{id}")
    public ResponseEntity<MenuItemResponse> getMenuItem(
            @PathVariable Long id) {

        return ResponseEntity.ok(orderService.getMenuItem(id));
    }

    // Tao don hang
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody OrderRequest request) {

        OrderResponse response = orderService.createOrder(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Tao don hang tu danh sach mon an
    @PostMapping("/create")
    public ResponseEntity<CreateOrderResponse> createOrderFromMenu(
            @Valid @RequestBody CreateOrderRequest request) {

        CreateOrderResponse response = orderService.createOrderFromMenu(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Cap nhat don hang
    @PutMapping("/{id}")
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequest request) {

        return ResponseEntity.ok(
                orderService.updateOrder(id, request));
    }

    // Xoa don hang
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }
}
