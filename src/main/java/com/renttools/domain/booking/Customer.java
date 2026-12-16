package com.renttools.domain.booking;

import com.renttools.common.BusinessException;

/**
 * Klienti që rezervon vegla, online ose në sportel.
 */
public class Customer {

    private final String id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String phone;

    public Customer(String id, String firstName, String lastName, String email, String phone) {
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()) {
            throw new BusinessException("Emri dhe mbiemri i klientit janë të detyrueshëm.");
        }
        if (email == null || !email.contains("@")) {
            throw new BusinessException("Email-i i klientit nuk është i vlefshëm.");
        }
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public String fullName() {
        return firstName + " " + lastName;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
