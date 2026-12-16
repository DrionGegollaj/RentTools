package com.renttools.domain.booking;

import com.renttools.common.BusinessException;
import com.renttools.common.DateRange;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Rezervimi i një klienti për një periudhë, me një ose më shumë artikuj.
 */
public class Reservation {

    private final String id;
    private final String customerId;
    private final DateRange period;
    private final List<ReservationItem> items = new ArrayList<>();
    private ReservationState state;

    public Reservation(String id, String customerId, DateRange period) {
        this.id = id;
        this.customerId = customerId;
        this.period = period;
        this.state = new ConfirmedState();
    }

    public void addItem(String toolId, String unitId, double dailyPrice) {
        boolean alreadyAdded = items.stream().anyMatch(i -> i.getUnitId().equals(unitId));
        if (alreadyAdded) {
            throw new BusinessException("Njësia " + unitId + " është shtuar tashmë në rezervim.");
        }
        items.add(new ReservationItem(id + "/" + (items.size() + 1), toolId, unitId, dailyPrice));
    }

    public void cancel() { state.cancel(this); }
    public void startRental() { state.startRental(this); }
    public void complete() { state.complete(this); }

    /** Thirret vetëm nga klasat e gjendjeve. */
    void changeState(ReservationState newState) {
        this.state = newState;
    }

    public double total() {
        return items.stream().mapToDouble(i -> i.subtotal(period.days())).sum();
    }

    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public DateRange getPeriod() { return period; }
    public List<ReservationItem> getItems() { return Collections.unmodifiableList(items); }
    public String getStatus() { return state.name(); }
}
