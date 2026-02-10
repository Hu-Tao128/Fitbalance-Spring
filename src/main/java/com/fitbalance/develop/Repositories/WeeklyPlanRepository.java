package com.fitbalance.develop.Repositories;

import com.fitbalance.develop.Models.WeeklyPlan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeeklyPlanRepository extends MongoRepository<WeeklyPlan, String> {
    List<WeeklyPlan> findByUserIdOrderByWeekStartDesc(String userId);
    WeeklyPlan findFirstByUserIdOrderByWeekStartDesc(String userId);
}