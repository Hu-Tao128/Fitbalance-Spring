package com.fitbalance.develop.Models;

import org.springframework.data.mongodb.core.mapping.Field;

public class FoodEntry {

    @Field("food_id")
    private String foodId;

    private Double grams;
}
