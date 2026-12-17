package com.example.orderservice.producer;

import com.example.orderservice.config.RabbitMQConfig;
import com.example.orderservice.dto.OrderConfirmedMessage;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Gui thong tin don hang sang Inventory Service
    public void sendOrderConfirmed(OrderConfirmedMessage message) {

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.ORDER_EXCHANGE,
                RabbitMQConfig.ORDER_ROUTING_KEY,
                message
        );

        System.out.println("================================");
        System.out.println("Order Service - Gui don hang qua RabbitMQ");
        System.out.println("Order ID: " + message.orderId());
        System.out.println("Order Code: " + message.orderCode());
        System.out.println("================================");
    }
}