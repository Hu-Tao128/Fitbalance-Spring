package com.fitbalance.develop.Controllers;

import com.fitbalance.develop.Models.DailyMealLog;
import com.fitbalance.develop.Models.User;
import com.fitbalance.develop.Repositories.DailyMealLogRepository;
import com.fitbalance.develop.Repositories.UserRepository;
import com.fitbalance.develop.Repositories.FoodRepository;
import com.fitbalance.develop.Utils.DateTimeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/daily-meal-logs")
public class DailyMealLogController {

    @Autowired
    private DailyMealLogRepository dailyMealLogRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FoodRepository foodRepository;

    @GetMapping("/daily-nutrition")
    public ResponseEntity<?> getDailyNutrition(@RequestParam String patient_id, @RequestParam String date) {
        if (patient_id == null || date == null) {
            return ResponseEntity.status(400).body("Missing patient_id or date");
        }

        try {
            LocalDateTime inputDate = LocalDateTime.parse(date);
            LocalDateTime startOfDay = DateTimeUtils.atStartOfDayInTijuana(inputDate.toLocalDate());
            LocalDateTime endOfDay = DateTimeUtils.atEndOfDayInTijuana(inputDate.toLocalDate());

            Optional<DailyMealLog> logOptional = dailyMealLogRepository.findByPatient_IdAndDateBetween(patient_id, startOfDay, endOfDay);
            
            DailyMealLog log;
            if (logOptional.isPresent()) {
                log = logOptional.get();
            } else {
                // Crear nuevo documento
                User patient = userRepository.findById(patient_id).orElse(null);
                if (patient == null) {
                    return ResponseEntity.status(400).body("Patient not found");
                }
                
                log = new DailyMealLog();
                log.setPatient(patient);
                log.setDate(startOfDay);
                log.setMeals(List.of());
                log.setTotalCalories(0);
                log.setTotalProtein(0);
                log.setTotalFat(0);
                log.setTotalCarbs(0);
                log.setCaloriesConsumed(0);
                
                log = dailyMealLogRepository.save(log);
            }

            return ResponseEntity.ok(new DailyNutritionResponse(log.getDate(), 
                    new Totals(log.getTotalCalories() != null ? log.getTotalCalories() : 0,
                            log.getTotalProtein() != null ? log.getTotalProtein() : 0,
                            log.getTotalFat() != null ? log.getTotalFat() : 0,
                            log.getTotalCarbs() != null ? log.getTotalCarbs() : 0),
                    log.getMeals()));
                    
        } catch (Exception error) {
            return ResponseEntity.status(500).body("Internal server error");
        }
    }

    @GetMapping("/today/{patient_id}")
    public ResponseEntity<?> getTodayLog(@PathVariable String patient_id) {
        try {
            LocalDateTime start = DateTimeUtils.todayStartInTijuana();
            LocalDateTime end = DateTimeUtils.todayEndInTijuana();

            Optional<DailyMealLog> logOptional = dailyMealLogRepository.findByPatient_IdAndDateBetween(patient_id, start, end);
            
            DailyMealLog log;
            if (logOptional.isPresent()) {
                log = logOptional.get();
            } else {
                User patient = userRepository.findById(patient_id).orElse(null);
                if (patient == null) {
                    return ResponseEntity.status(400).body("Patient not found");
                }
                
                log = new DailyMealLog();
                log.setPatient(patient);
                log.setDate(start);
                log.setMeals(List.of());
                log.setTotalCalories(0);
                log.setTotalProtein(0);
                log.setTotalFat(0);
                log.setTotalCarbs(0);
                log.setCaloriesConsumed(0);
                
                log = dailyMealLogRepository.save(log);
            }

            return ResponseEntity.ok(new TodayLogResponse(log.getDate(),
                    new Totals(log.getTotalCalories() != null ? log.getTotalCalories() : 0,
                            log.getTotalProtein() != null ? log.getTotalProtein() : 0,
                            log.getTotalFat() != null ? log.getTotalFat() : 0,
                            log.getTotalCarbs() != null ? log.getTotalCarbs() : 0),
                    log.getMeals(),
                    log.getNotes()));
                    
        } catch (Exception error) {
            return ResponseEntity.status(500).body("Error al obtener/crear registro diario");
        }
    }

