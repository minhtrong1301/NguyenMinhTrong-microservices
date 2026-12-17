package com.example.orderservice.producer;

import com.example.orderservice.config.RabbitMQConfig;
import com.example.orderservice.dto.OrderPreparationCompletedMessage;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderPreparationCompletedProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderPreparationCompletedProducer(
            RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Gui thong bao don hang da hoan thanh pha che
    public void sendPreparationCompleted(
            OrderPreparationCompletedMessage message) {

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.PREPARATION_COMPLETED_EXCHANGE,
                RabbitMQConfig.PREPARATION_COMPLETED_ROUTING_KEY,
                message
        );

        System.out.println("================================");
        System.out.println("Order Service - Gui thong bao hoan thanh pha che");
        System.out.println("Order ID: " + message.orderId());
        System.out.println("Order Code: " + message.orderCode());
        System.out.println("================================");
    }
}