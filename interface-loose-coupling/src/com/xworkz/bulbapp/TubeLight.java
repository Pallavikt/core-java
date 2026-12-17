package com.xworkz.bulbapp;

public class TubeLight implements Switch {

    @Override
    public boolean switchOn() {
        System.out.println("Tube Light Switched On");
        return true;
    }

    @Override
    public boolean switchOff() {
        System.out.println("Tube Light Switched Off");
        return true;
    }
}