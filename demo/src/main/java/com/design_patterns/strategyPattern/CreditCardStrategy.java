package com.design_patterns.strategyPattern;

public class CreditCardStrategy implements PaymentStrategy{
    
    @Override
    public void pay(int amount){
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
