package com.parkinglot.pricing;

import com.parkinglot.entity.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyPricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(Ticket ticket) {
        long hours=Math.max(1, Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toHours());
        double RATE_PER_HOUR = 50d;
        return hours* RATE_PER_HOUR;
    }
}
