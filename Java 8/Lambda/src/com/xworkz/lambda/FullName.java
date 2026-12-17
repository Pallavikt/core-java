package com.xworkz.lambda;

@FunctionalInterface
public interface FullName {
    String join(String firstName, String lastName);
}