
package com.example.orderservice.messaging;

import com.example.orderservice.config.RabbitMQConfig;
import com.example.orderservice.dto.EmailMessage;
import com.example.orderservice.service.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    private final EmailService emailService;

    public EmailConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    // Nhận EmailMessage từ RabbitMQ
    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void receiveMessage(EmailMessage message) throws InterruptedException {

        System.out.println("Consumer - Nhận EmailMessage");
        System.out.println("Người nhận: " + message.recipient());
        System.out.println("Tiêu đề: " + message.subject());
        System.out.println("Nội dung: " + message.content());

        System.out.println("Consumer Thread: " + Thread.currentThread().getName());

        // Mô phỏng xử lý gửi Email
        emailService.sendEmail();
    }
}
