package com.parkinglot.pricing;

import com.parkinglot.entity.Ticket;

public interface PricingStrategy {
    public double calculatePrice(Ticket ticket);
}
