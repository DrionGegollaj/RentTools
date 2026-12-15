package com.renttools.data.inventory;

import com.renttools.common.IdGenerator;
import com.renttools.domain.inventory.Maintenance;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MaintenanceRepository {

    private final Map<String, Maintenance> maintenances = new LinkedHashMap<>();
    private final IdGenerator ids = new IdGenerator("M");

    public String nextId() { return ids.next(); }
    public void save(Maintenance maintenance) { maintenances.put(maintenance.getId(), maintenance); }
    public Maintenance findById(String id) { return maintenances.get(id); }

    public List<Maintenance> findOpen() {
        return maintenances.values().stream().filter(Maintenance::isOpen).toList();
    }
}
