package com.renttools.application.inventory;

import com.renttools.common.DateRange;
import com.renttools.domain.inventory.InventoryManager;
import com.renttools.domain.inventory.ToolUnit;

import java.time.LocalDate;
import java.util.List;

/**
 * Shërbimet e disponueshmërisë që i përdor moduli Booking Management.
 */
public class AvailabilityService {

    private final InventoryManager manager;

    public AvailabilityService(InventoryManager manager) {
        this.manager = manager;
    }

    public boolean isAvailable(String unitId, LocalDate from, LocalDate to) {
        return manager.isAvailable(unitId, new DateRange(from, to));
    }

    public List<String> findAvailableUnits(String toolId, LocalDate from, LocalDate to) {
        return manager.findAvailableUnits(toolId, new DateRange(from, to)).stream()
                .map(ToolUnit::getId)
                .toList();
    }

    public void reserveUnit(String unitId, String reservationId, LocalDate from, LocalDate to) {
        manager.allocate(unitId, reservationId, new DateRange(from, to));
    }

    public void releaseReservation(String reservationId) {
        manager.release(reservationId);
    }

    public double getDailyPrice(String toolId) {
        return manager.findTool(toolId).getDailyPrice();
    }
}
