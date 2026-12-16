package com.renttools.data.billing;

import com.renttools.common.IdGenerator;
import com.renttools.domain.billing.Payment;

import java.util.ArrayList;
import java.util.List;

public class PaymentRepository {

    private final List<Payment> payments = new ArrayList<>();
    private final IdGenerator ids = new IdGenerator("P");

    public String nextId() { return ids.next(); }
    public void save(Payment payment) { payments.add(payment); }

    public List<Payment> findByInvoice(String invoiceId) {
        return payments.stream().filter(p -> p.getInvoiceId().equals(invoiceId)).toList();
    }
}
