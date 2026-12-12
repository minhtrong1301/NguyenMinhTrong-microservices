
package com.example.orderservice.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_NAME = "email.queue";

    // Khai báo Queue nhận Message
    @Bean
    public Queue emailQueue() {
        return new Queue(QUEUE_NAME, true);
    }

    // Chuyển đổi Java Object thành JSON và ngược lại
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
