package com.xworkz.bulbapp;

public class HidBulb implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("HID Bulb Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("HID Bulb Switched Off");
        return true;
    }
}