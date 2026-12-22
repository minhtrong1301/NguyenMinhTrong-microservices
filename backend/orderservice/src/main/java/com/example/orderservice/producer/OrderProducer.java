
package com.example.orderservice.producer;

import com.example.orderservice.config.RabbitMQConfig;
import com.example.orderservice.dto.OrderConfirmedMessage;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Component
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Gui thong tin don hang sang Inventory Service
    public void sendOrderConfirmed(OrderConfirmedMessage message) {

        CorrelationData correlationData =
                new CorrelationData(UUID.randomUUID().toString());

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.ORDER_EXCHANGE,
                RabbitMQConfig.ORDER_ROUTING_KEY,
                message,
                correlationData
        );

        try {
            CorrelationData.Confirm confirm =
                    correlationData.getFuture().get(5, TimeUnit.SECONDS);

            if (confirm == null || !confirm.ack()) {
                throw new IllegalStateException(
                        "RabbitMQ khong xac nhan da nhan Message: "
                                + (confirm != null ? confirm.reason() : "Khong co phan hoi")
                );
            }

            if (correlationData.getReturned() != null) {
                throw new IllegalStateException(
                        "RabbitMQ khong the dinh tuyen Message den Queue"
                );
            }

            System.out.println("================================");
            System.out.println("Order Service - Gui don hang thanh cong");
            System.out.println("Order ID: " + message.orderId());
            System.out.println("Order Code: " + message.orderCode());
            System.out.println("================================");

        } catch (Exception ex) {
            throw new IllegalStateException(
                    "Gui Message sang Inventory Service that bai",
                    ex
            );
        }
    }
}
