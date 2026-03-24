package org.example.service;

import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.repository.order_repository;
import org.example.shippingStrategy.ShippingCostStrategy;
import org.example.service.AsynchOrderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderService {

    private final order_repository orderRepository;
    private final AsynchOrderService asynchOrderService;

    public OrderService(order_repository orderRepo, AsynchOrderService orderAsyncService) {
        this.orderRepository = orderRepo;
        this.asynchOrderService = orderAsyncService;
    }

    public Order createOrder(Order order) throws InterruptedException {
        order.setStatus(OrderStatus.PENDING);
        order.setCost(0.0);
        Order savedOrder = orderRepository.save(order);
        asynchOrderService.processOrderAsync(savedOrder.getId());
        return savedOrder;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Optional<Order> findOderByID(Long id) {
        return orderRepository.findById(id);
    }

    public void deleteOrder(Long id){
        orderRepository.deleteById(id);
    }
}
