package org.example.controller;

import org.example.model.Vehicle;
import org.example.service.vehicle_service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class AsyncConfigVehicle {
    private vehicle_service vehicle_service;

    public AsyncConfigVehicle(vehicle_service vehicle_service) {
        this.vehicle_service = vehicle_service;
    }

    @GetMapping
    public List<Vehicle> getVehicles() {
        return vehicle_service.findAll();
    }
    @PostMapping
    public List<Vehicle> saveVehicles(@RequestBody List<Vehicle> vehicles) {
        return vehicle_service.saveAll(vehicles);
    }
    @PostMapping("/init")
    public List<Vehicle> initVehicles() {
        return vehicle_service.initialize_fleet();
    }

}