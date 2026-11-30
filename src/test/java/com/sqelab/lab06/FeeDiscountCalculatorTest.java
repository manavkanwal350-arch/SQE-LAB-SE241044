package com.sqelab.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FeeDiscountCalculatorTest {

    private final FeeDiscountCalculator calculator =
            new FeeDiscountCalculator();

    @Test
    void noDiscountBelow30000() {
        assertEquals(0, calculator.calculateDiscount(29999, false));
    }
}