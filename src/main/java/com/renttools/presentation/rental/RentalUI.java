package com.renttools.presentation.rental;

import com.renttools.application.rental.RentalService;
import com.renttools.application.rental.ReturnResult;
import com.renttools.common.BusinessException;

import java.time.LocalDate;

/**
 * Paneli i stafit për dorëzimin dhe kthimin e veglave.
 */
public class RentalUI {

    private final RentalService rentalService;

    public RentalUI(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    public String pickUp(String reservationId, LocalDate date) {
        try {
            String id = rentalService.startRental(reservationId, date);
            System.out.println("[Qiraja] Klienti i mori veglat e rezervimit " + reservationId + ". Qiraja " + id + " filloi më " + date);
            return id;
        } catch (BusinessException | IllegalStateException e) {
            System.out.println("[Qiraja] Gabim: " + e.getMessage());
            return null;
        }
    }

    public String returnItem(String rentalId, String reservationItemId, boolean damaged, LocalDate date) {
        try {
            ReturnResult r = rentalService.registerReturn(rentalId, reservationItemId, damaged, date);
            System.out.println("[Qiraja] U kthye artikulli " + reservationItemId + " më " + date
                    + (damaged ? " (I DËMTUAR)" : " (në gjendje të mirë)")
                    + (r.lateDays() > 0 ? ", me " + r.lateDays() + " ditë vonesë" : ", pa vonesë"));
            if (r.rentalCompleted()) {
                System.out.println("[Qiraja] Të gjitha veglat u kthyen. Qiraja u mbyll dhe u krijua fatura " + r.invoiceId());
            }
            return r.invoiceId();
        } catch (BusinessException e) {
            System.out.println("[Qiraja] Gabim: " + e.getMessage());
            return null;
        }
    }

    public void showStatus(String rentalId) {
        System.out.println("[Qiraja] " + rentalId + ": " + rentalService.rentalStatus(rentalId));
    }
}
