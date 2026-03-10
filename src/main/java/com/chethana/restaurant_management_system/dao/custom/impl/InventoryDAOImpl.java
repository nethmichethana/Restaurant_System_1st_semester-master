package com.chethana.restaurant_management_system.dao.custom.impl;

import com.chethana.restaurant_management_system.dao.CRUDUtil;
import com.chethana.restaurant_management_system.dao.custom.InventoryDAO;
import com.chethana.restaurant_management_system.entity.Customer;
import com.chethana.restaurant_management_system.entity.Inventory;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class InventoryDAOImpl implements InventoryDAO {
    @Override
    public ArrayList<Inventory> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rs = CRUDUtil.execute("SELECT * FROM inventory");
        ArrayList<Inventory> inventories = new ArrayList<Inventory>();
        return getInventories(rs, inventories);

    }
    private ArrayList<Inventory> getInventories(ResultSet rs, ArrayList<Inventory> inventories) throws SQLException {
        while (rs.next()) {
            int inventory_Id = rs.getInt("inventory_id");
            String item_name = rs.getString("item_name");
            int quantity = rs.getInt("quantity");
            String unit = rs.getString("unit");
            Timestamp last_updated = rs.getTimestamp("last_updated");
            Inventory inventory = new Inventory(inventory_Id, item_name, quantity, unit, last_updated);
            inventories.add(inventory);
        }
        return inventories;
    }


    @Override
    public boolean save(Inventory inventory) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute(

                "INSERT INTO inventory (inventory_id,item_name,quantity,unit,last_updated) VALUES (?,?,?,?,?)",
                inventory.getInventory_Id(),
                inventory.getItem_name(),
                inventory.getQuantity(),
                inventory.getUnit(),
                inventory.getLast_updated()

        );
    }

    @Override
    public boolean update(Inventory inventory) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute(
                "UPDATE inventory SET inventory_id=?,item_name=?,quantity=?,unit=?,last_updated=? WHERE inventory_id=?",
                inventory.getInventory_Id(),
                inventory.getItem_name(),
                inventory.getQuantity(),
                inventory.getUnit(),
                inventory.getLast_updated(),
                inventory.getInventory_Id()
        );
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM inventory WHERE inventory_id=?", id);
    }

    @Override
    public Inventory find(int id) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public ArrayList<Inventory> findAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public ArrayList<Inventory> search(String text) throws SQLException, ClassNotFoundException {

        ResultSet rst = CRUDUtil.execute(
                "SELECT * FROM inventory WHERE inventory_id LIKE ? OR item_name LIKE ? OR quantity LIKE ? OR unit LIKE ? OR last_updated LIKE ?",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%"
        );

        ArrayList<Inventory> inventories = new ArrayList<>();

        while (rst.next()) {
            inventories.add(
                    new Inventory(
                            rst.getInt("inventory_id"),
                            rst.getString("item_name"),
                            rst.getInt("quantity"),
                            rst.getString("unit"),
                            rst.getTimestamp("last_updated")
                    )
            );
        }

        return inventories;

    }
}
