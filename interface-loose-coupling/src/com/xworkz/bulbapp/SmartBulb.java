package com.xworkz.bulbapp;

public class SmartBulb implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("Smart Bulb Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("Smart Bulb Switched Off");
        return true;
    }
}