package com.renttools.data.booking;

import com.renttools.common.IdGenerator;
import com.renttools.domain.booking.Customer;

import java.util.LinkedHashMap;
import java.util.Map;

public class CustomerRepository {

    private final Map<String, Customer> customers = new LinkedHashMap<>();
    private final IdGenerator ids = new IdGenerator("C");

    public String nextId() { return ids.next(); }
    public void save(Customer customer) { customers.put(customer.getId(), customer); }
    public Customer findById(String id) { return customers.get(id); }

    public Customer findByEmail(String email) {
        return customers.values().stream().filter(c -> c.getEmail().equalsIgnoreCase(email)).findFirst().orElse(null);
    }
}
