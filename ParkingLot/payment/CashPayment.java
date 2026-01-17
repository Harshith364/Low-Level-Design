package com.parkinglot.payment;

public class CashPayment implements PaymentStrategy{

    @Override
    public boolean pay(double amount) {
        System.out.println("Amount paid in cash: "+amount);
        return true;
    }
}
