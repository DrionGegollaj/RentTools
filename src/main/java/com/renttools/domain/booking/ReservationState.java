package com.renttools.domain.booking;

/**
 * Modeli State: secila gjendje e rezervimit vendos vetë cilat veprime lejohen.
 */
public interface ReservationState {

    String name();

    void cancel(Reservation reservation);

    void startRental(Reservation reservation);

    void complete(Reservation reservation);
}
