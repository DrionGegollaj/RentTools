package com.renttools.domain.rental;

import java.time.LocalDate;

/**
 * Kthimi i një njësie: data, gjendja dhe ditët e vonesës.
 */
public class Return {

    private final String id;
    private final String reservationItemId;
    private final String unitId;
    private final LocalDate returnDate;
    private final boolean damaged;
    private final long lateDays;

    public Return(String id, String reservationItemId, String unitId, LocalDate returnDate,
                  boolean damaged, long lateDays) {
        this.id = id;
        this.reservationItemId = reservationItemId;
        this.unitId = unitId;
        this.returnDate = returnDate;
        this.damaged = damaged;
        this.lateDays = lateDays;
    }

    public String getId() { return id; }
    public String getReservationItemId() { return reservationItemId; }
    public String getUnitId() { return unitId; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isDamaged() { return damaged; }
    public long getLateDays() { return lateDays; }
}
