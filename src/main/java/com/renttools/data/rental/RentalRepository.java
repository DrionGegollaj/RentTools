package com.renttools.data.rental;

import com.renttools.common.IdGenerator;
import com.renttools.domain.rental.Rental;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Ruan qiratë bashkë me kthimet e tyre.
 */
public class RentalRepository {

    private final Map<String, Rental> rentals = new LinkedHashMap<>();
    private final IdGenerator ids = new IdGenerator("RN");

    public String nextId() { return ids.next(); }
    public void save(Rental rental) { rentals.put(rental.getId(), rental); }
    public Rental findById(String id) { return rentals.get(id); }

    public Rental findByReservation(String reservationId) {
        return rentals.values().stream().filter(r -> r.getReservationId().equals(reservationId)).findFirst().orElse(null);
    }
}
