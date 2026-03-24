package org.example.repository;
import org.example.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface order_repository extends JpaRepository<Order, Long> {

}
