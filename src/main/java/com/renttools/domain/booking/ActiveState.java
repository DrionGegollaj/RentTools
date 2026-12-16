package com.renttools.domain.booking;

/**
 * Veglat janë marrë me qira. Rezervimi nuk anulohet më, vetëm përfundon pas kthimit.
 */
public class ActiveState implements ReservationState {

    @Override
    public String name() { return "ACTIVE"; }

    @Override
    public void cancel(Reservation reservation) {
        throw new IllegalStateException("Rezervimi është në qira dhe nuk mund të anulohet.");
    }

    @Override
    public void startRental(Reservation reservation) {
        throw new IllegalStateException("Qiraja për këtë rezervim ka filluar tashmë.");
    }

    @Override
    public void complete(Reservation reservation) {
        reservation.changeState(new CompletedState());
    }
}
