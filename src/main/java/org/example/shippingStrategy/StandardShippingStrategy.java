package org.example.shippingStrategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
@Component("STANDARD")
public class StandardShippingStrategy implements ShippingCostStrategy {

    public double getShippingCost(double weight) {
        return weight * 2.5;
    }
}