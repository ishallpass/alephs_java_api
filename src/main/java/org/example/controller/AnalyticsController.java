package org.example.controller;

import org.example.dto.AnalyticsResponse;
import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.model.Vehicle;
import org.example.repository.order_repository;
import org.example.service.AnalyticsService;
import org.example.service.vehicle_service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController
{
    private AnalyticsService analyticsService;
    public AnalyticsController(AnalyticsService analyticsService) { this.analyticsService = analyticsService; }

    @GetMapping()
    public AnalyticsResponse analytics(@RequestParam Map<String,Object> params)
    {
        AnalyticsResponse analyticsResponse = new AnalyticsResponse();
        analyticsResponse.setTotalRevenue(analyticsService.profitSum());
        analyticsResponse.setOrdersByDestination(analyticsService.orderCountByDestination());
        analyticsService.mostExpensive().ifPresent(order -> {
            analyticsResponse.setMostExpensiveOrderId(order.getId());
            analyticsResponse.setMostExpensiveOrderCost(order.getCost());
        });
        analyticsResponse.setDelayedOrderIds(analyticsService.findOrdersBasedOneStatus(OrderStatus.DELAYED));
        return analyticsResponse;
    }

    @GetMapping
    @RequestMapping("/totalRevenue")
    public  double totalRevenue() {
        return analyticsService.profitSum();
    }

    @GetMapping
    @RequestMapping("/groupingByDestination")
    public Map<String, List<Order>> groupByDestination() {
        return analyticsService.ordersBydestination();
    }

    @GetMapping
    @RequestMapping("/maxPrice")
    public Optional<Order> maxPrice() {
        return analyticsService.mostExpensive();
    }

    @GetMapping
    @RequestMapping("/searchByStatus")
    public List<Long> analyticsSearchByStatus(@RequestParam("status") OrderStatus status) {
        return analyticsService.findOrdersBasedOneStatus(status);
    }

}
