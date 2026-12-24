package com.example.messaging;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderEvents {
    static final String TOPIC = "orders";
    final BlockingQueue<OrderEvent> received = new LinkedBlockingQueue<>();
    private final KafkaTemplate<String, OrderEvent> template;

    OrderEvents(KafkaTemplate<String, OrderEvent> template) {
        this.template = template;
    }

    public void publish(OrderEvent event) {
        template.send(TOPIC, String.valueOf(event.id()), event);
    }

    @KafkaListener(topics = TOPIC, groupId = "orders-test")
    void on(OrderEvent event) {
        received.add(event);
    }
}
