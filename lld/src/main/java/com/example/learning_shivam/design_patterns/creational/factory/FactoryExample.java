package com.example.learning_shivam.design_patterns.creational.factory;

public class FactoryExample {
    /*
    when client can request different type of object :
     */

    public static void main(String[] args) {
        Vehicle vehicle = VehicleFactory.getVehicleObject("car");
        vehicle.deliverVehicle();
    }
}

class Car implements Vehicle {

    @Override
    public void deliverVehicle() {
        System.out.println("Car getting delivered");
    }
}

class Bus implements Vehicle {

    @Override
    public void deliverVehicle() {
        System.out.println("Bus getting delivered");
    }
}

interface Vehicle {
    void deliverVehicle();
}

class VehicleFactory {

    static Vehicle getVehicleObject(String name) {
        if ("car".equals(name)) {
            return new Car();
        } else if ("bus".equals(name)) {
            return new Bus();
        }

        return  null;
    }

}
