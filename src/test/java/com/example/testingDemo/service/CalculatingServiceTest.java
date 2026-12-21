package com.example.testingDemo.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatingServiceTest {

    CalculatingService calculatingService;
    int price;
    int discountPercentage;

    @BeforeEach
    void setUp() {
        calculatingService = new CalculatingService();
    }

    @Test
    void shouldApplyDiscount() {
        //Arrange
        price = 1000;
        discountPercentage = 20;

        //Act
        int actualPrice = calculatingService.calculateFinalPrice(price, discountPercentage);

        //Assert
        assertEquals(800, actualPrice);
    }

    @Test
    void shouldApplyDiscountWhenDiscountIsZero() {
        //Arrange
        price = 1000;
        discountPercentage = 0;

        //Act
        int actualPrice = calculatingService.calculateFinalPrice(price, discountPercentage);

        //Assert
        assertEquals(1000, 1000);
    }

    @Test
    void shouldReturn0WhenDiscountIs100() {
        //Arrange
        price = 1000;
        discountPercentage = 100;

        //Act
        int actualPrice = calculatingService.calculateFinalPrice(price, discountPercentage);

        //Assert
        assertEquals(0, actualPrice);
    }

    @Test
    void shouldThrowExceptionWhenDiscountIsNegative() {
        //Arrange
        price = 1000;
        discountPercentage = -20;

        //Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> calculatingService.calculateFinalPrice(price, discountPercentage));

        assertEquals("Discount cannot be less than 0 or greater than 100", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenDiscountIsGreaterThan100() {
        //Arrange
        price = 1000;
        discountPercentage = 120;

        //Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> calculatingService.calculateFinalPrice(price, discountPercentage));

        assertEquals("Discount cannot be less than 0 or greater than 100", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenPriceIsNegative() {
        //Arrange
        price = -1000;
        discountPercentage = 20;

        //Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> calculatingService.calculateFinalPrice(price, discountPercentage));

        assertEquals("Price cannot be zero or negative", exception.getMessage());
    }
}