package org.example.controller;

import org.example.dto.CreateOrderRquest;
import org.example.dto.OrderResponse;
import org.example.model.Order;
import org.example.repository.order_repository;
import org.example.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(order_repository order_repository, OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("order/{id}")
    public Optional<OrderResponse> getOrderOnId(@PathVariable long id) {
        Optional<Order> order = orderService.findOderByID(id);
        Optional<OrderResponse> orderResponse = Optional.of(toResponse(order.get()));
        return orderResponse;
    }

    @GetMapping("order/all")
    public List<OrderResponse> getOrderRepo() {
        return orderService.findAll().stream().map(this::toResponse).toList();
    }

    @PostMapping
    public ResponseEntity<Long> createOrder(@RequestBody CreateOrderRquest createOrderRquest) throws InterruptedException {
        Order order = new Order(
                createOrderRquest.getCustomerName(),
                createOrderRquest.getWeight(),
                createOrderRquest.getDestination(),
                createOrderRquest.getShippingType()
        );
        OrderResponse orderResponse = toResponse(orderService.createOrder(order));
        return ResponseEntity.accepted().body(orderResponse.getId());
    }
    @DeleteMapping("order/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }


    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getWeight(),
                order.getDestination(),
                order.getShippingType(),
                order.getStatus(),
                order.getCost()
        );
    }

}
