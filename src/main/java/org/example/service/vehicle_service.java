package org.example.service;

import org.example.repository.Vehicle_repo;
import org.example.model.Vehicle;
import org.example.factory.vehicleFactory;
import org.example.model.VehicleType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class vehicle_service {
    private final Vehicle_repo vehicleRepo;

    public vehicle_service(Vehicle_repo vehicleRepo) {
        this.vehicleRepo = vehicleRepo;
    }

    public List<Vehicle> findAll() {
        return vehicleRepo.findAll();
    }

    public Optional<Vehicle> findById(long id) {
        return vehicleRepo.findById(id);
    }

    public Optional<Vehicle> createVehicle(VehicleType vehicleType) {
        Vehicle vehicle= vehicleFactory.createVehicle(vehicleType);
        return Optional.of(vehicleRepo.save(vehicle));
    }

    public List<Vehicle> saveAll(List<Vehicle> vehicles) {
        return vehicleRepo.saveAll(vehicles);
    }

    public List<Vehicle > initialize_fleet(){
        List<Vehicle> vehicles = List.of(
                vehicleFactory.createVehicle(VehicleType.TRUCK),
                vehicleFactory.createVehicle(VehicleType.VAN),
                vehicleFactory.createVehicle(VehicleType.DRONE)
        );
        return vehicleRepo.saveAll(vehicles);
    }
}
