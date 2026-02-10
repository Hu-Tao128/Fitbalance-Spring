package com.fitbalance.develop.Models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "Food")
public class Food {

    @Id
    private String id;
    
    private String name;
    
    @Field("portion_size_g")
    private Integer portionSizeG;
    
    private String category;
    
    private Nutrients nutrients;
    
    @Field("percent_RI")
    private Object percentRI;
    
    public static class Nutrients {
        @Field("energy_kj")
        private Double energyKj;
        
        @Field("energy_kcal")
        private Double energyKcal;
        
        @Field("fat_g")
        private Double fatG;
        
        @Field("saturated_fat_g")
        private Double saturatedFatG;
        
        @Field("monounsaturated_fat_g")
        private Double monounsaturatedFatG;
        
        @Field("polyunsaturated_fat_g")
        private Double polyunsaturatedFatG;
        
        @Field("carbohydrates_g")
        private Double carbohydratesG;
        
        @Field("sugar_g")
        private Double sugarG;
        
        @Field("fiber_g")
        private Double fiberG;
        
        @Field("protein_g")
        private Double proteinG;
        
        @Field("salt_g")
        private Double saltG;
        
        @Field("cholesterol_mg")
        private Double cholesterolMg;
        
        @Field("potassium_mg")
        private Double potassiumMg;
        
        // Getters and Setters
        public Double getEnergyKj() { return energyKj; }
        public void setEnergyKj(Double energyKj) { this.energyKj = energyKj; }
        
        public Double getEnergyKcal() { return energyKcal; }
        public void setEnergyKcal(Double energyKcal) { this.energyKcal = energyKcal; }
        
        public Double getFatG() { return fatG; }
        public void setFatG(Double fatG) { this.fatG = fatG; }
        
        public Double getSaturatedFatG() { return saturatedFatG; }
        public void setSaturatedFatG(Double saturatedFatG) { this.saturatedFatG = saturatedFatG; }
        
        public Double getMonounsaturatedFatG() { return monounsaturatedFatG; }
        public void setMonounsaturatedFatG(Double monounsaturatedFatG) { this.monounsaturatedFatG = monounsaturatedFatG; }
        
        public Double getPolyunsaturatedFatG() { return polyunsaturatedFatG; }
        public void setPolyunsaturatedFatG(Double polyunsaturatedFatG) { this.polyunsaturatedFatG = polyunsaturatedFatG; }
        
        public Double getCarbohydratesG() { return carbohydratesG; }
        public void setCarbohydratesG(Double carbohydratesG) { this.carbohydratesG = carbohydratesG; }
        
        public Double getSugarG() { return sugarG; }
        public void setSugarG(Double sugarG) { this.sugarG = sugarG; }
        
        public Double getFiberG() { return fiberG; }
        public void setFiberG(Double fiberG) { this.fiberG = fiberG; }
        
        public Double getProteinG() { return proteinG; }
        public void setProteinG(Double proteinG) { this.proteinG = proteinG; }
        
        public Double getSaltG() { return saltG; }
        public void setSaltG(Double saltG) { this.saltG = saltG; }
        
        public Double getCholesterolMg() { return cholesterolMg; }
        public void setCholesterolMg(Double cholesterolMg) { this.cholesterolMg = cholesterolMg; }
        
        public Double getPotassiumMg() { return potassiumMg; }
        public void setPotassiumMg(Double potassiumMg) { this.potassiumMg = potassiumMg; }
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Integer getPortionSizeG() { return portionSizeG; }
    public void setPortionSizeG(Integer portionSizeG) { this.portionSizeG = portionSizeG; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public Nutrients getNutrients() { return nutrients; }
    public void setNutrients(Nutrients nutrients) { this.nutrients = nutrients; }
    
    public Object getPercentRI() { return percentRI; }
    public void setPercentRI(Object percentRI) { this.percentRI = percentRI; }
}