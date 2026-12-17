package com.xworkz.bulbapp;

public class LaserBulb implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("Laser Bulb Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("Laser Bulb Switched Off");
        return true;
    }
}