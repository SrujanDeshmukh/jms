package com.example.jms.controller;

import com.example.jms.model.Order;
import com.example.jms.producer.OrderProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping
    public String placeOrder(@RequestBody Order order) {
        orderProducer.sendOrder(order);
        return "Order sent to JMS Queue";
    }

    // 👇 ADD THIS
    @GetMapping
    public String test() {
        return "Orders service is running 🚀";
    }
}
