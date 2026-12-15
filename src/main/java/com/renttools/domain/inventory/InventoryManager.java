package com.renttools.domain.inventory;

import com.renttools.common.BusinessException;
import com.renttools.common.DateRange;
import com.renttools.data.inventory.AllocationRepository;
import com.renttools.data.inventory.MaintenanceRepository;
import com.renttools.data.inventory.ToolRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Rregullat e biznesit të inventarit: disponueshmëria, zënia e njësive dhe mirëmbajtja.
 */
public class InventoryManager {

    private final ToolRepository toolRepository;
    private final MaintenanceRepository maintenanceRepository;
    private final AllocationRepository allocationRepository;

    public InventoryManager(ToolRepository toolRepository,
                            MaintenanceRepository maintenanceRepository,
                            AllocationRepository allocationRepository) {
        this.toolRepository = toolRepository;
        this.maintenanceRepository = maintenanceRepository;
        this.allocationRepository = allocationRepository;
    }

    public Tool addTool(String name, String category, double dailyPrice) {
        Tool tool = new Tool(toolRepository.nextToolId(), name, category, dailyPrice);
        toolRepository.saveTool(tool);
        return tool;
    }

    public ToolUnit addUnit(String toolId, String serialNumber) {
        findTool(toolId);
        ToolUnit unit = new ToolUnit(toolRepository.nextUnitId(), toolId, serialNumber);
        toolRepository.saveUnit(unit);
        return unit;
    }

    public Tool findTool(String toolId) {
        Tool tool = toolRepository.findTool(toolId);
        if (tool == null) {
            throw new BusinessException("Vegla " + toolId + " nuk ekziston.");
        }
        return tool;
    }

    public ToolUnit findUnit(String unitId) {
        ToolUnit unit = toolRepository.findUnit(unitId);
        if (unit == null) {
            throw new BusinessException("Njësia " + unitId + " nuk ekziston.");
        }
        return unit;
    }

    public List<Tool> allTools() {
        return toolRepository.findAllTools();
    }

    public List<ToolUnit> unitsOf(String toolId) {
        return toolRepository.findUnitsByTool(toolId);
    }

    /** Njësia është e lirë nëse nuk është në mirëmbajtje dhe nuk ka zënie që mbivendoset me periudhën. */
    public boolean isAvailable(String unitId, DateRange period) {
        ToolUnit unit = findUnit(unitId);
        if (unit.isInMaintenance()) {
            return false;
        }
        return allocationRepository.findByUnit(unitId).stream()
                .noneMatch(a -> a.getPeriod().overlaps(period));
    }

    public List<ToolUnit> findAvailableUnits(String toolId, DateRange period) {
        findTool(toolId);
        return toolRepository.findUnitsByTool(toolId).stream()
                .filter(u -> isAvailable(u.getId(), period))
                .toList();
    }

    /** synchronized: dy rezervime njëkohësisht nuk mund ta zënë të njëjtën njësi. */
    public synchronized void allocate(String unitId, String reservationId, DateRange period) {
        if (!isAvailable(unitId, period)) {
            throw new BusinessException("Njësia " + unitId + " nuk është e lirë për periudhën " + period + ".");
        }
        allocationRepository.save(new UnitAllocation(unitId, reservationId, period));
    }

    public void release(String reservationId) {
        allocationRepository.deleteByReservation(reservationId);
    }

    public void markRented(String unitId) {
        ToolUnit unit = findUnit(unitId);
        unit.markRented();
        toolRepository.saveUnit(unit);
    }

    /** Regjistron kthimin e njësisë; nëse është e dëmtuar hapet automatikisht një mirëmbajtje. */
    public void registerReturn(String unitId, UnitCondition condition, LocalDate date) {
        ToolUnit unit = findUnit(unitId);
        unit.markReturned(condition);
        toolRepository.saveUnit(unit);
        if (condition == UnitCondition.DAMAGED) {
            maintenanceRepository.save(new Maintenance(maintenanceRepository.nextId(), unitId,
                    "Riparim pas kthimit me dëmtim", date));
        }
    }

    public Maintenance startMaintenance(String unitId, String description, LocalDate date) {
        ToolUnit unit = findUnit(unitId);
        unit.sendToMaintenance();
        toolRepository.saveUnit(unit);
        Maintenance maintenance = new Maintenance(maintenanceRepository.nextId(), unitId, description, date);
        maintenanceRepository.save(maintenance);
        return maintenance;
    }

    public void completeMaintenance(String maintenanceId, LocalDate date) {
        Maintenance maintenance = maintenanceRepository.findById(maintenanceId);
        if (maintenance == null) {
            throw new BusinessException("Mirëmbajtja " + maintenanceId + " nuk ekziston.");
        }
        maintenance.complete(date);
        maintenanceRepository.save(maintenance);
        ToolUnit unit = findUnit(maintenance.getUnitId());
        unit.finishMaintenance();
        toolRepository.saveUnit(unit);
    }

    public List<Maintenance> openMaintenances() {
        return maintenanceRepository.findOpen();
    }
}
