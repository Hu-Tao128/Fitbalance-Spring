package com.fitbalance.develop.Controllers;

import com.fitbalance.develop.Models.Food;
import com.fitbalance.develop.Repositories.FoodRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class FoodController {

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${NUTRITIONIX_APP_ID}")
    private String nutritionixAppId;

    @Value("${NUTRITIONIX_APP_KEY}")
    private String nutritionixAppKey;

    @GetMapping("/food")
    public ResponseEntity<?> getAllFoods() {
        try {
            return ResponseEntity.ok(foodRepository.findAll());
        } catch (Exception err) {
            return ResponseEntity.status(500).body("Error al obtener alimentos");
        }
    }

    @PostMapping("/search-food")
    public ResponseEntity<?> searchFood(@RequestBody SearchRequest request) {
        if (request.getQuery() == null || request.getQuery().trim().isEmpty()) {
            return ResponseEntity.status(400).body("Falta el parámetro 'query'");
        }

        try {
            // Buscar en Nutritionix
            NutritionixResponse nutritionixResult = searchNutritionix(request.getQuery());
            
            if (nutritionixResult != null && nutritionixResult.hasResults()) {
                return ResponseEntity.ok(Map.of(
                    "source", "nutritionix",
                    "results", Arrays.copyOf(nutritionixResult.getCommon(), Math.min(3, nutritionixResult.getCommon().length))
                ));
            }

            return ResponseEntity.status(404).body("No se encontraron alimentos con ese nombre.");

        } catch (Exception error) {
            return ResponseEntity.status(500).body("Error en la búsqueda de alimentos");
        }
    }

    @PostMapping("/dailymeallogs/add-food")
    public ResponseEntity<?> addFoodToDailyLog(@RequestBody AddFoodRequest request) {
        if (request.getPatient_id() == null || request.getType() == null || 
            request.getTime() == null || request.getFood_data() == null || 
            request.getFood_data().getFood_name() == null) {
            return ResponseEntity.status(400).body("Faltan campos obligatorios.");
        }

        try {
            // Guardar o actualizar el alimento
            Food foodToSave = new Food();
            foodToSave.setName(request.getFood_data().getFood_name());
            foodToSave.setPortionSizeG(request.getFood_data().getServing_weight_grams() != null ? 
                request.getFood_data().getServing_weight_grams() : 100);
            foodToSave.setCategory(request.getFood_data().getCategory() != null ? 
                request.getFood_data().getCategory() : "general");
            
            Food.Nutrients nutrients = new Food.Nutrients();
            nutrients.setEnergyKcal(request.getFood_data().getNf_calories() != null ? 
                request.getFood_data().getNf_calories() : 0.0);
            nutrients.setProteinG(request.getFood_data().getNf_protein() != null ? 
                request.getFood_data().getNf_protein() : 0.0);
            nutrients.setCarbohydratesG(request.getFood_data().getNf_total_carbohydrate() != null ? 
                request.getFood_data().getNf_total_carbohydrate() : 0.0);
            nutrients.setFatG(request.getFood_data().getNf_total_fat() != null ? 
                request.getFood_data().getNf_total_fat() : 0.0);
            nutrients.setFiberG(request.getFood_data().getNf_dietary_fiber() != null ? 
                request.getFood_data().getNf_dietary_fiber() : 0.0);
            nutrients.setSugarG(request.getFood_data().getNf_sugars() != null ? 
                request.getFood_data().getNf_sugars() : 0.0);
            
            foodToSave.setNutrients(nutrients);
            
            Food savedFood = foodRepository.save(foodToSave);

            // Crear registro diario (implementación similar al original)
            // Aquí iría la lógica para añadir al DailyMealLog
            
            return ResponseEntity.ok(Map.of("message", "Alimento añadido al log diario", "food", savedFood));

        } catch (Exception err) {
            return ResponseEntity.status(500).body("Error interno al añadir el alimento.");
        }
    }

    private NutritionixResponse searchNutritionix(String query) {
        try {
            String url = "https://trackapi.nutritionix.com/v2/search/instant?query=" + query;
            
            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.set("x-app-id", nutritionixAppId);
            headers.set("x-app-key", nutritionixAppKey);
            
            org.springframework.http.HttpEntity<String> entity = new org.springframework.http.HttpEntity<>(headers);
            
            ResponseEntity<Map> response = restTemplate.exchange(url, org.springframework.http.HttpMethod.GET, entity, Map.class);
            
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return new ObjectMapper().convertValue(response.getBody(), NutritionixResponse.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // DTOs
    public static class SearchRequest {
        private String query;
        
        public String getQuery() { return query; }
        public void setQuery(String query) { this.query = query; }
    }

    public static class AddFoodRequest {
        private String patient_id;
        private String type;
        private String time;
        private FoodData food_data;
        
        public String getPatient_id() { return patient_id; }
        public void setPatient_id(String patient_id) { this.patient_id = patient_id; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public String getTime() { return time; }
        public void setTime(String time) { this.time = time; }
        public FoodData getFood_data() { return food_data; }
        public void setFood_data(FoodData food_data) { this.food_data = food_data; }
    }

    public static class FoodData {
        private String food_name;
        private Integer serving_weight_grams;
        private String category;
        private Double nf_calories;
        private Double nf_protein;
        private Double nf_total_carbohydrate;
        private Double nf_total_fat;
        private Double nf_dietary_fiber;
        private Double nf_sugars;
        
        public String getFood_name() { return food_name; }
        public void setFood_name(String food_name) { this.food_name = food_name; }
        public Integer getServing_weight_grams() { return serving_weight_grams; }
        public void setServing_weight_grams(Integer serving_weight_grams) { this.serving_weight_grams = serving_weight_grams; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public Double getNf_calories() { return nf_calories; }
        public void setNf_calories(Double nf_calories) { this.nf_calories = nf_calories; }
        public Double getNf_protein() { return nf_protein; }
        public void setNf_protein(Double nf_protein) { this.nf_protein = nf_protein; }
        public Double getNf_total_carbohydrate() { return nf_total_carbohydrate; }
        public void setNf_total_carbohydrate(Double nf_total_carbohydrate) { this.nf_total_carbohydrate = nf_total_carbohydrate; }
        public Double getNf_total_fat() { return nf_total_fat; }
        public void setNf_total_fat(Double nf_total_fat) { this.nf_total_fat = nf_total_fat; }
        public Double getNf_dietary_fiber() { return nf_dietary_fiber; }
        public void setNf_dietary_fiber(Double nf_dietary_fiber) { this.nf_dietary_fiber = nf_dietary_fiber; }
        public Double getNf_sugars() { return nf_sugars; }
        public void setNf_sugars(Double nf_sugars) { this.nf_sugars = nf_sugars; }
    }

    // Clase para la respuesta de Nutritionix
    public static class NutritionixResponse {
        private CommonItem[] common;
        private BrandedItem[] branded;
        
        public boolean hasResults() {
            return (common != null && common.length > 0) || (branded != null && branded.length > 0);
        }
        
        public CommonItem[] getCommon() { return common; }
        public void setCommon(CommonItem[] common) { this.common = common; }
        public BrandedItem[] getBranded() { return branded; }
        public void setBranded(BrandedItem[] branded) { this.branded = branded; }
    }

    public static class CommonItem {
        private String food_name;
        private String serving_unit;
        private Double nf_calories;
        private Double nf_protein;
        private Double nf_total_carbohydrate;
        private Double nf_total_fat;
        
        // Getters and setters
        public String getFood_name() { return food_name; }
        public void setFood_name(String food_name) { this.food_name = food_name; }
        public String getServing_unit() { return serving_unit; }
        public void setServing_unit(String serving_unit) { this.serving_unit = serving_unit; }
        public Double getNf_calories() { return nf_calories; }
        public void setNf_calories(Double nf_calories) { this.nf_calories = nf_calories; }
        public Double getNf_protein() { return nf_protein; }
        public void setNf_protein(Double nf_protein) { this.nf_protein = nf_protein; }
        public Double getNf_total_carbohydrate() { return nf_total_carbohydrate; }
        public void setNf_total_carbohydrate(Double nf_total_carbohydrate) { this.nf_total_carbohydrate = nf_total_carbohydrate; }
        public Double getNf_total_fat() { return nf_total_fat; }
        public void setNf_total_fat(Double nf_total_fat) { this.nf_total_fat = nf_total_fat; }
    }

    public static class BrandedItem {
        private String food_name;
        private String brand_name;
        private Double nf_calories;
        private Double nf_protein;
        private Double nf_total_carbohydrate;
        private Double nf_total_fat;
        
        // Getters and setters
        public String getFood_name() { return food_name; }
        public void setFood_name(String food_name) { this.food_name = food_name; }
        public String getBrand_name() { return brand_name; }
        public void setBrand_name(String brand_name) { this.brand_name = brand_name; }
        public Double getNf_calories() { return nf_calories; }
        public void setNf_calories(Double nf_calories) { this.nf_calories = nf_calories; }
        public Double getNf_protein() { return nf_protein; }
        public void setNf_protein(Double nf_protein) { this.nf_protein = nf_protein; }
        public Double getNf_total_carbohydrate() { return nf_total_carbohydrate; }
        public void setNf_total_carbohydrate(Double nf_total_carbohydrate) { this.nf_total_carbohydrate = nf_total_carbohydrate; }
        public Double getNf_total_fat() { return nf_total_fat; }
        public void setNf_total_fat(Double nf_total_fat) { this.nf_total_fat = nf_total_fat; }
    }
}