package com.example.carrental.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import io.swagger.v3.oas.annotations.media.Schema;

public class CarRequest {
    @Schema(description = "Car brand", example = "Toyota")
    @NotBlank(message = "Brand is required")
    private String brand;

    @Schema(description = "Car model", example = "Camry")
    @NotBlank(message = "Model is required")
    private String model;

    @Schema(description = "Manufacturing year", example = "2024")
    @NotNull(message = "Year is required")
    @Positive(message = "Year must be positive")
    private Integer year;

    @Schema(description = "Daily rental price in KZT", example = "20000")
    @NotNull(message = "Daily price is required")
    @Positive(message = "Daily price must be positive")
    private double dailyPrice;

    @Schema(description = "Available for rental", example = "true")
    @NotNull(message = "Availability is required")
    private Boolean available;

    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public String getModel(){
        return model;
    }
    public void setModel(String model){
        this.model = model;
    }
    public Integer getYear(){
        return year;
    }
    public void setYear(Integer year){
        this.year = year;
    }
    public Double getDailyPrice(){
        return dailyPrice;
    }
    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }
    public Boolean getAvailable(){return available;}
    public void setAvailable(Boolean available) { this.available = available;}
}
