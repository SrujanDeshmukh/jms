package com.example.jms.producer;

import com.example.jms.model.Order;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderProducer {

    private final JmsTemplate jmsTemplate;

    public OrderProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendOrder(Order order) {
        jmsTemplate.convertAndSend("order.queue", order);
        
        System.out.println("Order sent: " + order.getOrderId());
    }
}
