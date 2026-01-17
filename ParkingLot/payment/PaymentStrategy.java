package com.parkinglot.payment;

public interface PaymentStrategy {
    public boolean pay(double amount);
}
