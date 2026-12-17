package com.example.inventoryservice.consumer;

import com.example.inventoryservice.config.RabbitMQConfig;
import com.example.inventoryservice.dto.OrderPreparationCompletedMessage;
import com.example.inventoryservice.service.InventoryService;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderPreparationCompletedConsumer {

    private final InventoryService inventoryService;

    public OrderPreparationCompletedConsumer(
            InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Nhan thong bao don hang da hoan thanh pha che
    @RabbitListener(queues = RabbitMQConfig.PREPARATION_COMPLETED_QUEUE)
    public void receivePreparationCompleted(
            OrderPreparationCompletedMessage message) {

        System.out.println("================================");
        System.out.println("Inventory Service - Don hang hoan thanh pha che");
        System.out.println("Order ID: " + message.orderId());
        System.out.println("Order Code: " + message.orderCode());

        try {
            inventoryService.consumeReservedIngredients(message);

            System.out.println(
                    "Da tru nguyen lieu thanh cong: "
                            + message.orderCode());

        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Loi xu ly nguyen lieu: " + e.getMessage());
            throw e;
        }

        System.out.println("================================");
    }
}