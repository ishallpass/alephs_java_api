package org.example.service;

import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.repository.order_repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class AnalyticsService {
    private final order_repository orderRepository;
    public AnalyticsService(order_repository orderRepo) {
        this.orderRepository = orderRepo;
    }
    public List<Order> findAll() {
        return orderRepository.findAll();
    }
    public double profitSum(){
        List<Order> orders = findAll();
        return orders.stream().map(Order::getCost).reduce(0.0, Double::sum);
    }
    public Map<String,List<Order>> ordersBydestination(){
        List<Order> orders = findAll();
        return orders.stream().collect(Collectors.groupingBy(Order::getDestination));
    }

    public Map<String, Long> orderCountByDestination() {
        List<Order> orders = findAll();
        return orders.stream().collect(Collectors.groupingBy(Order::getDestination, Collectors.counting()));
    }

    public Optional<Order> mostExpensive(){
        List<Order> orders = findAll();
        return orders.stream().max((o1, o2) ->  Double.compare(o1.getCost(), o2.getCost()));
    }

    public List<Long> findOrdersBasedOneStatus(OrderStatus status){
        List<Order> orders = findAll();
        return orders.stream().filter(order -> order.getStatus() == status).map(Order::getId).toList();
    }

}
