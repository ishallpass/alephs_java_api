package org.example.dto;

import org.example.model.Order;
import org.example.model.OrderStatus;
import org.example.model.ShippingType;


public class OrderResponse {
    private Long id;
    private String customerName;
    private Double weight;
    private String destination;
    private ShippingType shippingType;
    private OrderStatus status;
    private double cost;

    public OrderResponse() {
    }

    public OrderResponse(Long id, String customerName, Double weight, String destination, ShippingType shippingType, OrderStatus status, double cost) {
        this.id = id;
        this.customerName = customerName;
        this.weight = weight;
        this.destination = destination;
        this.shippingType = shippingType;
        this.status = status;
        this.cost = cost;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public ShippingType getShippingType() {
        return shippingType;
    }

    public void setShippingType(ShippingType shippingType) {
        this.shippingType = shippingType;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
}
