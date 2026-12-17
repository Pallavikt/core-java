package com.xworkz.bulbapp;

public class IncandescentBulb implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("Incandescent Bulb Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("Incandescent Bulb Switched Off");
        return true;
    }
}