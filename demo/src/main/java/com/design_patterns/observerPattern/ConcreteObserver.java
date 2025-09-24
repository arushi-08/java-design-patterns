package com.design_patterns.observerPattern;

public class ConcreteObserver implements Observer{
    
    @Override
    public void update(String message){
        System.out.println("Received update: " + message);
    }

}
