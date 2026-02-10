package com.fitbalance.develop.Models;

import org.springframework.data.mongodb.core.mapping.Field;

public class FoodEntry {

    @Field("food_id")
    private String foodId;

    private String FoodName;

    private Double grams;
    
    // Getters and Setters
    public String getFoodId() { 
        return foodId;
    }
    
    public void setFoodId(String foodId) { 
        this.foodId = foodId; 
    }
    
    public String getFoodName() { 
        return FoodName; 
    }
    
    public void setFoodName(String FoodName) { 
        this.FoodName = FoodName; 
    }

    public Double getGrams() { 
        return grams; 
    }
    
    public void setGrams(Double grams) { 
        this.grams = grams; 
    }
}
