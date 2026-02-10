package com.fitbalance.develop.Models;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "PatientMeals")
public class PatientMeal {

    @Id
    private String id;
    
    @DBRef
    @Field("patient_id")
    private User patient;
    
    private String name;
    
    private List<Ingredient> ingredients;
    
    private Nutrients nutrients;
    
    private String instructions;
    
    @Field("created_at")
    private LocalDateTime createdAt;
    
    @Field("updated_at")
    private LocalDateTime updatedAt;
    
    public static class Ingredient {
        @Field("food_id")
        private String foodId;
        
        @Field("amount_g")
        private Double amountG;
        
        public String getFoodId() { return foodId; }
        public void setFoodId(String foodId) { this.foodId = foodId; }
        
        public Double getAmountG() { return amountG; }
        public void setAmountG(Double amountG) { this.amountG = amountG; }
    }
    
    public static class Nutrients {
        @Field("energy_kcal")
        private Double energyKcal;
        
        @Field("protein_g")
        private Double proteinG;
        
        @Field("carbohydrates_g")
        private Double carbohydratesG;
        
        @Field("fat_g")
        private Double fatG;
        
        @Field("fiber_g")
        private Double fiberG;
        
        @Field("sugar_g")
        private Double sugarG;
        
        public Double getEnergyKcal() { return energyKcal; }
        public void setEnergyKcal(Double energyKcal) { this.energyKcal = energyKcal; }
        
        public Double getProteinG() { return proteinG; }
        public void setProteinG(Double proteinG) { this.proteinG = proteinG; }
        
        public Double getCarbohydratesG() { return carbohydratesG; }
        public void setCarbohydratesG(Double carbohydratesG) { this.carbohydratesG = carbohydratesG; }
        
        public Double getFatG() { return fatG; }
        public void setFatG(Double fatG) { this.fatG = fatG; }
        
        public Double getFiberG() { return fiberG; }
        public void setFiberG(Double fiberG) { this.fiberG = fiberG; }
        
        public Double getSugarG() { return sugarG; }
        public void setSugarG(Double sugarG) { this.sugarG = sugarG; }
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<Ingredient> getIngredients() { return ingredients; }
    public void setIngredients(List<Ingredient> ingredients) { this.ingredients = ingredients; }
    
    public Nutrients getNutrients() { return nutrients; }
    public void setNutrients(Nutrients nutrients) { this.nutrients = nutrients; }
    
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}