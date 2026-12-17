
package com.example.orderservice.producer;

import com.example.orderservice.config.RabbitMQConfig;
import com.example.orderservice.dto.OrderCancelledMessage;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderCancelledProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderCancelledProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Gui thong bao don hang da bi huy
    public void sendOrderCancelled(OrderCancelledMessage message) {

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.ORDER_CANCELLED_EXCHANGE,
                RabbitMQConfig.ORDER_CANCELLED_ROUTING_KEY,
                message
        );

        System.out.println("================================");
        System.out.println("Order Service - Gui thong bao huy don hang");
        System.out.println("Order ID: " + message.orderId());
        System.out.println("Order Code: " + message.orderCode());
        System.out.println("================================");
    }
}
