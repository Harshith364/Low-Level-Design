package com.parkinglot.parking;

import com.parkinglot.entity.Ticket;
import com.parkinglot.payment.PaymentStrategy;
import com.parkinglot.pricing.PricingStrategy;

public class ExitGate {

    private PricingStrategy pricingStrategy;
    ExitGate(PricingStrategy pricingStrategy){
        this.pricingStrategy=pricingStrategy;
    }
    public void exit(ParkingBuilding parkingBuilding, Ticket ticket, PaymentStrategy paymentStrategy){

        double price=calculatePrice(ticket);
        boolean success=paymentStrategy.pay(price);
        if(!success){
            throw new RuntimeException("Payment Failed. Exit Denied!");
        }
        parkingBuilding.deAllocate(ticket);
    }

    public double calculatePrice(Ticket ticket){
        return pricingStrategy.calculatePrice(ticket);
    }
}
