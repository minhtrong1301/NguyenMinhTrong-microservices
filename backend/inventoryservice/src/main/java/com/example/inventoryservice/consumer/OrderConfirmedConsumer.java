
package com.example.inventoryservice.consumer;

import com.example.inventoryservice.config.RabbitMQConfig;
import com.example.inventoryservice.dto.OrderConfirmedMessage;
import com.example.inventoryservice.service.InventoryService;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConfirmedConsumer {

    private final InventoryService inventoryService;

    public OrderConfirmedConsumer(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Nhận đơn hàng từ RabbitMQ
    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void receiveOrder(OrderConfirmedMessage message) {

        System.out.println("================================");
        System.out.println("Inventory Service - Nhan don hang");

        System.out.println("Order ID: " + message.orderId());
        System.out.println("Order Code: " + message.orderCode());

        try {

            // Gọi Service xử lý giữ chỗ nguyên liệu
            inventoryService.reserveIngredients(message);

            System.out.println(
                    "Xu ly don hang thanh cong: " + message.orderCode()
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Tu choi xu ly don hang: " + e.getMessage()
            );

            throw e;
        }

        System.out.println("================================");
    }
}
