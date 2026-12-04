package com.example.carrental.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class CarResponse {
    @Schema(description = "Car ID", example = "4")
    private Long id;

    @Schema(description = "Car brand", example = "Toyota")
    private String brand;

    @Schema(description = "Car model", example = "Camry")
    private String model;

    @Schema(description = "Manufacturing year", example = "2024")
    private Integer year;

    @Schema(description = "Daily rental price in KZT", example = "20000")
    private Double dailyPrice;

    @Schema(description = "Available for rental", example = "true")
    private Boolean available;

    public CarResponse(Long id, String brand, String model, Integer year, Double dailyPrice, Boolean available){
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.dailyPrice = dailyPrice;
        this.available = available;
    }

    public Long getId() {
        return id;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel(){
        return model;
    }
    public Integer getYear() {
        return year;
    }
    public Double getDailyPrice() {return dailyPrice;}
    public Boolean getAvailable() {return available;}
}
