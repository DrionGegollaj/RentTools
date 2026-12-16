package com.renttools.domain.booking;

/**
 * Rezervimi është krijuar dhe njësitë janë zënë. Mund të anulohet ose të kthehet në qira.
 */
public class ConfirmedState implements ReservationState {

    @Override
    public String name() { return "CONFIRMED"; }

    @Override
    public void cancel(Reservation reservation) {
        reservation.changeState(new CancelledState());
    }

    @Override
    public void startRental(Reservation reservation) {
        reservation.changeState(new ActiveState());
    }

    @Override
    public void complete(Reservation reservation) {
        throw new IllegalStateException("Rezervimi nuk mund të përfundojë pa u marrë veglat.");
    }
}
