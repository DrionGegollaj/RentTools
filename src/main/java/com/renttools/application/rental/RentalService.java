package com.renttools.application.rental;

import com.renttools.application.billing.BillingService;
import com.renttools.application.billing.InvoiceRequest;
import com.renttools.application.booking.BookingService;
import com.renttools.application.booking.ReservationDetails;
import com.renttools.application.inventory.InventoryService;
import com.renttools.common.BusinessException;
import com.renttools.common.DateRange;
import com.renttools.domain.inventory.UnitStatus;
import com.renttools.domain.rental.Rental;
import com.renttools.domain.rental.RentalManager;
import com.renttools.domain.rental.RentedItem;
import com.renttools.domain.rental.Return;

import java.time.LocalDate;
import java.util.List;

/**
 * Rastet e përdorimit të qirasë dhe kthimit.
 * Bashkëpunon me Booking Management, Inventory & Availability dhe Billing & Payments.
 */
public class RentalService {

    private final RentalManager manager;
    private final BookingService bookingService;
    private final InventoryService inventoryService;
    private final BillingService billingService;

    public RentalService(RentalManager manager, BookingService bookingService,
                         InventoryService inventoryService, BillingService billingService) {
        this.manager = manager;
        this.bookingService = bookingService;
        this.inventoryService = inventoryService;
        this.billingService = billingService;
    }

    /** Klienti vjen dhe i merr veglat e rezervuara. */
    public String startRental(String reservationId, LocalDate pickupDate) {
        ReservationDetails reservation = bookingService.getReservation(reservationId);
        if (!reservation.status().equals("CONFIRMED")) {
            throw new BusinessException("Rezervimi " + reservationId + " nuk mund të kthehet në qira (statusi "
                    + reservation.status() + ").");
        }
        List<RentedItem> items = reservation.items().stream()
                .map(i -> new RentedItem(i.itemId(), i.unitId(), i.dailyPrice()))
                .toList();
        Rental rental = manager.openRental(reservationId, reservation.customerId(),
                new DateRange(reservation.from(), reservation.to()), pickupDate, items);
        bookingService.markRented(reservationId);
        for (RentedItem item : items) {
            inventoryService.updateUnitStatus(item.unitId(), UnitStatus.RENTED);
        }
        return rental.getId();
    }

    /** Regjistron kthimin e një njësie. Kur kthehet e fundit, mbyll qiranë dhe krijon faturën. */
    public ReturnResult registerReturn(String rentalId, String reservationItemId, boolean damaged, LocalDate returnDate) {
        Return ret = manager.registerReturn(rentalId, reservationItemId, damaged, returnDate);
        inventoryService.registerReturnedUnit(ret.getUnitId(), damaged, returnDate);

        Rental rental = manager.find(rentalId);
        String invoiceId = null;
        if (rental.allReturned()) {
            bookingService.markCompleted(rental.getReservationId());
            invoiceId = billingService.createInvoice(buildInvoiceRequest(rental));
        }
        return new ReturnResult(ret.getId(), ret.getLateDays(), damaged, rental.allReturned(), invoiceId);
    }

    public String rentalStatus(String rentalId) {
        Rental rental = manager.find(rentalId);
        return rental.getStatus().name() + " (" + rental.getReturns().size() + "/" + rental.getItems().size() + " të kthyera)";
    }

    private InvoiceRequest buildInvoiceRequest(Rental rental) {
        long plannedDays = rental.getPlannedPeriod().days();
        List<InvoiceRequest.Line> lines = rental.getReturns().stream()
                .map(r -> new InvoiceRequest.Line(rental.itemFor(r.getReservationItemId()).dailyPrice(),
                        plannedDays, r.getLateDays(), r.isDamaged()))
                .toList();
        return new InvoiceRequest(rental.getId(), rental.getCustomerId(), lines);
    }
}
