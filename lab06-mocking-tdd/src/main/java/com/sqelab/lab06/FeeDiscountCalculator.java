package com.sqelab.lab06;

public class FeeDiscountCalculator {

    private static final int NO_DISCOUNT = 0;
    private static final int MINIMUM_FEE = 30000;
    private static final int HIGHER_FEE = 60000;
    private static final int STANDARD_RATE = 5;
    private static final int HIGHER_RATE = 10;
    private static final int SIBLING_RATE = 5;

    public int calculateDiscount(int fee, boolean hasSibling) {

        validateFee(fee);

        int rate = NO_DISCOUNT;

        if (fee >= HIGHER_FEE) {
            rate = HIGHER_RATE;
        } else if (fee >= MINIMUM_FEE) {
            rate = STANDARD_RATE;
        }

        if (hasSibling) {
            rate += SIBLING_RATE;
        }

        return (int) ((long) fee * rate / 100);
    }

    private void validateFee(int fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }
    }
}