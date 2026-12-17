package com.example.learning_shivam.design_patterns.bheavioural.observer.withoutoberver;

import org.springframework.boot.autoconfigure.ssl.SslProperties;

public class WeatherStation {

    private float temprature;
    private DisplayDevice device;

    WeatherStation(DisplayDevice mobileDevice) {
        this.device = mobileDevice;
    }

    public void setTemprature(float temp) {
        this.temprature = temp;
        notifyDevice(temprature);
    }

    public void notifyDevice(float temprature) {
        device.showTemp(temprature);
    }

}

class DisplayDevice {
    public void showTemp(float temp) {
        System.out.println("temrature is " + temp);
    }
}

class Cleint {
    public static void main (String orgs[]) {

        // tight coupling, if more device comes, then ?
        WeatherStation ws = new WeatherStation(new DisplayDevice());
        ws.setTemprature(12.9f);
        ws.setTemprature(23.4f);

    }
}
