package com.renttools.domain.booking;

import com.renttools.common.BusinessException;
import com.renttools.common.DateRange;
import com.renttools.data.booking.CustomerRepository;
import com.renttools.data.booking.ReservationRepository;

/**
 * Rregullat e biznesit për klientët dhe rezervimet, si dhe ruajtja e tyre.
 */
public class ReservationManager {

    private final CustomerRepository customerRepository;
    private final ReservationRepository reservationRepository;

    public ReservationManager(CustomerRepository customerRepository, ReservationRepository reservationRepository) {
        this.customerRepository = customerRepository;
        this.reservationRepository = reservationRepository;
    }

    public Customer registerCustomer(String firstName, String lastName, String email, String phone) {
        if (customerRepository.findByEmail(email) != null) {
            throw new BusinessException("Ekziston tashmë një klient me email-in " + email + ".");
        }
        Customer customer = new Customer(customerRepository.nextId(), firstName, lastName, email, phone);
        customerRepository.save(customer);
        return customer;
    }

    public Customer findCustomer(String customerId) {
        Customer customer = customerRepository.findById(customerId);
        if (customer == null) {
            throw new BusinessException("Klienti " + customerId + " nuk ekziston.");
        }
        return customer;
    }

    public Reservation newReservation(String customerId, DateRange period) {
        findCustomer(customerId);
        return new Reservation(reservationRepository.nextId(), customerId, period);
    }

    public void save(Reservation reservation) {
        if (reservation.getItems().isEmpty()) {
            throw new BusinessException("Rezervimi duhet të ketë së paku një artikull.");
        }
        reservationRepository.save(reservation);
    }

    public Reservation find(String reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId);
        if (reservation == null) {
            throw new BusinessException("Rezervimi " + reservationId + " nuk ekziston.");
        }
        return reservation;
    }

    public void cancel(String reservationId) {
        Reservation reservation = find(reservationId);
        reservation.cancel();
        reservationRepository.save(reservation);
    }

    public void startRental(String reservationId) {
        Reservation reservation = find(reservationId);
        reservation.startRental();
        reservationRepository.save(reservation);
    }

    public void complete(String reservationId) {
        Reservation reservation = find(reservationId);
        reservation.complete();
        reservationRepository.save(reservation);
    }
}
