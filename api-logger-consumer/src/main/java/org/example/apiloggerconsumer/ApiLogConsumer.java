package org.example.apiloggerconsumer;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ApiLogConsumer {
    @KafkaListener(topics = "springboot-api", groupId = "logger-group")
    public void listen(String message) {
        System.out.println("🔹 Received Kafka Message:");
        System.out.println(message);
    }
}
