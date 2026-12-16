package com.renttools.data.billing;

import com.renttools.common.IdGenerator;
import com.renttools.domain.billing.Invoice;

import java.util.LinkedHashMap;
import java.util.Map;

public class InvoiceRepository {

    private final Map<String, Invoice> invoices = new LinkedHashMap<>();
    private final IdGenerator ids = new IdGenerator("INV");

    public String nextId() { return ids.next(); }
    public void save(Invoice invoice) { invoices.put(invoice.getId(), invoice); }
    public Invoice findById(String id) { return invoices.get(id); }

    public Invoice findByRental(String rentalId) {
        return invoices.values().stream().filter(i -> i.getRentalId().equals(rentalId)).findFirst().orElse(null);
    }
}
