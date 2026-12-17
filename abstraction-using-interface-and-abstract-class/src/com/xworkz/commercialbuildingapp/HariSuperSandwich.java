package com.xworkz.commercialbuildingapp;
//abstract class
public abstract class HariSuperSandwich implements CommercialBuilding{

    @Override
    public double doBusiness() {
        System.out.println("Doing Business");
        return 100000.0;
    }
}
