package com.renttools.data.inventory;

import com.renttools.domain.inventory.UnitAllocation;

import java.util.ArrayList;
import java.util.List;

public class AllocationRepository {

    private final List<UnitAllocation> allocations = new ArrayList<>();

    public void save(UnitAllocation allocation) { allocations.add(allocation); }

    public List<UnitAllocation> findByUnit(String unitId) {
        return allocations.stream().filter(a -> a.getUnitId().equals(unitId)).toList();
    }

    public void deleteByReservation(String reservationId) {
        allocations.removeIf(a -> a.getReservationId().equals(reservationId));
    }
}
