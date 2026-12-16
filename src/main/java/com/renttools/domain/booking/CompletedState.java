package com.renttools.domain.booking;

/**
 * Të gjitha veglat janë kthyer. Gjendje përfundimtare.
 */
public class CompletedState implements ReservationState {

    @Override
    public String name() { return "COMPLETED"; }

    @Override
    public void cancel(Reservation reservation) {
        throw new IllegalStateException("Rezervimi ka përfunduar.");
    }

    @Override
    public void startRental(Reservation reservation) {
        throw new IllegalStateException("Rezervimi ka përfunduar.");
    }

    @Override
    public void complete(Reservation reservation) {
        throw new IllegalStateException("Rezervimi ka përfunduar tashmë.");
    }
}
