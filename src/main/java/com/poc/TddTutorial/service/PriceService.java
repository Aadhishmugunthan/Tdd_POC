package com.poc.TddTutorial.service;


import org.springframework.stereotype.Service;

@Service
public class PriceService {
    public double calculateTotal(double amount) {
        return amount + (amount * 0.18);
    }
}
