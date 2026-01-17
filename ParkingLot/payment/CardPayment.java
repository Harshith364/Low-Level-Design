package com.parkinglot.payment;

public class CardPayment implements PaymentStrategy{
    @Override
    public boolean pay(double amount) {
        System.out.println("Amount paid using card: "+amount);
        return true;
    }
}
