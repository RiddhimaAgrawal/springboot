package com.microservice2.Listner.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microservice2.Listner.Repository.DetailsRepository;
import com.microservice2.Listner.Service.DetailsService;
import com.microservice2.Listner.entity.Details;
import org.hibernate.annotations.Comment;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DetailsConsumer {
    private final DetailsService detailsService;

    @Autowired
    private DetailsRepository detailsRepository;

    public DetailsConsumer(DetailsService detailsService) {
        this.detailsService = detailsService;
    }
    @RabbitListener(queues = "detailsQueue")
    public void consumeMessage(String details) throws JsonProcessingException {
        System.out.println("Received details: " + details);
        Details detailsObj = new ObjectMapper().readValue(details, Details.class);
        System.out.println("Received details:1 " + detailsObj);
        detailsObj.setId(null);
        //detailsRepository.save(detailsObj);
        detailsService.saveDetails(detailsObj);
        System.out.println("Saved Details"+details);
    }
    public void deleteMessage(String detailId) {
        detailsService.deleteDetails(detailId);
    }
}
