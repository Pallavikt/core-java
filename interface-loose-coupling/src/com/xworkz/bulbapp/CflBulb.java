package com.xworkz.bulbapp;

public class CflBulb implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("CFL Bulb Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("CFL Bulb Switched Off");
        return true;
    }
}