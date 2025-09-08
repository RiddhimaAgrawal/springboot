package com.project.quizapp.messaging;

import com.project.quizapp.model.Details;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class DetailsProducer {

    private final RabbitTemplate rabbitTemplate;

    public DetailsProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendDetails(Details details) {
        rabbitTemplate.convertAndSend("detailsQueue", details);
        System.out.println("Message sent to RabbitMQ: " + details);
    }
}
