package com.chethana.restaurant_management_system.view.tdm;

import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;

public class MenuItemTM implements  Comparable<MenuItemTM>{
    private int menuItemId;
    private String name;
    private String category;
    private String description;
    private BigDecimal price;
    private boolean availability;

    public MenuItemTM(){}



    public MenuItemTM(int menuItemId, String name, String category, String description, BigDecimal price, boolean availability) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.category = category;
        this.description = description;
        this.price = price;
        this.availability = availability;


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

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }


    @Override
    public int compareTo(@NotNull MenuItemTM o) {
        return this.name.compareTo(o.name);

    }
}
