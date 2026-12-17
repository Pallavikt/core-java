package com.xworkz.commercialbuildingapp;

public class CommercialBuildingRunner {
    public static void main(String[] args) {

        CommercialBuilding commercialBuilding = new BhashyamCircleHariSuperSandwich();
        commercialBuilding.doBusiness();

        CommercialBuilding commercialBuilding1 = new BhashyamCircleHariSuperSandwich();
        commercialBuilding1.helpPeople();
    }
}

//This program demonstrates abstraction using an interface and an abstract class.
// CommercialBuilding is an interface that defines doBusiness() and helpPeople() as contracts.
// HariSuperSandwich is an abstract class that implements the interface and provides
// the implementation of doBusiness(), while leaving helpPeople() unimplemented.
// BhashyamCircleHariSuperSandwich extends the abstract class and provides the remaining
// implementation of helpPeople(). In the Runner, CommercialBuilding interface references
// hold BhashyamCircleHariSuperSandwich objects, which demonstrates interface upcasting and
// polymorphic references.
