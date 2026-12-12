package com.example.orderservice.dto;

// DTO chứa thông tin Email Message gửi qua RabbitMQ
public record EmailMessage(
        String recipient,
        String subject,
        String content
) {
}
