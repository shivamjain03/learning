package com.example.learning_shivam.design_patterns.bheavioural.template;

import java.io.File;

public class TemplateExample {
    public static void main(String[] args) {
        HouseBuilder house = new WoodenHouseBuilder();
        house.buildHouse();
    }
}

abstract class HouseBuilder {

    public void buildHouse() {// template method
        layFoundation();
        buildWalls();
        installRoof();
        installWindows();
    }

    protected void installWindows() {
        System.out.println("Installing Windows");
    }

    protected void installRoof() {
        System.out.println("Installing Roof");
    }

    protected void buildWalls() {
        System.out.println("building walls");
    }

    protected void layFoundation() {
        System.out.println("Laying Foundation");
    }



}

class WoodenHouseBuilder extends HouseBuilder {
    @Override
    protected void buildWalls() { // only this is customization ,rest is from temlplate
        System.out.println("Building wooden house walls");
    }

}
