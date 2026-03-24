package org.example.service;

import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.repository.order_repository;
import org.example.shippingStrategy.ShippingCostStrategy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AsynchOrderService {

    private final order_repository orderRepository;
    private final Map<String, ShippingCostStrategy> shippingCostStrategies;

    public AsynchOrderService(order_repository orderRepository,
                               Map<String, ShippingCostStrategy> shippingCostStrategies) {
        this.orderRepository = orderRepository;
        this.shippingCostStrategies = shippingCostStrategies;
    }

    @Async("orderExecutor")
    public void processOrderAsync(Long orderId) {
        try {
            System.out.println("Async thread: " + Thread.currentThread().getName());

            Order order = orderRepository.findById(orderId).orElseThrow();
            order.setStatus(OrderStatus.PROCESSING);
            orderRepository.save(order);

            Thread.sleep(3000);

            ShippingCostStrategy strategy = shippingCostStrategies.get(order.getShippingType().name());
            if (strategy == null) {
                order.setStatus(OrderStatus.DELAYED);
                orderRepository.save(order);
                return;
            }

            double cost = strategy.getShippingCost(order.getWeight());
            order.setCost(cost);
            order.setStatus(OrderStatus.COMPLETED);

            orderRepository.save(order);

            System.out.println("Async finished: " + Thread.currentThread().getName());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
