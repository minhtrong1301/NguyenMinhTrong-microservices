
package com.example.orderservice.controller;

import com.example.orderservice.dto.EmailMessage;
import com.example.orderservice.messaging.EmailProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demo")
public class AsyncDemoController {

    private final EmailProducer emailProducer;

    public AsyncDemoController(EmailProducer emailProducer) {
        this.emailProducer = emailProducer;
    }

    // Nhận JSON từ Client và gửi DTO qua RabbitMQ
    @PostMapping("/order")
    public String createOrder(@RequestBody EmailMessage message)
            throws InterruptedException {

        System.out.println("Bat dau dat hang");
        System.out.println("Request Thread: " + Thread.currentThread().getName());

        Thread.sleep(1000);

        System.out.println("Luu don hanh thanh cong");

        emailProducer.sendMessage(message);

        System.out.println("Tra Response cho Client");

        return "Dat hang thanh cong";
    }
}
