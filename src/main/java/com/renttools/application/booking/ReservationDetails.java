package com.renttools.application.booking;

import java.time.LocalDate;
import java.util.List;

/**
 * Të dhënat e rezervimit që u jepen shtresës së prezantimit dhe modulit Rental & Returns.
 */
public record ReservationDetails(String id, String customerId, LocalDate from, LocalDate to,
                                 String status, double total, List<Item> items) {

    public record Item(String itemId, String toolId, String unitId, double dailyPrice) {
    }
}
