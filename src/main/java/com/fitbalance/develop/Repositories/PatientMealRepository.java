package com.fitbalance.develop.Repositories;

import com.fitbalance.develop.Models.PatientMeal;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientMealRepository extends MongoRepository<PatientMeal, String> {
    List<PatientMeal> findByPatientId(String patientId);
}