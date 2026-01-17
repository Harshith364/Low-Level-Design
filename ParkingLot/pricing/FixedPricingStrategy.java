package com.parkinglot.pricing;

import com.parkinglot.entity.Ticket;

public class FixedPricingStrategy implements PricingStrategy{

    @Override
    public double calculatePrice(Ticket ticket) {
        return 100d;
    }
}
