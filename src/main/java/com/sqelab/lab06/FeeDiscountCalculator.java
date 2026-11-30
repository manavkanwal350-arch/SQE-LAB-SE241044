package com.sqelab.lab06;

public class FeeDiscountCalculator {

    private static final int NO_DISCOUNT = 0;

    public int calculateDiscount(int fee, boolean hasSibling) {

        if (fee >= 30000) {
            return fee * 5 / 100;
        }

        return NO_DISCOUNT;
    }
}