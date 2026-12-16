package com.renttools.domain.billing;

import com.renttools.common.BusinessException;
import com.renttools.data.billing.InvoiceRepository;
import com.renttools.data.billing.PaymentRepository;

import java.time.LocalDate;

/**
 * Rregullat e faturimit: llogaritja e tarifave dhe regjistrimi i pagesave.
 */
public class InvoiceManager {

    /** Tarifa e dëmtimit për një njësi = 5 herë çmimi ditor i saj. */
    public static final double DAMAGE_FEE_MULTIPLIER = 5;

    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;
    private LateFeeStrategy lateFeeStrategy;

    public InvoiceManager(InvoiceRepository invoiceRepository, PaymentRepository paymentRepository,
                          LateFeeStrategy lateFeeStrategy) {
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
        this.lateFeeStrategy = lateFeeStrategy;
    }

    public void setLateFeeStrategy(LateFeeStrategy lateFeeStrategy) {
        this.lateFeeStrategy = lateFeeStrategy;
    }

    public LateFeeStrategy getLateFeeStrategy() {
        return lateFeeStrategy;
    }

    public double lateFee(long lateDays, double dailyPrice) {
        return lateDays > 0 ? lateFeeStrategy.calculate(lateDays, dailyPrice) : 0;
    }

    public double damageFee(boolean damaged, double dailyPrice) {
        return damaged ? DAMAGE_FEE_MULTIPLIER * dailyPrice : 0;
    }

    public Invoice createInvoice(String rentalId, String customerId, double rentalAmount,
                                 double lateFee, double damageFee, LocalDate date) {
        if (invoiceRepository.findByRental(rentalId) != null) {
            throw new BusinessException("Qiraja " + rentalId + " e ka tashmë një faturë.");
        }
        Invoice invoice = new Invoice(invoiceRepository.nextId(), rentalId, customerId, date,
                rentalAmount, lateFee, damageFee);
        invoiceRepository.save(invoice);
        return invoice;
    }

    public Invoice registerPayment(String invoiceId, double amount, PaymentMethod method, LocalDate date) {
        Invoice invoice = find(invoiceId);
        Payment payment = new Payment(paymentRepository.nextId(), invoiceId, amount, method, date);
        invoice.addPayment(payment);
        paymentRepository.save(payment);
        invoiceRepository.save(invoice);
        return invoice;
    }

    public Invoice find(String invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId);
        if (invoice == null) {
            throw new BusinessException("Fatura " + invoiceId + " nuk ekziston.");
        }
        return invoice;
    }
}
