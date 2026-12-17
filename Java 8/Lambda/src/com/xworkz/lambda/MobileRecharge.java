package com.xworkz.lambda;

@FunctionalInterface
public interface MobileRecharge {
    String recharge(long mobileNumber, int planAmount);
}