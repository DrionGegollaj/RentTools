package com.renttools.domain.billing;

/**
 * Për çdo ditë vonesë paguhet çmimi ditor i veglës, i rritur me një koeficient (p.sh. 1.5).
 */
public class DailyRateLateFeeStrategy implements LateFeeStrategy {

    private final double multiplier;

    public DailyRateLateFeeStrategy(double multiplier) {
        this.multiplier = multiplier;
    }

    @Override
    public double calculate(long lateDays, double dailyPrice) {
        return lateDays * dailyPrice * multiplier;
    }

    @Override
    public String description() {
        return "çmimi ditor × " + multiplier + " për çdo ditë vonesë";
    }
}
