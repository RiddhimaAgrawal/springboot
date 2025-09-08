package com.microservice2.Listner.Repository;

import com.microservice2.Listner.entity.Details;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailsRepository extends JpaRepository<Details, Long> {
    void deleteByCustomerId(String customerId);

}

