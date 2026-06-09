/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cars_project.java;
import java.time.LocalDateTime;
/**
 *
 * @author Sebastian
 */
public class Vehicles {
  
    // Atributos
    private int id;
    private String vin, plate_number, model, color, status;
    private int year, mileage, brand_id, city_id;
    private LocalDateTime created_at, updated_at;

    // Constructor
    public Vehicles(int id, String vin, String plate_number, String model,
                    int year, String color, int mileage, int brand_id,
                    int city_id, String status) {
        this.id = id;
        this.vin = vin;
        this.plate_number = plate_number;
        this.model = model;
        this.year = year;
        this.color = color;
        this.mileage = mileage;
        this.brand_id = brand_id;
        this.city_id = city_id;
        this.status = status;
        this.created_at = LocalDateTime.now();  // ← se asigna automáticamente
        this.updated_at = LocalDateTime.now();  // ← se asigna automáticamente
    }

    // Getters
    public int getId()                  { return id; }
    public String getVin()              { return vin; }
    public String getPlate_number()     { return plate_number; }
    public String getModel()            { return model; }
    public int getYear()                { return year; }
    public String getColor()            { return color; }
    public int getMileage()             { return mileage; }
    public int getBrand_id()            { return brand_id; }
    public int getCity_id()             { return city_id; }
    public String getStatus()           { return status; }
    public LocalDateTime getCreated_at(){ return created_at; }
    public LocalDateTime getUpdated_at(){ return updated_at; }

    // Setters
    public void setVin(String vin)                  { this.vin = vin; }
    public void setPlate_number(String plate_number){ this.plate_number = plate_number; }
    public void setModel(String model)              { this.model = model; }
    public void setYear(int year)                   { this.year = year; }
    public void setColor(String color)              { this.color = color; }
    public void setMileage(int mileage)             { this.mileage = mileage; }
    public void setBrand_id(int brand_id)           { this.brand_id = brand_id; }
    public void setCity_id(int city_id)             { this.city_id = city_id; }
    public void setStatus(String status)            { this.status = status; }
    public void setUpdated_at(LocalDateTime updated_at){ this.updated_at = updated_at; }
}