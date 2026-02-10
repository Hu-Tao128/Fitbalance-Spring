package com.fitbalance.develop.Models;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "DailyMealLogs")
public class DailyMealLog {

    @Id
    private String id;
    
    @DBRef
    @Field("patient_id")
    private User patient;
    
    private LocalDateTime date;
    
    @Field("totalCalories")
    private Integer totalCalories;
    
    @Field("totalProtein")
    private Integer totalProtein;
    
    @Field("totalFat")
    private Integer totalFat;
    
    @Field("totalCarbs")
    private Integer totalCarbs;
    
    @Field("caloriesConsumed")
    private Integer caloriesConsumed;
    
    private List<DailyMeal> meals;
    
    private String notes;
    
    public static class DailyMeal {
        private String id;
        private String day;
        private String type;
        private String time;
        private List<MealFood> foods;
        private Boolean consumed;
        private String notes;
        
        public static class MealFood {
            @Field("food_id")
            private String foodId;
            
            private Double grams;
            
            private FoodNutrients nutrients;
            
            public static class FoodNutrients {
                private Double calories;
                private Double protein;
                private Double fat;
                private Double carbs;
                
                public Double getCalories() { return calories; }
                public void setCalories(Double calories) { this.calories = calories; }
                
                public Double getProtein() { return protein; }
                public void setProtein(Double protein) { this.protein = protein; }
                
                public Double getFat() { return fat; }
                public void setFat(Double fat) { this.fat = fat; }
                
                public Double getCarbs() { return carbs; }
                public void setCarbs(Double carbs) { this.carbs = carbs; }
            }
            
            public String getFoodId() { return foodId; }
            public void setFoodId(String foodId) { this.foodId = foodId; }
            
            public Double getGrams() { return grams; }
            public void setGrams(Double grams) { this.grams = grams; }
            
            public FoodNutrients getNutrients() { return nutrients; }
            public void setNutrients(FoodNutrients nutrients) { this.nutrients = nutrients; }
        }
        
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        
        public String getDay() { return day; }
        public void setDay(String day) { this.day = day; }
        
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        
        public String getTime() { return time; }
        public void setTime(String time) { this.time = time; }
        
        public List<MealFood> getFoods() { return foods; }
        public void setFoods(List<MealFood> foods) { this.foods = foods; }
        
        public Boolean getConsumed() { return consumed; }
        public void setConsumed(Boolean consumed) { this.consumed = consumed; }
        
        public String getNotes() { return notes; }
        public void setNotes(String notes) { this.notes = notes; }
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }
    
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
    
    public Integer getTotalCalories() { return totalCalories; }
    public void setTotalCalories(Integer totalCalories) { this.totalCalories = totalCalories; }
    
    public Integer getTotalProtein() { return totalProtein; }
    public void setTotalProtein(Integer totalProtein) { this.totalProtein = totalProtein; }
    
    public Integer getTotalFat() { return totalFat; }
    public void setTotalFat(Integer totalFat) { this.totalFat = totalFat; }
    
    public Integer getTotalCarbs() { return totalCarbs; }
    public void setTotalCarbs(Integer totalCarbs) { this.totalCarbs = totalCarbs; }
    
    public Integer getCaloriesConsumed() { return caloriesConsumed; }
    public void setCaloriesConsumed(Integer caloriesConsumed) { this.caloriesConsumed = caloriesConsumed; }
    
    public List<DailyMeal> getMeals() { return meals; }
    public void setMeals(List<DailyMeal> meals) { this.meals = meals; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}