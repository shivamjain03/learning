package com.example.learning_shivam.design_patterns.bheavioural.observer.withobersver;

public class MobileDevice implements Observer{

    public void showTemp(float temp) {
        System.out.println("current temprature on mobile is "+ temp + " C");
    }

    @Override
    public void update(float temprature) {
        System.out.println("temprature on mobile is " + temprature);
    }
}
