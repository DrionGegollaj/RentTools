package com.renttools.presentation.booking;

import com.renttools.application.booking.BookingService;
import com.renttools.application.booking.ReservationDetails;
import com.renttools.common.BusinessException;

import java.time.LocalDate;
import java.util.List;

/**
 * Ndërfaqja e rezervimeve: përdoret nga klienti në portalin online dhe nga stafi në sportel.
 */
public class BookingUI {

    private final BookingService bookingService;

    public BookingUI(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    public String registerCustomer(String firstName, String lastName, String email, String phone) {
        try {
            String id = bookingService.registerCustomer(firstName, lastName, email, phone);
            System.out.println("[Rezervimet] U regjistrua klienti " + id + ": " + firstName + " " + lastName);
            return id;
        } catch (BusinessException e) {
            System.out.println("[Rezervimet] Gabim: " + e.getMessage());
            return null;
        }
    }

    public String reserve(String customerId, List<String> toolIds, LocalDate from, LocalDate to) {
        try {
            String id = bookingService.createReservation(customerId, toolIds, from, to);
            ReservationDetails r = bookingService.getReservation(id);
            System.out.println("[Rezervimet] Rezervimi " + id + " u konfirmua për " + from + " – " + to
                    + ", njësitë " + r.items().stream().map(ReservationDetails.Item::unitId).toList()
                    + ", totali " + r.total() + " €");
            return id;
        } catch (BusinessException e) {
            System.out.println("[Rezervimet] Rezervimi nuk u krijua: " + e.getMessage());
            return null;
        }
    }

    public void cancel(String reservationId) {
        try {
            bookingService.cancelReservation(reservationId);
            System.out.println("[Rezervimet] Rezervimi " + reservationId + " u anulua");
        } catch (BusinessException | IllegalStateException e) {
            System.out.println("[Rezervimet] Anulimi nuk u krye: " + e.getMessage());
        }
    }

    public void show(String reservationId) {
        ReservationDetails r = bookingService.getReservation(reservationId);
        System.out.println("[Rezervimet] " + r.id() + " | klienti " + r.customerId() + " | " + r.from() + " – " + r.to()
                + " | statusi " + r.status() + " | totali " + r.total() + " €");
    }
}
