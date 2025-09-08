package com.microservice2.Listner.entity;


import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "details")
public class Details {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String customerId;

    private String userId; // unique

    private String contactNumber;

    private String email;
    private String queueMethod;

    @Version
    private Long version;

}
