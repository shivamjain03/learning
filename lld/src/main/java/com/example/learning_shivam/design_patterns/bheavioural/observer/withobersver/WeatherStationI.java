package com.example.learning_shivam.design_patterns.bheavioural.observer.withobersver;

import java.util.ArrayList;
import java.util.List;

public class WeatherStationI implements Subject {

    private float temprature;
    List<Observer> observerList;

    public void setTemprature(float temp) {
        this.temprature = temp;
    }


    WeatherStationI() {
        observerList = new ArrayList();
    }


    @Override
    public void addObserver(Observer o) {
        observerList.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observerList.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observerList) {
            o.update(temprature);
        }
    }
}

class Cleint {
    public static void main (String orgs[]) {

        WeatherStationI i = new WeatherStationI();
        i.addObserver(new MobileDevice());
        i.addObserver(new WatchDevice());
        i.setTemprature(2.3f);

        i.notifyObservers();



    }
}
