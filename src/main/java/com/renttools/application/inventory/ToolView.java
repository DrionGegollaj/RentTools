package com.renttools.application.inventory;

/**
 * Të dhënat e një vegle që i kthehen shtresës së prezantimit.
 */
public record ToolView(String id, String name, String category, double dailyPrice,
                       int totalUnits, int unitsInMaintenance) {
}
