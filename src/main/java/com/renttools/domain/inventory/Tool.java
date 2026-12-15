package com.renttools.domain.inventory;

import com.renttools.common.BusinessException;

/**
 * Lloji i veglës, p.sh. "Trapan Bosch". Njësitë fizike janë objekte ToolUnit.
 */
public class Tool {

    private final String id;
    private final String name;
    private final String category;
    private double dailyPrice;

    public Tool(String id, String name, String category, double dailyPrice) {
        if (name == null || name.isBlank()) {
            throw new BusinessException("Emri i veglës është i detyrueshëm.");
        }
        if (dailyPrice <= 0) {
            throw new BusinessException("Çmimi ditor duhet të jetë më i madh se zero.");
        }
        this.id = id;
        this.name = name;
        this.category = category;
        this.dailyPrice = dailyPrice;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getDailyPrice() { return dailyPrice; }
}
