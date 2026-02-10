package com.fitbalance.develop.Repositories;

import com.fitbalance.develop.Models.Food;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodRepository extends MongoRepository<Food, String> {
    Food findByNameAndPortionSizeG(String name, Integer portionSizeG);
}