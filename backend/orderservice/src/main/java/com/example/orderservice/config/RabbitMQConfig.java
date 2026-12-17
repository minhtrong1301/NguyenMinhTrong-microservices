
package com.example.orderservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;

import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // ==========================================
    // EMAIL
    // ==========================================

    public static final String EMAIL_QUEUE = "email.queue";
    public static final String QUEUE_NAME = "email.queue";

    @Bean
    public Queue emailQueue() {
        return new Queue(EMAIL_QUEUE, true);
    }

    // ==========================================
    // CAU HINH DEAD LETTER EXCHANGE
    // ==========================================

    public static final String DEAD_LETTER_EXCHANGE = "cafe.order.dlx";

    // ==========================================
    // XU LY DON HANG
    // ==========================================

    public static final String ORDER_EXCHANGE = "cafe.order.exchange";
    public static final String INVENTORY_QUEUE = "inventory.order.queue";
    public static final String ORDER_ROUTING_KEY = "order.confirmed";

    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE, true, false);
    }

    @Bean
    public Queue inventoryOrderQueue() {
        return QueueBuilder.durable(INVENTORY_QUEUE)
                .deadLetterExchange(DEAD_LETTER_EXCHANGE)
                .deadLetterRoutingKey("order.rejected")
                .build();
    }

    @Bean
    public Binding inventoryOrderBinding(
            @Qualifier("inventoryOrderQueue") Queue inventoryOrderQueue,
            @Qualifier("orderExchange") DirectExchange orderExchange) {

        return BindingBuilder
                .bind(inventoryOrderQueue)
                .to(orderExchange)
                .with(ORDER_ROUTING_KEY);
    }

    // ==========================================
    // HOAN THANH PHA CHE
    // ==========================================

    public static final String PREPARATION_COMPLETED_EXCHANGE =
            "cafe.preparation.exchange";

    public static final String PREPARATION_COMPLETED_QUEUE =
            "inventory.preparation.completed.queue";

    public static final String PREPARATION_COMPLETED_ROUTING_KEY =
            "order.preparation.completed";

    @Bean
    public DirectExchange preparationCompletedExchange() {
        return new DirectExchange(
                PREPARATION_COMPLETED_EXCHANGE, true, false);
    }

    @Bean
    public Queue preparationCompletedQueue() {
        return QueueBuilder.durable(PREPARATION_COMPLETED_QUEUE)
                .deadLetterExchange(DEAD_LETTER_EXCHANGE)
                .deadLetterRoutingKey("preparation.completed.rejected")
                .build();
    }

    @Bean
    public Binding preparationCompletedBinding(
            @Qualifier("preparationCompletedQueue") Queue preparationCompletedQueue,
            @Qualifier("preparationCompletedExchange") DirectExchange preparationCompletedExchange) {

        return BindingBuilder
                .bind(preparationCompletedQueue)
                .to(preparationCompletedExchange)
                .with(PREPARATION_COMPLETED_ROUTING_KEY);
    }

    // ==========================================
    // HUY DON HANG
    // ==========================================

    public static final String ORDER_CANCELLED_EXCHANGE =
            "cafe.order.cancelled.exchange";

    public static final String ORDER_CANCELLED_QUEUE =
            "inventory.order.cancelled.queue";

    public static final String ORDER_CANCELLED_ROUTING_KEY =
            "order.cancelled";

    @Bean
    public DirectExchange orderCancelledExchange() {
        return new DirectExchange(
                ORDER_CANCELLED_EXCHANGE, true, false);
    }

    @Bean
    public Queue orderCancelledQueue() {
        return QueueBuilder.durable(ORDER_CANCELLED_QUEUE)
                .deadLetterExchange(DEAD_LETTER_EXCHANGE)
                .deadLetterRoutingKey("order.cancelled.rejected")
                .build();
    }

    @Bean
    public Binding orderCancelledBinding(
            @Qualifier("orderCancelledQueue") Queue orderCancelledQueue,
            @Qualifier("orderCancelledExchange") DirectExchange orderCancelledExchange) {

        return BindingBuilder
                .bind(orderCancelledQueue)
                .to(orderCancelledExchange)
                .with(ORDER_CANCELLED_ROUTING_KEY);
    }

    // ==========================================
    // JSON MESSAGE CONVERTER
    // ==========================================

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
