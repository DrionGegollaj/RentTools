package com.renttools.presentation.billing;

import com.renttools.application.billing.BillingService;
import com.renttools.application.billing.InvoiceDetails;
import com.renttools.common.BusinessException;
import com.renttools.domain.billing.PaymentMethod;

/**
 * Paneli i stafit për faturat dhe pagesat.
 */
public class BillingUI {

    private final BillingService billingService;

    public BillingUI(BillingService billingService) {
        this.billingService = billingService;
    }

    public void showInvoice(String invoiceId) {
        InvoiceDetails d = billingService.getInvoice(invoiceId);
        System.out.println("[Faturimi] Fatura " + d.id() + " për qiranë " + d.rentalId());
        System.out.println("   Qiraja: " + d.rentalAmount() + " € | Vonesa: " + d.lateFee() + " € | Dëmtimi: "
                + d.damageFee() + " €");
        System.out.println("   Totali: " + d.total() + " € | Paguar: " + d.paid() + " € | Mbetur: " + d.remaining()
                + " € | Statusi: " + d.status());
    }

    public void pay(String invoiceId, double amount, PaymentMethod method) {
        try {
            InvoiceDetails d = billingService.registerPayment(invoiceId, amount, method);
            System.out.println("[Faturimi] U regjistrua pagesa " + amount + " € (" + method + "). Mbetur: "
                    + d.remaining() + " €, statusi: " + d.status());
        } catch (BusinessException e) {
            System.out.println("[Faturimi] Pagesa nuk u pranua: " + e.getMessage());
        }
    }
}
