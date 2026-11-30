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

    @Test
    void fivePercentDiscountAt30000() {
        assertEquals(1500, calculator.calculateDiscount(30000, false));
    }

    @Test
    void fivePercentDiscountAt59999() {
        assertEquals(2999, calculator.calculateDiscount(59999, false));
    }

    @Test
    void tenPercentDiscountAt60000() {
        assertEquals(6000, calculator.calculateDiscount(60000, false));
    }

    @Test
    void siblingDiscount() {
        assertEquals(1000, calculator.calculateDiscount(20000, true));
    }

    @Test
    void siblingWithStandardDiscount() {
        assertEquals(3000, calculator.calculateDiscount(30000, true));
    }

    @Test
    void siblingWithHigherDiscount() {
        assertEquals(9000, calculator.calculateDiscount(60000, true));
    }

    @Test
    void negativeFeeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDiscount(-1000, false));
    }
}