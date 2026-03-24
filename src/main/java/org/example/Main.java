package org.example;

import org.example.model.*;
import org.example.repository.Vehicle_repo;
import org.example.repository.order_repository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    CommandLineRunner seedData(order_repository orderRepository, Vehicle_repo vehicleRepo) {
        return args -> {
            if (orderRepository.count() == 0) {
                Order order1 = new Order("Maria Papadopoulou", 10.0, "Athens", ShippingType.EXPRESS);
                order1.setCost(37.5);
                Order order2 = new Order("Nikos Georgiou", 8.0, "Thessaloniki", ShippingType.STANDARD);
                order2.setCost(20);
                orderRepository.save(order1);
                orderRepository.save(order2);

                Order delayed = new Order("Eleni Dimitriou", 5.0, "Patras", ShippingType.FREE);
                delayed.setStatus(OrderStatus.DELAYED);
                delayed.setCost(0.0);
                orderRepository.save(delayed);
            }

            if (vehicleRepo.count() == 0) {
                vehicleRepo.save(new Vehicle(VehicleType.TRUCK, 2000, 1500, "SCANIA R450"));
                vehicleRepo.save(new Vehicle(VehicleType.VAN, 1200, 900, "FORD TRANSIT"));
                vehicleRepo.save(new Vehicle(VehicleType.DRONE, 50, 10, "DJI CARGO"));
            }
        };
    }
}