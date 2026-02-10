package com.fitbalance.develop.Models;

import java.util.List;

public class Meal {

    private String day;
    private String type;
    private String time;
    private List<FoodEntry> foods;
    
    // Getters and Setters
    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    public List<FoodEntry> getFoods() { return foods; }
    public void setFoods(List<FoodEntry> foods) { this.foods = foods; }
}
