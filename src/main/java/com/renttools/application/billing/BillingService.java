package com.renttools.application.billing;

import com.renttools.domain.billing.Invoice;
import com.renttools.domain.billing.InvoiceManager;
import com.renttools.domain.billing.LateFeeStrategy;
import com.renttools.domain.billing.PaymentMethod;

import java.time.LocalDate;

/**
 * Rastet e përdorimit të faturimit dhe pagesave.
 */
public class BillingService {

    private final InvoiceManager manager;

    public BillingService(InvoiceManager manager) {
        this.manager = manager;
    }

    /** Thirret nga Rental & Returns kur kthehen të gjitha njësitë e qirasë. */
    public String createInvoice(InvoiceRequest request) {
        double rentalAmount = 0, lateFee = 0, damageFee = 0;
        for (InvoiceRequest.Line line : request.lines()) {
            rentalAmount += line.dailyPrice() * line.plannedDays();
            lateFee += manager.lateFee(line.lateDays(), line.dailyPrice());
            damageFee += manager.damageFee(line.damaged(), line.dailyPrice());
        }
        Invoice invoice = manager.createInvoice(request.rentalId(), request.customerId(),
                rentalAmount, lateFee, damageFee, LocalDate.now());
        return invoice.getId();
    }

    public InvoiceDetails registerPayment(String invoiceId, double amount, PaymentMethod method) {
        return toDetails(manager.registerPayment(invoiceId, amount, method, LocalDate.now()));
    }

    public InvoiceDetails getInvoice(String invoiceId) {
        return toDetails(manager.find(invoiceId));
    }

    public void changeLateFeePolicy(LateFeeStrategy strategy) {
        manager.setLateFeeStrategy(strategy);
    }

    public String currentLateFeePolicy() {
        return manager.getLateFeeStrategy().description();
    }

    private InvoiceDetails toDetails(Invoice i) {
        return new InvoiceDetails(i.getId(), i.getRentalId(), i.getRentalAmount(), i.getLateFee(), i.getDamageFee(),
                i.totalAmount(), i.paidAmount(), i.remainingAmount(), i.getStatus().name());
    }
}
