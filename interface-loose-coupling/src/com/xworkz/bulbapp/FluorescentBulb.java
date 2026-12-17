package com.xworkz.bulbapp;

public class FluorescentBulb implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("Fluorescent Bulb Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("Fluorescent Bulb Switched Off");
        return true;
    }
}