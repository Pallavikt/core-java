package com.xworkz.bulbapp;

public class HalogenBulb implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("Halogen Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("Halogen Switched OFF");
        return false;
    }
}
