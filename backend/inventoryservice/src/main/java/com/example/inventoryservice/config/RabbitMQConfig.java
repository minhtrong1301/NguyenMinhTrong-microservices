
package com.example.inventoryservice.config;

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
    // 1. EXCHANGE VA QUEUE NHAN DON HANG
    // ==========================================

    public static final String EXCHANGE_NAME = "cafe.order.exchange";
    public static final String QUEUE_NAME = "inventory.order.queue";
    public static final String ROUTING_KEY = "order.confirmed";

    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(EXCHANGE_NAME, true, false);
    }

    @Bean
    public Queue inventoryOrderQueue() {
        return QueueBuilder.durable(QUEUE_NAME)
                .deadLetterExchange(DEAD_LETTER_EXCHANGE)
                .deadLetterRoutingKey(DEAD_LETTER_ROUTING_KEY)
                .build();
    }

    @Bean
    public Binding inventoryOrderBinding(
            @Qualifier("inventoryOrderQueue") Queue inventoryOrderQueue,
            @Qualifier("orderExchange") DirectExchange orderExchange) {

        return BindingBuilder.bind(inventoryOrderQueue)
                .to(orderExchange)
                .with(ROUTING_KEY);
    }

    // ==========================================
    // 2. EXCHANGE VA QUEUE HOAN THANH PHA CHE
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
                PREPARATION_COMPLETED_EXCHANGE,
                true,
                false
        );
    }

    @Bean
    public Queue preparationCompletedQueue() {
        return QueueBuilder.durable(PREPARATION_COMPLETED_QUEUE)
                .deadLetterExchange(DEAD_LETTER_EXCHANGE)
                .deadLetterRoutingKey(PREPARATION_COMPLETED_DEAD_LETTER_ROUTING_KEY)
                .build();
    }

    @Bean
    public Binding preparationCompletedBinding(
            @Qualifier("preparationCompletedQueue") Queue preparationCompletedQueue,
            @Qualifier("preparationCompletedExchange") DirectExchange preparationCompletedExchange) {

        return BindingBuilder.bind(preparationCompletedQueue)
                .to(preparationCompletedExchange)
                .with(PREPARATION_COMPLETED_ROUTING_KEY);
    }

    // ==========================================
    // 3. EXCHANGE VA QUEUE HUY DON HANG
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
                ORDER_CANCELLED_EXCHANGE,
                true,
                false
        );
    }

    // Queue huy don: neu xu ly loi, chuyen message sang DLQ
    @Bean
    public Queue orderCancelledQueue() {
        return QueueBuilder.durable(ORDER_CANCELLED_QUEUE)
                .deadLetterExchange(DEAD_LETTER_EXCHANGE)
                .deadLetterRoutingKey(ORDER_CANCELLED_DEAD_LETTER_ROUTING_KEY)
                .build();
    }

    @Bean
    public Binding orderCancelledBinding(
            @Qualifier("orderCancelledQueue") Queue orderCancelledQueue,
            @Qualifier("orderCancelledExchange") DirectExchange orderCancelledExchange) {

        return BindingBuilder.bind(orderCancelledQueue)
                .to(orderCancelledExchange)
                .with(ORDER_CANCELLED_ROUTING_KEY);
    }

    // ==========================================
    // 4. DEAD LETTER EXCHANGE (DLX)
    // ==========================================

    public static final String DEAD_LETTER_EXCHANGE = "cafe.order.dlx";

    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange(DEAD_LETTER_EXCHANGE, true, false);
    }

    // ==========================================
    // 5. DEAD LETTER QUEUE CHO DON HANG
    // ==========================================

    public static final String DEAD_LETTER_QUEUE = "inventory.order.dlq";
    public static final String DEAD_LETTER_ROUTING_KEY = "order.rejected";

    @Bean
    public Queue deadLetterQueue() {
        return new Queue(DEAD_LETTER_QUEUE, true);
    }

    @Bean
    public Binding deadLetterBinding(
            @Qualifier("deadLetterQueue") Queue deadLetterQueue,
            @Qualifier("deadLetterExchange") DirectExchange deadLetterExchange) {

        return BindingBuilder.bind(deadLetterQueue)
                .to(deadLetterExchange)
                .with(DEAD_LETTER_ROUTING_KEY);
    }

    // ==========================================
    // 6. DEAD LETTER QUEUE CHO HOAN THANH PHA CHE
    // ==========================================

    public static final String PREPARATION_COMPLETED_DEAD_LETTER_QUEUE =
            "inventory.preparation.completed.dlq";

    public static final String PREPARATION_COMPLETED_DEAD_LETTER_ROUTING_KEY =
            "preparation.completed.rejected";

    @Bean
    public Queue preparationCompletedDeadLetterQueue() {
        return new Queue(PREPARATION_COMPLETED_DEAD_LETTER_QUEUE, true);
    }

    @Bean
    public Binding preparationCompletedDeadLetterBinding(
            @Qualifier("preparationCompletedDeadLetterQueue") Queue deadLetterQueue,
            @Qualifier("deadLetterExchange") DirectExchange deadLetterExchange) {

        return BindingBuilder.bind(deadLetterQueue)
                .to(deadLetterExchange)
                .with(PREPARATION_COMPLETED_DEAD_LETTER_ROUTING_KEY);
    }

    // ==========================================
    // 7. DEAD LETTER QUEUE CHO HUY DON HANG
    // ==========================================

    public static final String ORDER_CANCELLED_DEAD_LETTER_QUEUE =
            "inventory.order.cancelled.dlq";

    public static final String ORDER_CANCELLED_DEAD_LETTER_ROUTING_KEY =
            "order.cancelled.rejected";

    @Bean
    public Queue orderCancelledDeadLetterQueue() {
        return new Queue(ORDER_CANCELLED_DEAD_LETTER_QUEUE, true);
    }

    @Bean
    public Binding orderCancelledDeadLetterBinding(
            @Qualifier("orderCancelledDeadLetterQueue") Queue deadLetterQueue,
            @Qualifier("deadLetterExchange") DirectExchange deadLetterExchange) {

        return BindingBuilder.bind(deadLetterQueue)
                .to(deadLetterExchange)
                .with(ORDER_CANCELLED_DEAD_LETTER_ROUTING_KEY);
    }

    // ==========================================
    // 8. CHUYEN DOI JSON VA JAVA OBJECT
    // ==========================================

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
