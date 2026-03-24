package org.example.shippingStrategy;

import org.springframework.stereotype.Component;

@Component("FREE")
public class FreeShippingStrategy implements ShippingCostStrategy{
    @Override
    public double getShippingCost(double weight) {
        return 0.0;
    }
}
