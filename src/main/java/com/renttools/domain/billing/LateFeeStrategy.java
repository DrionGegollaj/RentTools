package com.renttools.domain.billing;

/**
 * Modeli Strategy: mënyra e llogaritjes së tarifës për vonesë mund të ndërrohet pa ndryshuar faturimin.
 */
public interface LateFeeStrategy {

    double calculate(long lateDays, double dailyPrice);

    String description();
}
