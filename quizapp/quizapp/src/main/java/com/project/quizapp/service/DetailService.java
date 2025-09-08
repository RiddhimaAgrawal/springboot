package com.project.quizapp.service;

//import com.project.quizapp.DAO.AeroRepo;
import com.project.quizapp.DAO.DetailDao;
import com.project.quizapp.kafka.DetailsKProducer;
//import com.project.quizapp.messaging.AeroConfig;
import com.project.quizapp.messaging.DetailsProducer;
import com.project.quizapp.model.Details;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class DetailService {
    @Autowired
    DetailDao detailDao;

    @Autowired
    private DetailsProducer detailsProducer;

    @Autowired
    private DetailsKProducer detailsKProducer;

    //@Autowired
    //private AeroRepo aeroRepo;

    public ResponseEntity<List<Details>> getAllDetails() {
        try {
            return new ResponseEntity<>(detailDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Details>> getDetailsByCustomerId(String customerId) {
        try {
            return new ResponseEntity<>(detailDao.findByCustomerId(customerId), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addDetails(Details details) {
        try {
            if (Objects.equals(details.getQueueMethod(), "RabbitMQ")) {
                detailsProducer.sendDetails(details);
            } else if(Objects.equals(details.getQueueMethod(), "Kafka")) {
                detailsKProducer.sendDetails(details);
            }

            return new ResponseEntity<>("Message sent successfully", HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<String>("Not possible", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> deleteDetail(Details details) {
        try {
            if (Objects.equals(details.getQueueMethod(), "RabbitMQ")) {
                detailsProducer.sendDetails(details);
            }

            detailDao.delete(details);
            return new ResponseEntity<>("Detail deleted successfully", HttpStatus.ACCEPTED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Delete failed", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> updateDetail(Details details) {
        detailDao.save(details);
        return new ResponseEntity<>("Detail updated successfully", HttpStatus.OK);
    }
}