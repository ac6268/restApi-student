package com.rest.restApi.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

//this is entity
@Entity
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;  // use Integer instead of int
    private String name;
    private Integer rollNumber; // optional, use Integer if age might be null


    // ✅ No-argument constructor required by Spring/Jackson
    public Student() {
    }

    // Optional: all-arguments constructor for easy object creation
    public Student(Integer id, Integer rollNumber, String name) {
        this.id = id;
        this.rollNumber = rollNumber;
        this.name = name;
    }

    // ✅ Getters and Setters for all fields

    public int getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(Integer rollNumber) {
        this.rollNumber = rollNumber;
    }
}

