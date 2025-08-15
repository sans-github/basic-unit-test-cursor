package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

/**
 * V3: Demonstrates the power of ParameterizedTest to cover many scenarios
 * with minimal code increase. This shows how to achieve high scenario coverage
 * without writing repetitive test methods. Focuses only on the add function.
 */
class CalculatorTestV3 {
    
    private Calculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }
    
    // Test addition with multiple positive number combinations
    @ParameterizedTest
    @CsvSource({
        "2, 3, 5",
        "10, 20, 30",
        "0, 5, 5",
        "5, 0, 5",
        "0, 0, 0",
        "100, 200, 300",
        "999, 1, 1000"
    })
    void testAddPositiveNumbers(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }
    
    // Test addition with negative numbers
    @ParameterizedTest
    @CsvSource({
        "-2, -3, -5",
        "-10, -20, -30",
        "-5, 0, -5",
        "0, -5, -5",
        "-100, -200, -300"
    })
    void testAddNegativeNumbers(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }
    
    // Test addition with mixed positive and negative numbers
    @ParameterizedTest
    @CsvSource({
        "-2, 3, 1",
        "2, -3, -1",
        "-10, 15, 5",
        "20, -25, -5",
        "-100, 150, 50"
    })
    void testAddMixedSigns(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }
    
    // Test addition with zero
    @ParameterizedTest
    @CsvSource({
        "0, 0, 0",
        "5, 0, 5",
        "0, 5, 5",
        "-5, 0, -5",
        "0, -5, -5"
    })
    void testAddWithZero(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }
    
    // Test addition with large numbers
    @ParameterizedTest
    @CsvSource({
        "1000000, 1000000, 2000000",
        "2147483647, 0, 2147483647",
        "0, 2147483647, 2147483647",
        "1000000000, 1000000000, 2000000000"
    })
    void testAddLargeNumbers(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }
    
    // Test edge cases that will fail due to integer overflow
    @ParameterizedTest
    @CsvSource({
        "2147483647, 1",  // Max int + 1 (will overflow)
        "2147483647, 2",  // Max int + 2 (will overflow)
        "1, 2147483647"   // 1 + max int (will overflow)
    })
    void testAddOverflowCases(int a, int b) {
        // These will fail due to integer overflow, demonstrating
        // that even with 100% test coverage, we can miss real-world issues
        int result = calculator.add(a, b);
        assertTrue(result > 0, "Result should be positive but was: " + result);
    }
    
    // Test boundary conditions
    @ParameterizedTest
    @CsvSource({
        "1, 1, 2",
        "2, 2, 4",
        "3, 3, 6",
        "4, 4, 8",
        "5, 5, 10"
    })
    void testAddBoundaryConditions(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }
}
