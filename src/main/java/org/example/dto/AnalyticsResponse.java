package org.example.dto;

import java.util.List;
import java.util.Map;

public class AnalyticsResponse {

    private double totalRevenue;
    private Map<String, Long> ordersByDestination;
    private Long mostExpensiveOrderId;
    private double mostExpensiveOrderCost;
    private List<Long> delayedOrderIds;

    public AnalyticsResponse() {
    }

    public AnalyticsResponse(double totalRevenue,
                             Map<String, Long> ordersByDestination,
                             Long mostExpensiveOrderId,
                             double mostExpensiveOrderCost,
                             List<Long> delayedOrderIds) {
        this.totalRevenue = totalRevenue;
        this.ordersByDestination = ordersByDestination;
        this.mostExpensiveOrderId = mostExpensiveOrderId;
        this.mostExpensiveOrderCost = mostExpensiveOrderCost;
        this.delayedOrderIds = delayedOrderIds;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Map<String, Long> getOrdersByDestination() {
        return ordersByDestination;
    }

    public void setOrdersByDestination(Map<String, Long> ordersByDestination) {
        this.ordersByDestination = ordersByDestination;
    }

    public Long getMostExpensiveOrderId() {
        return mostExpensiveOrderId;
    }

    public void setMostExpensiveOrderId(Long mostExpensiveOrderId) {
        this.mostExpensiveOrderId = mostExpensiveOrderId;
    }

    public double getMostExpensiveOrderCost() {
        return mostExpensiveOrderCost;
    }

    public void setMostExpensiveOrderCost(double mostExpensiveOrderCost) {
        this.mostExpensiveOrderCost = mostExpensiveOrderCost;
    }

    public List<Long> getDelayedOrderIds() {
        return delayedOrderIds;
    }

    public void setDelayedOrderIds(List<Long> delayedOrderIds) {
        this.delayedOrderIds = delayedOrderIds;
    }
}