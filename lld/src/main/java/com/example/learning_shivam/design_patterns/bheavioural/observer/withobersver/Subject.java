package com.example.learning_shivam.design_patterns.bheavioural.observer.withobersver;

public interface Subject {

    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}
