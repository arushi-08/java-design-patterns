package com.design_patterns;

import com.design_patterns.factoryPattern.Animal;
import com.design_patterns.factoryPattern.AnimalFactory;
import com.design_patterns.observerPattern.ConcreteObserver;
import com.design_patterns.observerPattern.Observer;
import com.design_patterns.observerPattern.Subject;
import com.design_patterns.strategyPattern.CreditCardStrategy;
import com.design_patterns.strategyPattern.ShoppingCart;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        Animal dog = AnimalFactory.createAnimal("dog");
        dog.speak();

        Animal cat = AnimalFactory.createAnimal("cat");
        cat.speak();

        Subject subject = new Subject();
        Observer observer = new ConcreteObserver();
        subject.attach(observer);
        subject.notifyAllObservers("hello guys!");

        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CreditCardStrategy());
        cart.checkout(100);
    }
}

// Parent p = new Child()
// p can only see p's methods, but they will be child's implementation
// similarly, subject doesn't need to know about concrete observer's implementation, 
// and it should just care about observer.
// this is loose coupling
    
