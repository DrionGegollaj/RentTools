package com.renttools.application.billing;

/**
 * Pamja e faturës për shtresën e prezantimit.
 */
public record InvoiceDetails(String id, String rentalId, double rentalAmount, double lateFee, double damageFee,
                             double total, double paid, double remaining, String status) {
}