    @GetMapping("/all/{patient_id}")
    public ResponseEntity<?> getAllLogs(@PathVariable String patient_id) {
        try {
            List<DailyMealLog> logs = dailyMealLogRepository.findByPatient_IdOrderByDateDesc(patient_id);
            
            return ResponseEntity.ok(logs.stream()
                    .map(log -> new LogResponse(DateTimeUtils.formatIsoDate(log.getDate()),
                            new Totals(log.getTotalCalories() != null ? log.getTotalCalories() : 0,
                                    log.getTotalProtein() != null ? log.getTotalProtein() : 0,
                                    log.getTotalFat() != null ? log.getTotalFat() : 0,
                                    log.getTotalCarbs() != null ? log.getTotalCarbs() : 0),
                            log.getMeals(),
                            log.getNotes()))
                    .toList());
                    
        } catch (Exception error) {
            return ResponseEntity.status(500).body("Error al obtener los registros de comidas");
        }
    }

    @GetMapping("/by-date")
    public ResponseEntity<?> getLogByDate(@RequestParam String patient_id, @RequestParam String date) {
        if (patient_id == null || date == null) {
            return ResponseEntity.status(400).body("patient_id and date are required");
        }

        try {
            LocalDateTime dt = LocalDateTime.parse(date);
            LocalDateTime startOfDay = DateTimeUtils.atStartOfDayInTijuana(dt.toLocalDate());
            LocalDateTime endOfDay = DateTimeUtils.atEndOfDayInTijuana(dt.toLocalDate());

            Optional<DailyMealLog> logOptional = dailyMealLogRepository.findByPatient_IdAndDateBetween(patient_id, startOfDay, endOfDay);
            
            if (!logOptional.isPresent()) {
                return ResponseEntity.ok(new ByDateResponse(null, startOfDay, List.of(), 
                        new Totals(0, 0, 0, 0)));
            }

            DailyMealLog log = logOptional.get();
            return ResponseEntity.ok(new ByDateResponse(log.getId(), log.getDate(), log.getMeals(),
                    new Totals(log.getTotalCalories() != null ? log.getTotalCalories() : 0,
                                    log.getTotalProtein() != null ? log.getTotalProtein() : 0,
                                    log.getTotalFat() != null ? log.getTotalFat() : 0,
                                    log.getTotalCarbs() != null ? log.getTotalCarbs() : 0)));
                    
        } catch (Exception error) {
            return ResponseEntity.status(500).body("Server error fetching daily log");
        }
    }

    @DeleteMapping("/{logId}/meals/{mealId}")
    public ResponseEntity<?> deleteMeal(@PathVariable String logId, @PathVariable String mealId) {
        try {
            Optional<DailyMealLog> logOptional = dailyMealLogRepository.findById(logId);
            
            if (!logOptional.isPresent()) {
                return ResponseEntity.status(404).body("Daily log not found");
            }

            DailyMealLog log = logOptional.get();
            
            // Eliminar la comida del arreglo
            List<DailyMealLog.DailyMeal> updatedMeals = log.getMeals().stream()
                    .filter(meal -> !mealId.equals(meal.getId()))
                    .toList();
            
            log.setMeals(updatedMeals);
            
            // Recalcular totales
            calculateDailyTotals(log);
            
            dailyMealLogRepository.save(log);
            
            return ResponseEntity.ok("Meal deleted successfully.");
            
        } catch (Exception error) {
            return ResponseEntity.status(500).body("Server error deleting meal");
        }
    }

