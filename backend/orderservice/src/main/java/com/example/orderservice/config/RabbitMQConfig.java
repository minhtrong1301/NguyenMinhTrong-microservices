
package com.example.orderservice.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Tên hàng đợi nhận Message yêu cầu gửi Email
    public static final String QUEUE_NAME = "email.queue";

    // Khai báo Queue có chế độ durable
    @Bean
    public Queue emailQueue() {
        return new Queue(QUEUE_NAME, true);
    }
}
