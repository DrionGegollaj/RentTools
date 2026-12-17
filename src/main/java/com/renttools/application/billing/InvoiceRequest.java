package com.renttools.application.billing;

import java.util.List;

/**
 * Të dhënat që moduli Rental & Returns i dërgon faturimit kur mbyllet një qira.
 */
public record InvoiceRequest(String rentalId, String customerId, List<Line> lines) {

    /** Një rresht për secilën njësi të kthyer. */
    public record Line(double dailyPrice, long plannedDays, long lateDays, boolean damaged) {
    }
}
