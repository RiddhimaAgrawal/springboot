package com.project.quizapp.Controller;


import com.project.quizapp.messaging.DetailsProducer;
import com.project.quizapp.model.Details;
import com.project.quizapp.service.DetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("details")
public class DetailsController {
    @Autowired
    DetailService detailService;

    @GetMapping("/allDetails")
    public ResponseEntity<List<Details>> getAllDetail() {
        return (detailService.getAllDetails());

    }

    @GetMapping("customerId/{customerId}")
    public ResponseEntity<List<Details>>  getDetailsByCustomerId(@PathVariable String customerId) {
        return detailService.getDetailsByCustomerId(customerId);

    }

    @PostMapping("add")
    public ResponseEntity<String> addDetail(@RequestBody Details details) {
        return detailService.addDetails(details);

    }
    @DeleteMapping("delete")
    public ResponseEntity<String> deleteDetail(@RequestBody Details details) {
        return detailService.deleteDetail(details);
    }
    @PutMapping("update")
    public ResponseEntity<String> updateDetail(@RequestBody Details details) {
        return detailService.updateDetail(details);
    }
}
