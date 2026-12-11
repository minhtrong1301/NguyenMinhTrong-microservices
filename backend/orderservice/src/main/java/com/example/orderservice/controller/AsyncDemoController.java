
package com.example.orderservice.controller;

import com.example.orderservice.messaging.EmailProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demo")
public class AsyncDemoController {

    private final EmailProducer emailProducer;

    // Tiêm EmailProducer thông qua Constructor
    public AsyncDemoController(EmailProducer emailProducer) {
        this.emailProducer = emailProducer;
    }

    // API mô phỏng quy trình đặt hàng và gửi Message
    @PostMapping("/order")
    public String createOrder() throws InterruptedException {

        System.out.println("Bắt đầu đặt hàng");

        // Hiển thị Thread đang xử lý Request
        System.out.println(
            "Request Thread: " + Thread.currentThread().getName()
        );

        // Mô phỏng xử lý đơn hàng trong 1 giây
        Thread.sleep(1000);

        System.out.println("Lưu đơn hàng thành công");

        // Gửi Message yêu cầu gửi Email vào RabbitMQ
        emailProducer.sendMessage("Gửi Email xác nhận đơn hàng");

        System.out.println("Trả Response cho Client");

        return "Đặt hàng thành công";
    }
}
