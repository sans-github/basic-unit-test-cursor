package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * V1: Basic test with 100% test coverage but minimal scenario coverage.
 * This demonstrates that high test coverage doesn't guarantee code quality.
 * Only tests the add function with basic positive number scenarios.
 */
class CalculatorTestV1 {
    
    private Calculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }
    
    @Test
    void testAdd() {
        int result = calculator.add(2, 3);
        assertEquals(5, result);
    }
}
