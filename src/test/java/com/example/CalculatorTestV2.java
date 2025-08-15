package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * V2: Tests with better scenario coverage including edge cases and error conditions.
 * This shows how to write more comprehensive tests that cover different scenarios.
 * Focuses only on the add function with various input combinations.
 */
class CalculatorTestV2 {
    
    private Calculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }
    
    @Test
    void testAddPositiveNumbers() {
        assertEquals(5, calculator.add(2, 3));
    }
    
    @Test
    void testAddNegativeNumbers() {
        assertEquals(-5, calculator.add(-2, -3));
    }
    
    @Test
    void testAddZero() {
        assertEquals(5, calculator.add(5, 0));
        assertEquals(5, calculator.add(0, 5));
    }
    
    @Test
    void testAddMixedSigns() {
        assertEquals(1, calculator.add(-2, 3));
        assertEquals(-1, calculator.add(2, -3));
    }
    
    @Test
    void testAddLargeNumbers() {
        assertEquals(2000000, calculator.add(1000000, 1000000));
    }
    
    @Test
    void testAddSmallNumbers() {
        assertEquals(0, calculator.add(0, 0));
        assertEquals(1, calculator.add(1, 0));
        assertEquals(1, calculator.add(0, 1));
    }
}
