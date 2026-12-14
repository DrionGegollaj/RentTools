package com.renttools.domain.rental;

import com.renttools.common.BusinessException;
import com.renttools.common.DateRange;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Qiraja që fillon kur klienti i merr veglat e rezervuara.
 */
public class Rental {

    private final String id;
    private final String reservationId;
    private final String customerId;
    private final DateRange plannedPeriod;
    private final LocalDate pickupDate;
    private final List<RentedItem> items;
    private final List<Return> returns = new ArrayList<>();
    private RentalStatus status = RentalStatus.ACTIVE;

    public Rental(String id, String reservationId, String customerId, DateRange plannedPeriod,
                  LocalDate pickupDate, List<RentedItem> items) {
        if (items.isEmpty()) {
            throw new BusinessException("Qiraja duhet të ketë së paku një njësi.");
        }
        this.id = id;
        this.reservationId = reservationId;
        this.customerId = customerId;
        this.plannedPeriod = plannedPeriod;
        this.pickupDate = pickupDate;
        this.items = new ArrayList<>(items);
    }

    /** Regjistron kthimin e një njësie dhe llogarit ditët e vonesës. */
    public Return registerReturn(String returnId, String reservationItemId, boolean damaged, LocalDate returnDate) {
        if (status == RentalStatus.COMPLETED) {
            throw new BusinessException("Qiraja " + id + " është mbyllur.");
        }
        RentedItem item = items.stream().filter(i -> i.reservationItemId().equals(reservationItemId)).findFirst()
                .orElseThrow(() -> new BusinessException("Artikulli " + reservationItemId + " nuk është pjesë e qirasë " + id + "."));
        boolean alreadyReturned = returns.stream().anyMatch(r -> r.getReservationItemId().equals(reservationItemId));
        if (alreadyReturned) {
            throw new BusinessException("Artikulli " + reservationItemId + " është kthyer tashmë.");
        }
        Return ret = new Return(returnId, reservationItemId, item.unitId(), returnDate, damaged, lateDays(returnDate));
        returns.add(ret);
        if (returns.size() == items.size()) {
            status = RentalStatus.COMPLETED;
        }
        return ret;
    }

    public long lateDays(LocalDate returnDate) {
        long late = ChronoUnit.DAYS.between(plannedPeriod.end(), returnDate);
        return Math.max(0, late);
    }

    public boolean allReturned() {
        return status == RentalStatus.COMPLETED;
    }

    public RentedItem itemFor(String reservationItemId) {
        return items.stream().filter(i -> i.reservationItemId().equals(reservationItemId)).findFirst().orElseThrow();
    }

    public String getId() { return id; }
    public String getReservationId() { return reservationId; }
    public String getCustomerId() { return customerId; }
    public DateRange getPlannedPeriod() { return plannedPeriod; }
    public LocalDate getPickupDate() { return pickupDate; }
    public List<RentedItem> getItems() { return Collections.unmodifiableList(items); }
    public List<Return> getReturns() { return Collections.unmodifiableList(returns); }
    public RentalStatus getStatus() { return status; }
}
