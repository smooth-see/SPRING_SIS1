package com.example.carrental.controller;

import com.example.carrental.dto.CarPriceResponse;
import com.example.carrental.service.CarPriceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.media.Schema;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Car prices", description = "Daily rental ptices in KZT and USD")
@RestController
@RequestMapping("/api/cars")
public class CarPriceController {
    private final CarPriceService carPriceService;

    public CarPriceController(CarPriceService carPriceService) {
        this.carPriceService = carPriceService;
    }

    @Operation(summary = "Get the daily price in KZT and USD", description = "Gets the exchange rate from Frankfurter")
    @ApiResponse(responseCode = "200", description = "Price returned, including fallback")
    @ApiResponse(responseCode = "404", description =  "Car not found")
    @GetMapping("/{id}/price")
    public CarPriceResponse getPrice(@Parameter(description = "ID of an existing car", example = "4") @PathVariable("id") Long id) {
        return carPriceService.getPrice(id);
    }
}
