package com.xworkz.lambda;

@FunctionalInterface
public interface OrderStatusTracker {
    String trackOrder(String orderId);
}