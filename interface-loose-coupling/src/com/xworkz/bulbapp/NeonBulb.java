package com.xworkz.bulbapp;

public class NeonBulb implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("Neon Bulb Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("Neon Bulb Switched Off");
        return true;
    }
}