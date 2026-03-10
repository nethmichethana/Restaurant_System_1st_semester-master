package com.chethana.restaurant_management_system.dto;

import java.math.BigDecimal;

public class MenuItemDTO {
    private int menuItemId;
    private String name;
    private String category;
    private String description;
    private BigDecimal price;
    private boolean availability;

    public MenuItemDTO(){}

    public MenuItemDTO(int menuItemId, String name, String category, String description, BigDecimal price, boolean availability) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.category = category;
        this.description = description;
        this.price = price;
        this.availability = availability;
    }

    public MenuItemDTO(int menuItemId, String name, BigDecimal price) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.price = price;
    }

    public int getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(int menuItemId) {
        this.menuItemId = menuItemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean getAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }
}