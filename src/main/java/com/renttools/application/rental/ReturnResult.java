package com.renttools.application.rental;

/**
 * Rezultati i regjistrimit të kthimit. invoiceId është i plotësuar vetëm kur kthehet njësia e fundit.
 */
public record ReturnResult(String returnId, long lateDays, boolean damaged, boolean rentalCompleted, String invoiceId) {
}
