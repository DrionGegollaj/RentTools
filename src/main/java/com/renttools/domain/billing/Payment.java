package com.renttools.domain.billing;

import com.renttools.common.BusinessException;

import java.time.LocalDate;

/**
 * Një pagesë (e plotë ose e pjesshme) për një faturë.
 */
public class Payment {

    private final String id;
    private final String invoiceId;
    private final double amount;
    private final PaymentMethod method;
    private final LocalDate date;

    public Payment(String id, String invoiceId, double amount, PaymentMethod method, LocalDate date) {
        if (amount <= 0) {
            throw new BusinessException("Shuma e pagesës duhet të jetë më e madhe se zero.");
        }
        this.id = id;
        this.invoiceId = invoiceId;
        this.amount = amount;
        this.method = method;
        this.date = date;
    }

    public String getId() { return id; }
    public String getInvoiceId() { return invoiceId; }
    public double getAmount() { return amount; }
    public PaymentMethod getMethod() { return method; }
    public LocalDate getDate() { return date; }
}
