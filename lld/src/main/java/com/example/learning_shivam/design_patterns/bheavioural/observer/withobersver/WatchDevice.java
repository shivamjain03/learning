package com.example.learning_shivam.design_patterns.bheavioural.observer.withobersver;

public class WatchDevice implements  Observer{


    @Override
    public void update(float temprature) {
        System.out.println("current temprature on watch is "+ temprature + " C");
    }
}
