package com.fitbalance.develop.Models;

import java.sql.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "Patients")
public class User {

    @Id
    private String id;

    @Indexed(unique = true)
    public String username;
    private Boolean isActive;
    private String password;
    private String email;
    private String name;

    private Double weight;
    private Double height;

    private int age;
    private String gender;
    private String phone;
    private String objective;
    private String notes;

    @Field("last_consultation")
    private Date lastConsultation;

    private List<String> allergies;

    @Field("dietary_restrictions")//Llamo el nombre del campo en mongo y lo uso como quiero en java
    private List<String> restrictions;

    private String last_consultation;

    @Field("nutrionist_id")
    private String nutrionist;
    

}
