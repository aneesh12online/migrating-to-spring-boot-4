package com.example.messaging;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;

@SpringBootTest(properties = "spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}")
@EmbeddedKafka(partitions = 1, topics = "orders")
class KafkaRoundTripTest {

    @Autowired OrderEvents events;

    @Test
    void eventSurvivesTheRoundTripAsJson() throws Exception {
        events.publish(new OrderEvent(7, "acme"));
        OrderEvent received = events.received.poll(15, TimeUnit.SECONDS);
        assertThat(received).isEqualTo(new OrderEvent(7, "acme"));
    }
}
