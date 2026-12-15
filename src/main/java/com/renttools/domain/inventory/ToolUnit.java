package com.renttools.domain.inventory;

import com.renttools.common.BusinessException;

/**
 * Njësia fizike e një vegle, me numrin serik, gjendjen fizike dhe statusin.
 */
public class ToolUnit {

    private final String id;
    private final String toolId;
    private final String serialNumber;
    private UnitCondition condition;
    private UnitStatus status;

    public ToolUnit(String id, String toolId, String serialNumber) {
        this.id = id;
        this.toolId = toolId;
        this.serialNumber = serialNumber;
        this.condition = UnitCondition.GOOD;
        this.status = UnitStatus.AVAILABLE;
    }

    public void markRented() {
        if (status != UnitStatus.AVAILABLE) {
            throw new BusinessException("Njësia " + id + " nuk mund të jepet me qira sepse është " + status + ".");
        }
        status = UnitStatus.RENTED;
    }

    /** Pas kthimit: njësia e dëmtuar shkon në mirëmbajtje, përndryshe bëhet e lirë. */
    public void markReturned(UnitCondition returnedCondition) {
        this.condition = returnedCondition;
        this.status = returnedCondition == UnitCondition.DAMAGED ? UnitStatus.IN_MAINTENANCE : UnitStatus.AVAILABLE;
    }

    public void sendToMaintenance() {
        if (status == UnitStatus.RENTED) {
            throw new BusinessException("Njësia " + id + " është me qira dhe nuk mund të dërgohet në mirëmbajtje.");
        }
        status = UnitStatus.IN_MAINTENANCE;
    }

    public void finishMaintenance() {
        condition = UnitCondition.GOOD;
        status = UnitStatus.AVAILABLE;
    }

    public boolean isInMaintenance() {
        return status == UnitStatus.IN_MAINTENANCE;
    }

    public String getId() { return id; }
    public String getToolId() { return toolId; }
    public String getSerialNumber() { return serialNumber; }
    public UnitCondition getCondition() { return condition; }
    public UnitStatus getStatus() { return status; }
}
