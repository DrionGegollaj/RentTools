package com.renttools.domain.rental;

import com.renttools.common.BusinessException;
import com.renttools.common.DateRange;
import com.renttools.common.IdGenerator;
import com.renttools.data.rental.RentalRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Rregullat e qirasë dhe të kthimit, si dhe ruajtja e tyre.
 */
public class RentalManager {

    private final RentalRepository rentalRepository;
    private final IdGenerator returnIds = new IdGenerator("RET");

    public RentalManager(RentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    public Rental openRental(String reservationId, String customerId, DateRange plannedPeriod,
                             LocalDate pickupDate, List<RentedItem> items) {
        if (rentalRepository.findByReservation(reservationId) != null) {
            throw new BusinessException("Për rezervimin " + reservationId + " ekziston tashmë një qira.");
        }
        Rental rental = new Rental(rentalRepository.nextId(), reservationId, customerId, plannedPeriod, pickupDate, items);
        rentalRepository.save(rental);
        return rental;
    }

    public Return registerReturn(String rentalId, String reservationItemId, boolean damaged, LocalDate returnDate) {
        Rental rental = find(rentalId);
        Return ret = rental.registerReturn(returnIds.next(), reservationItemId, damaged, returnDate);
        rentalRepository.save(rental);
        return ret;
    }

    public Rental find(String rentalId) {
        Rental rental = rentalRepository.findById(rentalId);
        if (rental == null) {
            throw new BusinessException("Qiraja " + rentalId + " nuk ekziston.");
        }
        return rental;
    }
}
