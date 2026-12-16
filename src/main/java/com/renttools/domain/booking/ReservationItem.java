package com.renttools.domain.booking;

/**
 * Një njësi fizike e përfshirë në rezervim. Nuk ekziston pa rezervimin (kompozim).
 */
public class ReservationItem {

    private final String id;
    private final String toolId;
    private final String unitId;
    private final double dailyPrice;

    ReservationItem(String id, String toolId, String unitId, double dailyPrice) {
        this.id = id;
        this.toolId = toolId;
        this.unitId = unitId;
        this.dailyPrice = dailyPrice;
    }

    /** Atribut i derivuar: çmimi ditor herë numri i ditëve. */
    public double subtotal(long days) {
        return dailyPrice * days;
    }

    public String getId() { return id; }
    public String getToolId() { return toolId; }
    public String getUnitId() { return unitId; }
    public double getDailyPrice() { return dailyPrice; }
}
