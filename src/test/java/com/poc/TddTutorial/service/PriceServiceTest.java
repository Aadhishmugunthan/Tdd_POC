package com.poc.TddTutorial.service;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class PriceServiceTest {
    @Autowired
    private PriceService priceService;

    @Test
    void shouldCalculateTotalWithTax() {
        double total = priceService.calculateTotal(100);
        assertEquals(118, total);
    }
}
