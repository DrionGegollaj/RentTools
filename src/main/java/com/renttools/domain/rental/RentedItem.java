package com.renttools.domain.rental;

/**
 * Një njësi që është marrë me qira (kopje e të dhënave nga artikulli i rezervimit).
 */
public record RentedItem(String reservationItemId, String unitId, double dailyPrice) {
}
