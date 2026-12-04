package com.example.carrental.event;

public record CarCreatedEvent(Long carId, String brand, String model) {
}