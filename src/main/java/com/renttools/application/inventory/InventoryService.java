package com.renttools.application.inventory;

import com.renttools.domain.inventory.InventoryManager;
import com.renttools.domain.inventory.Maintenance;
import com.renttools.domain.inventory.Tool;
import com.renttools.domain.inventory.ToolUnit;
import com.renttools.domain.inventory.UnitCondition;
import com.renttools.domain.inventory.UnitStatus;

import java.time.LocalDate;
import java.util.List;

/**
 * Rastet e përdorimit të inventarit: veglat, njësitë, statusi dhe mirëmbajtja.
 */
public class InventoryService {

    private final InventoryManager manager;

    public InventoryService(InventoryManager manager) {
        this.manager = manager;
    }

    public String addTool(String name, String category, double dailyPrice) {
        return manager.addTool(name, category, dailyPrice).getId();
    }

    public String addUnit(String toolId, String serialNumber) {
        return manager.addUnit(toolId, serialNumber).getId();
    }

    public List<ToolView> listTools() {
        return manager.allTools().stream().map(this::toView).toList();
    }

    /** Përdoret nga moduli Rental & Returns kur veglat merren me qira. */
    public void updateUnitStatus(String unitId, UnitStatus status) {
        if (status == UnitStatus.RENTED) {
            manager.markRented(unitId);
        } else if (status == UnitStatus.IN_MAINTENANCE) {
            manager.startMaintenance(unitId, "Dërguar në mirëmbajtje", LocalDate.now());
        } else {
            manager.registerReturn(unitId, UnitCondition.GOOD, LocalDate.now());
        }
    }

    /** Përdoret nga moduli Rental & Returns kur njësia kthehet. */
    public void registerReturnedUnit(String unitId, boolean damaged, LocalDate date) {
        manager.registerReturn(unitId, damaged ? UnitCondition.DAMAGED : UnitCondition.GOOD, date);
    }

    public String startMaintenance(String unitId, String description, LocalDate date) {
        return manager.startMaintenance(unitId, description, date).getId();
    }

    public void completeMaintenance(String maintenanceId, LocalDate date) {
        manager.completeMaintenance(maintenanceId, date);
    }

    public List<String> openMaintenances() {
        return manager.openMaintenances().stream()
                .map(m -> m.getId() + " (njësia " + m.getUnitId() + "): " + m.getDescription())
                .toList();
    }

    private ToolView toView(Tool tool) {
        List<ToolUnit> units = manager.unitsOf(tool.getId());
        int inMaintenance = (int) units.stream().filter(ToolUnit::isInMaintenance).count();
        return new ToolView(tool.getId(), tool.getName(), tool.getCategory(), tool.getDailyPrice(),
                units.size(), inMaintenance);
    }
}
