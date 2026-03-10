package com.chethana.restaurant_management_system.entity;

import java.sql.Timestamp;

public class Inventory {
    private int inventory_Id;
    private String item_name;
    private int quantity;
    private String unit;
    private Timestamp last_updated;

    public Inventory(){}

    public Inventory(int inventory_Id, String item_name, int quantity, String unit, Timestamp last_updated) {
        this.inventory_Id = inventory_Id;
        this.item_name = item_name;
        this.quantity = quantity;
        this.unit = unit;
        this.last_updated = last_updated;
    }

    public int getInventory_Id() {
        return inventory_Id;
    }

    public void setInventory_Id(int inventory_Id) {
        this.inventory_Id = inventory_Id;
    }

    public String getItem_name() {
        return item_name;
    }

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Timestamp getLast_updated() {
        return last_updated;
    }

    public void setLast_updated(Timestamp last_updated) {
        this.last_updated = last_updated;
    }
}
