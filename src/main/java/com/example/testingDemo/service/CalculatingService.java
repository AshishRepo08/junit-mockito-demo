package com.example.testingDemo.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatingService {

    public int calculateFinalPrice(int price, int discountPercentage) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be zero or negative");
        }

        if(discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount cannot be less than 0 or greater than 100");
        }

        return price - (price * discountPercentage / 100);
    }


}
