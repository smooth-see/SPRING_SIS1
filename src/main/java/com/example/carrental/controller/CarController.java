package com.example.carrental.controller;

import com.example.carrental.dto.CarRequest;
import com.example.carrental.dto.CarResponse;
import com.example.carrental.service.CarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import java.util.List;

@Tag(name = "Cars", description = "Create, view, update and delete cars")
@RestController
@RequestMapping("/api/cars")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService){
        this.carService = carService;
    }

    @Operation(summary = "Create a car")
    @ApiResponse(responseCode = "201", description = "Car created")
    @ApiResponse(responseCode = "400", description = "Invalid car data")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarResponse create(@Valid @RequestBody CarRequest request){
        return carService.create(request);
    }


    @Operation(summary = "Get a page of cars", description = "Returns cars sorted by ID. Pages are cached by page number and size.")
    @ApiResponse(responseCode = "200", description = "Page of cars returned")
    @GetMapping
    public Page<CarResponse> getAll(
            @Parameter(description = "Page number, starting from 0", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Number of cars per page", example = "5")
            @RequestParam(defaultValue = "5") int size
    ) {
        return carService.getAll(page, size);
    }

    @Operation(summary = "Get a car by ID")
    @ApiResponse(responseCode = "200", description = "Car found")
    @ApiResponse(responseCode = "404", description =  "Car not found")
    @GetMapping("/{id}")
    public CarResponse getById(@PathVariable Long id){
        return carService.getById(id);
    }

    @Operation(summary = "Update a car")
    @ApiResponse(responseCode = "200", description = "Car updated")
    @ApiResponse(responseCode = "400", description = "Invalid car data")
    @ApiResponse(responseCode = "404", description = "Car not found")
    @PutMapping("/{id}")
    public CarResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CarRequest request
    ) {
        return carService.update(id, request);
    }

    @Operation(summary = "Delete a car")
    @ApiResponse(responseCode = "204", description = "Car deleted")
    @ApiResponse(responseCode = "404", description =  "Car not found")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        carService.delete(id);
    }
}
