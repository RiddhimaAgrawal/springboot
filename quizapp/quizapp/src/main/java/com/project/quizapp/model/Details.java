package com.project.quizapp.model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.aerospike.mapping.Document;

import java.io.Serializable;
@Data
//@Document
@Entity
@Table(name="details")
public class Details implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String customerId;
    private String userId;
    private String contactNumber;
    private String email;
    private String queueMethod;
    @Version
    private Long version;


}
