package com.project.quizapp.DAO;

import com.project.quizapp.model.Details;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetailDao extends JpaRepository<Details, Integer> {


    List<Details> findByCustomerId(String customerId);

}
