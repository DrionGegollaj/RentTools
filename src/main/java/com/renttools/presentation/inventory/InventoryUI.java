package com.renttools.presentation.inventory;

import com.renttools.application.inventory.InventoryService;
import com.renttools.application.inventory.ToolView;
import com.renttools.common.BusinessException;

import java.time.LocalDate;

/**
 * Paneli i stafit për inventarin.
 */
public class InventoryUI {

    private final InventoryService inventoryService;

    public InventoryUI(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public String addTool(String name, String category, double dailyPrice) {
        String id = inventoryService.addTool(name, category, dailyPrice);
        System.out.println("[Inventari] U shtua vegla " + id + ": " + name + " (" + dailyPrice + " €/ditë)");
        return id;
    }

    public String addUnit(String toolId, String serialNumber) {
        String id = inventoryService.addUnit(toolId, serialNumber);
        System.out.println("[Inventari] U shtua njësia " + id + " për veglën " + toolId + " (nr. serik " + serialNumber + ")");
        return id;
    }

    public void showTools() {
        System.out.println("[Inventari] Lista e veglave:");
        for (ToolView t : inventoryService.listTools()) {
            System.out.println("   " + t.id() + " " + t.name() + " | " + t.category() + " | " + t.dailyPrice()
                    + " €/ditë | njësi: " + t.totalUnits() + " | në mirëmbajtje: " + t.unitsInMaintenance());
        }
    }

    public String startMaintenance(String unitId, String description) {
        try {
            String id = inventoryService.startMaintenance(unitId, description, LocalDate.now());
            System.out.println("[Inventari] Njësia " + unitId + " u dërgua në mirëmbajtje (" + id + ")");
            return id;
        } catch (BusinessException e) {
            System.out.println("[Inventari] Gabim: " + e.getMessage());
            return null;
        }
    }

    public void completeMaintenance(String maintenanceId) {
        try {
            inventoryService.completeMaintenance(maintenanceId, LocalDate.now());
            System.out.println("[Inventari] Mirëmbajtja " + maintenanceId + " u përfundua, njësia është sërish e lirë");
        } catch (BusinessException e) {
            System.out.println("[Inventari] Gabim: " + e.getMessage());
        }
    }

    public void showOpenMaintenances() {
        System.out.println("[Inventari] Mirëmbajtjet e hapura:");
        inventoryService.openMaintenances().forEach(m -> System.out.println("   " + m));
    }
}
