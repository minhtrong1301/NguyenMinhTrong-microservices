
package com.example.orderservice.service;

import com.example.orderservice.dto.request.OrderRequest;
import com.example.orderservice.dto.response.OrderResponse;
import com.example.orderservice.entity.CafeTable;
import com.example.orderservice.entity.Order;
import com.example.orderservice.exception.ResourceNotFoundException;
import com.example.orderservice.repository.CafeTableRepository;
import com.example.orderservice.repository.OrderRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CafeTableRepository cafeTableRepository;

    public OrderService(
            OrderRepository orderRepository,
            CafeTableRepository cafeTableRepository) {

        this.orderRepository = orderRepository;
        this.cafeTableRepository = cafeTableRepository;
    }

    // Chuyen Entity sang Response DTO
    private OrderResponse convertToResponse(Order order) {

        Long tableId = null;
        String tableNumber = null;

        if (order.getCafeTable() != null) {
            tableId = order.getCafeTable().getId();
            tableNumber = order.getCafeTable().getTableNumber();
        }

        return new OrderResponse(
                order.getId(),
                order.getOrderCode(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getOrderDate(),
                tableId,
                tableNumber
        );
    }

    // Lay danh sach don hang
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Lay don hang theo ID
    public OrderResponse getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay don hang co ID: " + id));

        return convertToResponse(order);
    }

    // Tao don hang
    public OrderResponse createOrder(OrderRequest request) {

        Order order = new Order();

        order.setOrderCode(request.getOrderCode());
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus(request.getStatus());

        // Tu dong lay thoi gian tao don
        order.setOrderDate(LocalDateTime.now());

        // Gan ban cho don hang neu co tableId
        if (request.getTableId() != null) {

            CafeTable cafeTable = cafeTableRepository
                    .findById(request.getTableId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Khong tim thay ban co ID: " + request.getTableId()));

            order.setCafeTable(cafeTable);
        }

        Order savedOrder = orderRepository.save(order);

        return convertToResponse(savedOrder);
    }

    // Cap nhat don hang
    public OrderResponse updateOrder(Long id, OrderRequest request) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay don hang co ID: " + id));

        order.setOrderCode(request.getOrderCode());
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus(request.getStatus());

        // Cap nhat ban cho don hang
        if (request.getTableId() != null) {

            CafeTable cafeTable = cafeTableRepository
                    .findById(request.getTableId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Khong tim thay ban co ID: " + request.getTableId()));

            order.setCafeTable(cafeTable);

        } else {
            order.setCafeTable(null);
        }

        Order updatedOrder = orderRepository.save(order);

        return convertToResponse(updatedOrder);
    }

    // Xoa don hang
    public void deleteOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Khong tim thay don hang co ID: " + id));

        orderRepository.delete(order);
    }
}
