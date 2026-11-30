package com.sqelab.lab06;

public class FeeDiscountCalculator {

    private static final int NO_DISCOUNT = 0;
    private static final int MINIMUM_FEE = 30000;
    private static final int HIGHER_FEE = 60000;
    private static final int STANDARD_RATE = 5;
    private static final int HIGHER_RATE = 10;

    public int calculateDiscount(int fee, boolean hasSibling) {

        if (fee >= HIGHER_FEE) {
            return fee * HIGHER_RATE / 100;
        }

        if (fee >= MINIMUM_FEE) {
            return fee * STANDARD_RATE / 100;
        }

        return NO_DISCOUNT;
    }
}