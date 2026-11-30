package com.sqelab.lab06;

public class FeeDiscountCalculator {

    private static final int NO_DISCOUNT = 0;
    private static final int MINIMUM_FEE = 30000;
    private static final int DISCOUNT_RATE = 5;

    public int calculateDiscount(int fee, boolean hasSibling) {

        if (fee >= 60000) {
            return fee * 10 / 100;
        }

        if (fee >= MINIMUM_FEE) {
            return fee * DISCOUNT_RATE / 100;
        }

        return NO_DISCOUNT;
    }
}