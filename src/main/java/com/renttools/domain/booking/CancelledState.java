package com.renttools.domain.booking;

/**
 * Rezervimi është anuluar. Gjendje përfundimtare.
 */
public class CancelledState implements ReservationState {

    @Override
    public String name() { return "CANCELLED"; }

    @Override
    public void cancel(Reservation reservation) {
        throw new IllegalStateException("Rezervimi është anuluar tashmë.");
    }

    @Override
    public void startRental(Reservation reservation) {
        throw new IllegalStateException("Rezervimi i anuluar nuk mund të kthehet në qira.");
    }

    @Override
    public void complete(Reservation reservation) {
        throw new IllegalStateException("Rezervimi i anuluar nuk mund të përfundojë.");
    }
}