    // DTOs
    public static class DailyNutritionResponse {
        private LocalDateTime date;
        private Totals consumed;
        private List<DailyMealLog.DailyMeal> meals;
        
        public DailyNutritionResponse(LocalDateTime date, Totals consumed, List<DailyMealLog.DailyMeal> meals) {
            this.date = date;
            this.consumed = consumed;
            this.meals = meals;
        }
        
        public LocalDateTime getDate() { return date; }
        public Totals getConsumed() { return consumed; }
        public List<DailyMealLog.DailyMeal> getMeals() { return meals; }
    }

    public static class TodayLogResponse {
        private LocalDateTime date;
        private Totals totals;
        private List<DailyMealLog.DailyMeal> meals;
        private String notes;
        
        public TodayLogResponse(LocalDateTime date, Totals totals, List<DailyMealLog.DailyMeal> meals, String notes) {
            this.date = date;
            this.totals = totals;
            this.meals = meals;
            this.notes = notes;
        }
        
        public LocalDateTime getDate() { return date; }
        public Totals getTotals() { return totals; }
        public List<DailyMealLog.DailyMeal> getMeals() { return meals; }
        public String getNotes() { return notes; }
    }

    public static class LogResponse {
        private String date;
        private Totals totals;
        private List<DailyMealLog.DailyMeal> meals;
        private String notes;
        
        public LogResponse(String date, Totals totals, List<DailyMealLog.DailyMeal> meals, String notes) {
            this.date = date;
            this.totals = totals;
            this.meals = meals;
            this.notes = notes;
        }
        
        public String getDate() { return date; }
        public Totals getTotals() { return totals; }
        public List<DailyMealLog.DailyMeal> getMeals() { return meals; }
        public String getNotes() { return notes; }
    }

    public static class ByDateResponse {
        private String id;
        private LocalDateTime date;
        private List<DailyMealLog.DailyMeal> meals;
        private Totals totals;
        
        public ByDateResponse(String id, LocalDateTime date, List<DailyMealLog.DailyMeal> meals, Totals totals) {
            this.id = id;
            this.date = date;
            this.meals = meals;
            this.totals = totals;
        }
        
        public String getId() { return id; }
        public LocalDateTime getDate() { return date; }
        public List<DailyMealLog.DailyMeal> getMeals() { return meals; }
        public Totals getTotals() { return totals; }
    }

    public static class Totals {
        private int calories;
        private int protein;
        private int fat;
        private int carbs;
        
        public Totals(int calories, int protein, int fat, int carbs) {
            this.calories = calories;
            this.protein = protein;
            this.fat = fat;
            this.carbs = carbs;
        }
        
        public int getCalories() { return calories; }
        public int getProtein() { return protein; }
        public int getFat() { return fat; }
        public int getCarbs() { return carbs; }
    }

    private void calculateDailyTotals(DailyMealLog log) {
        // Lógica para calcular totales basada en los alimentos y sus nutrientes
        // Esta es una implementación simplificada
        int totalCalories = 0;
        int totalProtein = 0;
        int totalFat = 0;
        int totalCarbs = 0;

        if (log.getMeals() != null) {
            for (DailyMealLog.DailyMeal meal : log.getMeals()) {
                if (meal.getFoods() != null) {
                    for (DailyMealLog.DailyMeal.MealFood food : meal.getFoods()) {
                        // Calcular basado en la porción y nutrientes del alimento
                        // Aquí iría la lógica completa de cálculo
                        totalCalories += 100; // Placeholder
                        totalProtein += 20;   // Placeholder
                        totalFat += 10;      // Placeholder
                        totalCarbs += 30;    // Placeholder
                    }
                }
            }
        }

        log.setTotalCalories(totalCalories);
        log.setTotalProtein(totalProtein);
        log.setTotalFat(totalFat);
        log.setTotalCarbs(totalCarbs);
        log.setCaloriesConsumed(totalCalories);
    }
}