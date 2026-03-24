package org.example.shippingStrategy;

import org.springframework.stereotype.Component;

@Component("EXPRESS")
public class ExpressShippingStrategy implements ShippingCostStrategy
{
    @Override
    public double getShippingCost(double weight) {
        return (weight*2.5)*1.5;
    }
}
