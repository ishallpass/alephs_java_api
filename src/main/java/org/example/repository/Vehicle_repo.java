package org.example.repository;
import org.example.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Vehicle_repo extends JpaRepository<Vehicle, Long> {
}

