package com.xworkz.lambda;

import static java.lang.Math.max;

public class Runner {

    public static void main(String[] args) {
        Addition add = () -> {
            System.out.println("Adding..");
            return 0;
        };
        add.add();

        Greeeter greeeter = () -> {
            System.out.println("Hi There!");
            return "Hi There!";
        };
        greeeter.greet();

        Multiplication multiplication = (a, b) -> {
            System.out.println( a*b);
            return a*b;
        };
        multiplication.multiply(10,23);

        SystemCheck systemCheck = () -> {
            System.out.println("Ready..!");
            return true;
        };
        systemCheck.isReady();

        Subtraction subtraction = (a, b) -> {
            System.out.println(a - b);
            return a - b;
        };
        subtraction.sub(50, 20);

        Division division = (a, b) -> {
            System.out.println(a / b);
            return a / b;
        };
        division.divide(100, 4);

        Square square = (n) -> {
            System.out.println(n * n);
            return n * n;
        };
        square.findSquare(6);

        Cube cube = (n) -> {
            System.out.println(n * n * n);
            return n * n * n;
        };
        cube.findCube(3);

        EvenCheck evenCheck = (n) -> {
            System.out.println(n % 2 == 0);
            return n % 2 == 0;
        };
        evenCheck.isEven(14);

        MobileRecharge recharge = (mobile, plan) -> {
            String status = "Recharged " + mobile + " with Rs." + plan;
            System.out.println(status);
            return status;
        };
        recharge.recharge(9876543210L, 299);

        HotelRoomAvailability hotel = (total, booked) -> {
            boolean available = (total - booked) > 0;
            System.out.println("Rooms Available: " + available);
            return available;
        };
        hotel.checkRooms(50, 42);

        FuelCostCalculator fuelCost = (liters, price) -> {
            double cost = liters * price;
            System.out.println("Total Fuel Cost: " + cost);
            return cost;
        };
        fuelCost.calculateCost(10.0, 102.86);

        OrderStatusTracker tracker = (orderId) -> {
            String status = "Order " + orderId + " is Out for Delivery";
            System.out.println(status);
            return status;
        };
        tracker.trackOrder("ORD081");

        FullName fullName = (a,b) -> {
          String join = a+" "+b;
            System.out.println("Join: "+join);
          return join;
        };
        fullName.join("Pallavi","K T");

        MaxFinder maxFinder = (a,b) -> {
          int max = max(a,b);
            System.out.println("Max: "+max);
            return max;
        };
        maxFinder.findMax(10,47);

        StringLength stringLength = (a) -> {
          int length = a.length();
            System.out.println("String Length: "+length);
          return length;
        };
        stringLength.getLength("pallavi");

        UpperCaseConverter caseConverter = (a) -> {
          String uppercase = a.toUpperCase();
            System.out.println("Uppercase: "+uppercase);
            return uppercase;
        };
        caseConverter.toUpper("hello");

        VotingEligibility eligibility = (a) -> {
          boolean isEligible = a>18;
            System.out.println("Eligible: "+isEligible);
            return isEligible;
        };
        eligibility.canVote(21);

        EmptyChecker emptyChecker = (a) -> {
            boolean isEmpty = a.isEmpty();
            System.out.println("Empty: "+isEmpty);
            return isEmpty;
        };
        emptyChecker.isEmpty("");

        LightSwitch lightSwitch = () -> {
            System.out.println("Light is ON");
        };
        lightSwitch.press();
    }
}