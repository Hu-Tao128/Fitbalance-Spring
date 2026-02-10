package com.fitbalance.develop.Repositories;

import com.fitbalance.develop.Models.DailyMealLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DailyMealLogRepository extends MongoRepository<DailyMealLog, String> {
    Optional<DailyMealLog> findByPatient_IdAndDateBetween(String patientId, LocalDateTime startDate, LocalDateTime endDate);
    List<DailyMealLog> findByPatient_IdOrderByDateDesc(String patientId);
    List<DailyMealLog> findByPatient_IdAndDate(String patientId, LocalDateTime date);
}