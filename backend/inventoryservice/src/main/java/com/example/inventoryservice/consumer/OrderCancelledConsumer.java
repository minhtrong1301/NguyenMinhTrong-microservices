
package com.example.inventoryservice.consumer;

import com.example.inventoryservice.config.RabbitMQConfig;
import com.example.inventoryservice.dto.OrderCancelledMessage;
import com.example.inventoryservice.service.InventoryService;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCancelledConsumer {

    private final InventoryService inventoryService;

    public OrderCancelledConsumer(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Nhan thong bao huy don hang tu Order Service
    @RabbitListener(queues = RabbitMQConfig.ORDER_CANCELLED_QUEUE)
    public void receiveOrderCancelled(OrderCancelledMessage message) {

        System.out.println("================================");
        System.out.println("Inventory Service - Nhan thong bao huy don hang");
        System.out.println("Order ID: " + message.orderId());
        System.out.println("Order Code: " + message.orderCode());

        try {

            // Goi nghiep vu giai phong nguyen lieu
            inventoryService.releaseReservedIngredients(message);

            System.out.println("Da xu ly thong bao huy don hang thanh cong");

        } catch (IllegalArgumentException e) {

            System.err.println(
                    "Tu choi xu ly thong bao huy don: " + e.getMessage());

            // Nem loi de RabbitMQ chuyen message sang DLQ
            throw e;
        }

        System.out.println("================================");
    }
}
