package com.microservice2.Listner.messaging;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics= "my-topic", groupId = "my-new-group")
    public void listen(String details){
        System.out.println("Kafka consumer listening for details: " + details);
    }
}
