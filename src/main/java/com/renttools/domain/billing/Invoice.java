package com.renttools.domain.billing;

import com.renttools.common.BusinessException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Fatura e një qiraje, me shumën e qirasë, tarifën e vonesës dhe tarifën e dëmtimit.
 */
public class Invoice {

    private final String id;
    private final String rentalId;
    private final String customerId;
    private final LocalDate issueDate;
    private final double rentalAmount;
    private final double lateFee;
    private final double damageFee;
    private final List<Payment> payments = new ArrayList<>();
    private InvoiceStatus status = InvoiceStatus.UNPAID;

    public Invoice(String id, String rentalId, String customerId, LocalDate issueDate,
                   double rentalAmount, double lateFee, double damageFee) {
        this.id = id;
        this.rentalId = rentalId;
        this.customerId = customerId;
        this.issueDate = issueDate;
        this.rentalAmount = rentalAmount;
        this.lateFee = lateFee;
        this.damageFee = damageFee;
    }

    /** Atribut i derivuar: totalAmount = rentalAmount + lateFee + damageFee. */
    public double totalAmount() {
        return rentalAmount + lateFee + damageFee;
    }

    public double paidAmount() {
        return payments.stream().mapToDouble(Payment::getAmount).sum();
    }

    public double remainingAmount() {
        return totalAmount() - paidAmount();
    }

    public void addPayment(Payment payment) {
        if (status == InvoiceStatus.PAID) {
            throw new BusinessException("Fatura " + id + " është paguar tashmë.");
        }
        if (payment.getAmount() > remainingAmount() + 0.001) {
            throw new BusinessException("Shuma e pagesës është më e madhe se borxhi i mbetur (" + remainingAmount() + " €).");
        }
        payments.add(payment);
        status = remainingAmount() <= 0.001 ? InvoiceStatus.PAID : InvoiceStatus.PARTIALLY_PAID;
    }

    public String getId() { return id; }
    public String getRentalId() { return rentalId; }
    public String getCustomerId() { return customerId; }
    public LocalDate getIssueDate() { return issueDate; }
    public double getRentalAmount() { return rentalAmount; }
    public double getLateFee() { return lateFee; }
    public double getDamageFee() { return damageFee; }
    public List<Payment> getPayments() { return Collections.unmodifiableList(payments); }
    public InvoiceStatus getStatus() { return status; }
}
