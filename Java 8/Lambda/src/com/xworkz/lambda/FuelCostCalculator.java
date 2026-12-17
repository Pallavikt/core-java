package com.xworkz.lambda;

@FunctionalInterface
public interface FuelCostCalculator {
    double calculateCost(double liters, double pricePerLiter);
}