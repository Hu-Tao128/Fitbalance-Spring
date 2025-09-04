package com.fitbalance.develop.Models;

import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document("WeeklyPlan")
public class WeeklyPlan {

    @Id
    private String id;

    @DBRef //referencia a una clase que ya exita
    @Field("patient_id")
    private User user;
    //User es la clase y user es el dato, no se como explicarlo

    @Field("week_start")
    private Date weekStart;

    private int dailyCalories;
    private int protein;
    private int fat;
    private int carbs;
    private List<Meal> meals;

}
