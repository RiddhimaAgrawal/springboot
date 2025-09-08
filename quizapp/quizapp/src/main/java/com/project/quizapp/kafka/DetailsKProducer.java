package com.project.quizapp.kafka;

import com.project.quizapp.model.Details;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class DetailsKProducer {

    private final KafkaTemplate<String, Details> kafkaTemplate;

    public DetailsKProducer( KafkaTemplate<String, Details> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public String sendDetails(Details details){
        kafkaTemplate.send("my-topic", details);
        return "Details sent: "+ details.toString();
    }
}
