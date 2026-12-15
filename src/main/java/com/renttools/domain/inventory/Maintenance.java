package com.renttools.domain.inventory;

import com.renttools.common.BusinessException;

import java.time.LocalDate;

/**
 * Një mirëmbajtje ose riparim i një njësie fizike.
 */
public class Maintenance {

    private final String id;
    private final String unitId;
    private final String description;
    private final LocalDate startDate;
    private LocalDate endDate;

    public Maintenance(String id, String unitId, String description, LocalDate startDate) {
        this.id = id;
        this.unitId = unitId;
        this.description = description;
        this.startDate = startDate;
    }

    public void complete(LocalDate date) {
        if (!isOpen()) {
            throw new BusinessException("Mirëmbajtja " + id + " është mbyllur tashmë.");
        }
        this.endDate = date;
    }

    public boolean isOpen() {
        return endDate == null;
    }

    public String getId() { return id; }
    public String getUnitId() { return unitId; }
    public String getDescription() { return description; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
}
