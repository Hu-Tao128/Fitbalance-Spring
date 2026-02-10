package com.fitbalance.develop.Controllers;

import com.fitbalance.develop.Models.Meal;
import com.fitbalance.develop.Models.FoodEntry;
import com.fitbalance.develop.Models.User;
import com.fitbalance.develop.Models.WeeklyPlan;
import com.fitbalance.develop.Repositories.WeeklyPlanRepository;
import com.fitbalance.develop.Repositories.FoodRepository;
import com.fitbalance.develop.Repositories.UserRepository;
import com.fitbalance.develop.Utils.DateTimeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/weeklyplan")
public class WeeklyPlanController {

    @Autowired
    private WeeklyPlanRepository weeklyPlanRepository;

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/latest/{patient_id}")
    public ResponseEntity<?> getLatestPlan(@PathVariable String patient_id) {
        try {
            WeeklyPlan latestPlan = weeklyPlanRepository.findFirstByUserIdOrderByWeekStartDesc(patient_id);
            
            if (latestPlan == null) {
                return ResponseEntity.status(200).body(new DefaultPlanResponse(
                    "No weekly plan found.",
                    2000, 150, 70, 250
                ));
            }
            
            return ResponseEntity.ok(latestPlan);
            
        } catch (Exception error) {
            return ResponseEntity.status(500).body("Error getting the latest weekly plan");
        }
    }

    @GetMapping("/daily/{patient_id}")
    public ResponseEntity<?> getDailyPlan(@PathVariable String patient_id) {
        try {
            // Validar que exista el paciente
            if (!userRepository.existsById(patient_id)) {
                return ResponseEntity.status(404).body("Plan no encontrado");
            }

            WeeklyPlan plan = weeklyPlanRepository.findFirstByUserIdOrderByWeekStartDesc(patient_id);
            
            if (plan == null) {
                return ResponseEntity.status(404).body("Plan no encontrado");
            }

            String todayWeekDay = DateTimeUtils.getCurrentWeekday();
            List<Meal> todayMeals = plan.getMeals().stream()
                    .filter(meal -> todayWeekDay.equals(meal.getDay()))
                    .collect(Collectors.toList());

            // Enriquecer comidas con nombres de alimentos
            List<Meal> enrichedMeals = todayMeals.stream()
                    .map(meal -> {
                        Meal enrichedMeal = new Meal();
                        enrichedMeal.setDay(meal.getDay());
                        enrichedMeal.setType(meal.getType());
                        enrichedMeal.setTime(meal.getTime());
                        
                        List<FoodEntry> enrichedFoods = meal.getFoods().stream()
                                .map(food -> {
                                    FoodEntry enrichedFood = new FoodEntry();
                                    enrichedFood.setFoodId(food.getFoodId());
                                    enrichedFood.setGrams(food.getGrams());
                                    
                                    // Buscar nombre del alimento
                                    foodRepository.findById(food.getFoodId()).ifPresent(foundFood -> {
                                        enrichedFood.setFoodName(foundFood.getName());
                                    });
                                    
                                    return enrichedFood;
                                })
                                .collect(Collectors.toList());
                        
                        enrichedMeal.setFoods(enrichedFoods);
                        return enrichedMeal;
                    })
                    .collect(Collectors.toList());

            return ResponseEntity.ok(new DailyPlanResponse(plan, enrichedMeals));
            
        } catch (Exception err) {
            return ResponseEntity.status(500).body("Error interno del servidor");
        }
    }

    @PostMapping("/add-weekly-meal")
    public ResponseEntity<?> addWeeklyMealToLog(@RequestBody AddWeeklyMealRequest request) {
        if (request.getPatient_id() == null || request.getMeal() == null) {
            return ResponseEntity.status(400).body("patient_id y meal son obligatorios.");
        }

        try {
            // Obtener rango de hoy en Tijuana
            var start = DateTimeUtils.todayStartInTijuana();
            var end = DateTimeUtils.todayEndInTijuana();

            // Buscar o crear el log de hoy
            // Aquí iría la lógica para DailyMealLog similar al código original
            
            return ResponseEntity.ok("Comida añadida al log diario");
            
        } catch (Exception err) {
            return ResponseEntity.status(500).body("Error al añadir la comida.");
        }
    }

    // DTOs
    public static class DefaultPlanResponse {
        private String message;
        private int dailyCalories;
        private int protein;
        private int fat;
        private int carbs;
        
        public DefaultPlanResponse(String message, int dailyCalories, int protein, int fat, int carbs) {
            this.message = message;
            this.dailyCalories = dailyCalories;
            this.protein = protein;
            this.fat = fat;
            this.carbs = carbs;
        }
        
        public String getMessage() { return message; }
        public int getDailyCalories() { return dailyCalories; }
        public int getProtein() { return protein; }
        public int getFat() { return fat; }
        public int getCarbs() { return carbs; }
    }

    public static class DailyPlanResponse {
        private WeeklyPlan plan;
        private List<Meal> meals;
        
        public DailyPlanResponse(WeeklyPlan plan, List<Meal> meals) {
            this.plan = plan;
            this.meals = meals;
        }
        
        public WeeklyPlan getPlan() { return plan; }
        public List<Meal> getMeals() { return meals; }
    }

    public static class AddWeeklyMealRequest {
        private String patient_id;
        private Meal meal;
        private Double weight;
        
        public String getPatient_id() { return patient_id; }
        public void setPatient_id(String patient_id) { this.patient_id = patient_id; }
        public Meal getMeal() { return meal; }
        public void setMeal(Meal meal) { this.meal = meal; }
        public Double getWeight() { return weight; }
        public void setWeight(Double weight) { this.weight = weight; }
    }
}