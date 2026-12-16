package com.renttools.domain.billing;

/**
 * Për çdo ditë vonesë paguhet një shumë fikse, pavarësisht nga vegla.
 */
public class FixedLateFeeStrategy implements LateFeeStrategy {

    private final double feePerDay;

    public FixedLateFeeStrategy(double feePerDay) {
        this.feePerDay = feePerDay;
    }

    @Override
    public double calculate(long lateDays, double dailyPrice) {
        return lateDays * feePerDay;
    }

    @Override
    public String description() {
        return feePerDay + " € për çdo ditë vonesë";
    }
}
