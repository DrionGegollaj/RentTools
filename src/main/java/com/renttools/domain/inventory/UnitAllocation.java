package com.renttools.domain.inventory;

import com.renttools.common.DateRange;

/**
 * Shënon që një njësi është e zënë nga një rezervim për një periudhë.
 * Me këtë moduli Inventory e di disponueshmërinë pa i lexuar rezervimet e modulit Booking.
 */
public class UnitAllocation {

    private final String unitId;
    private final String reservationId;
    private final DateRange period;

    public UnitAllocation(String unitId, String reservationId, DateRange period) {
        this.unitId = unitId;
        this.reservationId = reservationId;
        this.period = period;
    }

    public String getUnitId() { return unitId; }
    public String getReservationId() { return reservationId; }
    public DateRange getPeriod() { return period; }
}
