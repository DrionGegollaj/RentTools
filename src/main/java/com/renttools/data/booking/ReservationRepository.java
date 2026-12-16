package com.renttools.data.booking;

import com.renttools.common.IdGenerator;
import com.renttools.domain.booking.Reservation;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Ruan rezervimet bashkë me artikujt e tyre (kompozim).
 */
public class ReservationRepository {

    private final Map<String, Reservation> reservations = new LinkedHashMap<>();
    private final IdGenerator ids = new IdGenerator("R");

    public String nextId() { return ids.next(); }
    public void save(Reservation reservation) { reservations.put(reservation.getId(), reservation); }
    public Reservation findById(String id) { return reservations.get(id); }

    public List<Reservation> findByCustomer(String customerId) {
        return reservations.values().stream().filter(r -> r.getCustomerId().equals(customerId)).toList();
    }
}
