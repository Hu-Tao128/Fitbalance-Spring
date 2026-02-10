package com.fitbalance.develop.Controllers;

import com.fitbalance.develop.Models.User;
import com.fitbalance.develop.Repositories.UserRepository;
import com.fitbalance.develop.Utils.DateTimeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        if (loginRequest.getUsername() == null || loginRequest.getPassword() == null) {
            return ResponseEntity.badRequest().body("Faltan campos: username y/o password");
        }

        try {
            Optional<User> userOptional = userRepository.findByUsername(loginRequest.getUsername());
            
            if (!userOptional.isPresent()) {
                return ResponseEntity.status(401).body("Credenciales inválidas");
            }

            User user = userOptional.get();
            
            if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
                return ResponseEntity.status(401).body("Credenciales inválidas");
            }

            // Ocultar contraseña en la respuesta
            user.setPassword(null);
            
            return ResponseEntity.ok(new LoginResponse("Login exitoso", user));
            
        } catch (Exception err) {
            return ResponseEntity.status(500).body("Error del servidor");
        }
    }

    @GetMapping("/user/{username}")
    public ResponseEntity<?> getUser(@PathVariable String username) {
        try {
            Optional<User> userOptional = userRepository.findByUsername(username);
            
            if (!userOptional.isPresent()) {
                return ResponseEntity.status(404).body("Usuario no encontrado");
            }

            User user = userOptional.get();
            user.setPassword(null); // No devolver contraseña
            
            return ResponseEntity.ok(user);
            
        } catch (Exception err) {
            return ResponseEntity.status(500).body("Error al obtener datos del usuario");
        }
    }

    @PutMapping("/patient/{id}")
    public ResponseEntity<?> updatePatient(@PathVariable String id, @RequestBody User updateData) {
        try {
            Optional<User> userOptional = userRepository.findById(id);
            
            if (!userOptional.isPresent()) {
                return ResponseEntity.status(404).body("Paciente no encontrado");
            }

            User user = userOptional.get();
            
            // No permitir actualización de campos sensibles
            user.setUsername(null); // No actualizar username
            user.setPassword(null); // No actualizar contraseña
            
            // Actualizar campos permitidos
            if (updateData.getName() != null) user.setName(updateData.getName());
            if (updateData.getEmail() != null) user.setEmail(updateData.getEmail());
            if (updateData.getWeightKg() != null) user.setWeightKg(updateData.getWeightKg());
            if (updateData.getHeightCm() != null) user.setHeightCm(updateData.getHeightCm());
            if (updateData.getAge() != 0) user.setAge(updateData.getAge());
            if (updateData.getGender() != null) user.setGender(updateData.getGender());
            if (updateData.getPhone() != null) user.setPhone(updateData.getPhone());
            if (updateData.getObjective() != null) user.setObjective(updateData.getObjective());
            if (updateData.getNotes() != null) user.setNotes(updateData.getNotes());
            if (updateData.getAllergies() != null) user.setAllergies(updateData.getAllergies());
            if (updateData.getRestrictions() != null) user.setRestrictions(updateData.getRestrictions());
            if (updateData.getNutritionistId() != null) user.setNutritionistId(updateData.getNutritionistId());
            if (updateData.getIsActive() != null) user.setIsActive(updateData.getIsActive());

            userRepository.save(user);
            
            user.setPassword(null); // Ocultar contraseña en respuesta
            return ResponseEntity.ok(new ApiResponse("Perfil actualizado con éxito", user));
            
        } catch (Exception err) {
            return ResponseEntity.status(500).body("Error interno del servidor al actualizar el perfil");
        }
    }

    @PutMapping("/patients/change-password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequest request) {
        if (request.getPatientId() == null || request.getCurrentPassword() == null || request.getNewPassword() == null) {
            return ResponseEntity.status(400).body("Todos los campos son obligatorios.");
        }

        try {
            Optional<User> userOptional = userRepository.findById(request.getPatientId());
            
            if (!userOptional.isPresent()) {
                return ResponseEntity.status(404).body("Usuario no encontrado.");
            }

            User user = userOptional.get();
            
            if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
                return ResponseEntity.status(401).body("La contraseña actual es incorrecta.");
            }

            user.setPassword(passwordEncoder.encode(request.getNewPassword()));
            userRepository.save(user);

            return ResponseEntity.ok("Contraseña actualizada con éxito.");

        } catch (Exception err) {
            return ResponseEntity.status(500).body("Error interno del servidor.");
        }
    }

    // DTOs para las respuestas
    public static class LoginRequest {
        private String username;
        private String password;
        
        // Getters and setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class LoginResponse {
        private String message;
        private User patient;
        
        public LoginResponse(String message, User patient) {
            this.message = message;
            this.patient = patient;
        }
        
        public String getMessage() { return message; }
        public User getPatient() { return patient; }
    }

    public static class ApiResponse {
        private String message;
        private User patient;
        
        public ApiResponse(String message, User patient) {
            this.message = message;
            this.patient = patient;
        }
        
        public String getMessage() { return message; }
        public User getPatient() { return patient; }
    }

    public static class ChangePasswordRequest {
        private String patientId;
        private String currentPassword;
        private String newPassword;
        
        // Getters and setters
        public String getPatientId() { return patientId; }
        public void setPatientId(String patientId) { this.patientId = patientId; }
        public String getCurrentPassword() { return currentPassword; }
        public void setCurrentPassword(String currentPassword) { this.currentPassword = currentPassword; }
        public String getNewPassword() { return newPassword; }
        public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
    }
}