package com.xworkz.bulbapp;

public class LedBulb implements Switch {

    public boolean switchOn(){
        System.out.println("LEB Bulb Switched On");
        return true;
    }

    public boolean switchOff(){
        System.out.println("LEB Bulb Switched OFF");
        return true;
    }
}
