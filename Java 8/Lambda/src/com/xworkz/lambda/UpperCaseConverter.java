package com.xworkz.lambda;

@FunctionalInterface
public interface UpperCaseConverter {
    String toUpper(String text);
}