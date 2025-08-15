package com.example;

/**
 * A simple calculator class to demonstrate unit testing concepts.
 * This class focuses only on the add function to highlight the difference 
 * between test coverage and scenario coverage, as well as the power of ParameterizedTest.
 */
public class Calculator {
    
    /**
     * Adds two integers.
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    public int add(int a, int b) {
        return a + b;
    }
}
