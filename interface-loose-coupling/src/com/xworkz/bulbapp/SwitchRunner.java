package com.xworkz.bulbapp;

public class SwitchRunner {

    public static void main(String[] args) {

        Switch bulb = new LedBulb();
        bulb.switchOn();
        bulb.switchOff();
        System.out.println("___________________");

        Switch bulb1 = new HalogenBulb();
        bulb1.switchOn();
        bulb1.switchOff();
        System.out.println("___________________");

        Switch bulb2 = new CflBulb();
        bulb2.switchOn();
        bulb2.switchOff();
        System.out.println("___________________");

        Switch bulb3 = new IncandescentBulb();
        bulb3.switchOn();
        bulb3.switchOff();
        System.out.println("___________________");

        Switch bulb4 = new FluorescentBulb();
        bulb4.switchOn();
        bulb4.switchOff();
        System.out.println("___________________");

        Switch bulb5 = new SmartBulb();
        bulb5.switchOn();
        bulb5.switchOff();
        System.out.println("___________________");

        Switch bulb6 = new TubeLight();
        bulb6.switchOn();
        bulb6.switchOff();
        System.out.println("___________________");

        Switch bulb7 = new NeonBulb();
        bulb7.switchOn();
        bulb7.switchOff();
        System.out.println("___________________");

        Switch bulb8 = new HidBulb();
        bulb8.switchOn();
        bulb8.switchOff();
        System.out.println("___________________");

        Switch bulb9 = new LaserBulb();
        bulb9.switchOn();
        bulb9.switchOff();
        System.out.println("___________________");
    }
}