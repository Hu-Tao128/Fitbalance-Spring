package com.fitbalance.develop.Repositories;

import com.fitbalance.develop.Models.Nutritionist;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NutritionistRepository extends MongoRepository<Nutritionist, String> {
    Optional<Nutritionist> findByEmail(String email);
    boolean existsByEmail(String email);
}