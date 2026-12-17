package com.example.learning_shivam.design_patterns.structure.decorator;

public class DecoratorExample {

    /*
    The Decorator pattern attaches new responsibilities to an object dynamically. It's a flexible alternative to subclassing for extending functionality.
    Imagine wrapping an object with "decorators" that add new features.
     */

    /*
        if I have simple coffy, but want to add cofee with milk or cofee with oat milk or with any other decorator
        then I just can provide my simple cofee object into the concret decorator like Milk or OatMilkCoffe


        Component (Interface): Coffee
        Concrete Component: SimpleCoffee

        Decorator (Abstract Class): CoffeeDecorator
        Concrete Decorators: Milk, Sugar, WhipCream

         public static void main(String[] args) {
        // Start with a simple coffee
        Coffee myCoffee = new SimpleCoffee();
        System.out.println("Cost: " + myCoffee.getCost() + ", Description: " + myCoffee.getDescription());

        // Decorate it with Milk and Sugar
        myCoffee = new Milk(myCoffee);
        myCoffee = new Sugar(myCoffee);

        System.out.println("Cost: " + myCoffee.getCost() + ", Description: " + myCoffee.getDescription());
    }

     */
}
