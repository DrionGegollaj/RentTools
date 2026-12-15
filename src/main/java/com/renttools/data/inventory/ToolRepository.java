package com.renttools.data.inventory;

import com.renttools.common.IdGenerator;
import com.renttools.domain.inventory.Tool;
import com.renttools.domain.inventory.ToolUnit;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Ruan veglat dhe njësitë e tyre fizike (në memorie).
 */
public class ToolRepository {

    private final Map<String, Tool> tools = new LinkedHashMap<>();
    private final Map<String, ToolUnit> units = new LinkedHashMap<>();
    private final IdGenerator toolIds = new IdGenerator("T");
    private final IdGenerator unitIds = new IdGenerator("U");

    public String nextToolId() { return toolIds.next(); }
    public String nextUnitId() { return unitIds.next(); }

    public void saveTool(Tool tool) { tools.put(tool.getId(), tool); }
    public Tool findTool(String id) { return tools.get(id); }
    public List<Tool> findAllTools() { return new ArrayList<>(tools.values()); }

    public void saveUnit(ToolUnit unit) { units.put(unit.getId(), unit); }
    public ToolUnit findUnit(String id) { return units.get(id); }

    public List<ToolUnit> findUnitsByTool(String toolId) {
        return units.values().stream().filter(u -> u.getToolId().equals(toolId)).toList();
    }
}
