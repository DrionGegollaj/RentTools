package com.renttools.application.booking;

import com.renttools.application.inventory.AvailabilityService;
import com.renttools.common.BusinessException;
import com.renttools.common.DateRange;
import com.renttools.domain.booking.Reservation;
import com.renttools.domain.booking.ReservationManager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Rastet e përdorimit të rezervimeve. Përdor AvailabilityService të modulit Inventory & Availability.
 */
public class BookingService {

    private final ReservationManager manager;
    private final AvailabilityService availabilityService;

    public BookingService(ReservationManager manager, AvailabilityService availabilityService) {
        this.manager = manager;
        this.availabilityService = availabilityService;
    }

    public String registerCustomer(String firstName, String lastName, String email, String phone) {
        return manager.registerCustomer(firstName, lastName, email, phone).getId();
    }

    /**
     * Krijon rezervim me nga një njësi për secilën vegël të zgjedhur.
     * Nëse ndonjë vegël nuk ka njësi të lirë, rezervimi nuk krijohet.
     */
    public String createReservation(String customerId, List<String> toolIds, LocalDate from, LocalDate to) {
        if (toolIds == null || toolIds.isEmpty()) {
            throw new BusinessException("Zgjidhni së paku një vegël.");
        }
        DateRange period = new DateRange(from, to);
        Reservation reservation = manager.newReservation(customerId, period);

        List<String> chosenUnits = new ArrayList<>();
        for (String toolId : toolIds) {
            String unitId = availabilityService.findAvailableUnits(toolId, from, to).stream()
                    .filter(u -> !chosenUnits.contains(u))
                    .findFirst()
                    .orElseThrow(() -> new BusinessException(
                            "Vegla " + toolId + " nuk ka njësi të lirë për periudhën " + period + "."));
            chosenUnits.add(unitId);
            reservation.addItem(toolId, unitId, availabilityService.getDailyPrice(toolId));
        }

        for (String unitId : chosenUnits) {
            availabilityService.reserveUnit(unitId, reservation.getId(), from, to);
        }
        manager.save(reservation);
        return reservation.getId();
    }

    public void cancelReservation(String reservationId) {
        manager.cancel(reservationId);
        availabilityService.releaseReservation(reservationId);
    }

    public ReservationDetails getReservation(String reservationId) {
        Reservation r = manager.find(reservationId);
        List<ReservationDetails.Item> items = r.getItems().stream()
                .map(i -> new ReservationDetails.Item(i.getId(), i.getToolId(), i.getUnitId(), i.getDailyPrice()))
                .toList();
        return new ReservationDetails(r.getId(), r.getCustomerId(), r.getPeriod().start(), r.getPeriod().end(),
                r.getStatus(), r.total(), items);
    }

    /** Thirret nga Rental & Returns kur veglat merren me qira. */
    public void markRented(String reservationId) {
        manager.startRental(reservationId);
    }

    /** Thirret nga Rental & Returns kur kthehen të gjitha veglat. */
    public void markCompleted(String reservationId) {
        manager.complete(reservationId);
    }
}
