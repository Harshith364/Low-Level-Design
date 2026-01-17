package com.parkinglot.payment;

public class UPIPayment implements PaymentStrategy{
    @Override
    public boolean pay(double amount) {
        System.out.println("Amount paid using UPI: "+amount);
        return true;
    }
}
