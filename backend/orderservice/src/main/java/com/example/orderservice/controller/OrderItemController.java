
package com.example.orderservice.controller;

import com.example.orderservice.entity.OrderItem;
import com.example.orderservice.service.OrderItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
@CrossOrigin(origins = "*")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @GetMapping
    public ResponseEntity<List<OrderItem>> getAllOrderItems() {
        return ResponseEntity.ok(orderItemService.getAllOrderItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getOrderItemById(@PathVariable Long id) {
        return orderItemService.getOrderItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OrderItem> createOrderItem(@RequestBody OrderItem orderItem) {
        return ResponseEntity.ok(orderItemService.saveOrderItem(orderItem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItem> updateOrderItem(
            @PathVariable Long id,
            @RequestBody OrderItem orderItem) {

        return orderItemService.getOrderItemById(id)
                .map(existingItem -> {
                    existingItem.setMenuItemId(orderItem.getMenuItemId());
                    existingItem.setMenuItemName(orderItem.getMenuItemName());
                    existingItem.setQuantity(orderItem.getQuantity());
                    existingItem.setPrice(orderItem.getPrice());
                    existingItem.setSubtotal(orderItem.getSubtotal());
                    existingItem.setOrder(orderItem.getOrder());

                    return ResponseEntity.ok(
                            orderItemService.saveOrderItem(existingItem)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrderItem(@PathVariable Long id) {
        if (orderItemService.getOrderItemById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        orderItemService.deleteOrderItem(id);
        return ResponseEntity.noContent().build();
    }
}
