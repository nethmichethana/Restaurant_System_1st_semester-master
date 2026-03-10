package com.chethana.restaurant_management_system.bo.custom.impl;

import com.chethana.restaurant_management_system.bo.custom.InventoryBO;
import com.chethana.restaurant_management_system.dao.DAOFactory;
import com.chethana.restaurant_management_system.dao.custom.CustomerDAO;
import com.chethana.restaurant_management_system.dao.custom.InventoryDAO;
import com.chethana.restaurant_management_system.dto.CustomerDTO;
import com.chethana.restaurant_management_system.dto.InventoryDTO;
import com.chethana.restaurant_management_system.entity.Customer;
import com.chethana.restaurant_management_system.entity.Inventory;

import java.sql.SQLException;
import java.util.ArrayList;

public class InventoryBOImpl implements InventoryBO {

    InventoryDAO inventoryDAO = (InventoryDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVENTORY);

    @Override
    public boolean saveInventory(InventoryDTO inventory) throws SQLException, ClassNotFoundException {
        return inventoryDAO.save(new Inventory(inventory.getInventoryId(), inventory.getItemName(), inventory.getQuantity(), inventory.getUnit(), inventory.getLastUpdated()));
    }

    @Override
    public boolean updateInventory(InventoryDTO inventory) throws SQLException, ClassNotFoundException {
        return inventoryDAO.update(new Inventory(inventory.getInventoryId(), inventory.getItemName(), inventory.getQuantity(), inventory.getUnit(), inventory.getLastUpdated()));
    }

    @Override
    public boolean deleteInventory(int id) throws SQLException, ClassNotFoundException {
        return inventoryDAO.delete(id);
    }

    @Override
    public ArrayList<InventoryDTO> getAllInventory() throws SQLException, ClassNotFoundException {
        ArrayList<Inventory> inventories = inventoryDAO.getAll();
        ArrayList<InventoryDTO> inventoryDTOS = new ArrayList<>();
        for (Inventory inventory : inventories) {
            inventoryDTOS.add(new InventoryDTO(inventory.getInventory_Id(), inventory.getItem_name(), inventory.getQuantity(), inventory.getUnit(), inventory.getLast_updated()));
        }
        return inventoryDTOS;
    }

    @Override
    public ArrayList<InventoryDTO> searchInventory(String text) throws SQLException, ClassNotFoundException {
        ArrayList<Inventory> inventories = inventoryDAO.search(text);
        ArrayList<InventoryDTO> inventoryDTOS = new ArrayList<>();
        for (Inventory inventory : inventories) {
            inventoryDTOS.add(new InventoryDTO(inventory.getInventory_Id(), inventory.getItem_name(), inventory.getQuantity(), inventory.getUnit(), inventory.getLast_updated()));
        }

        return inventoryDTOS;
    }

    @Override
    public boolean checkItemNameExists(String trim) {
        return false;
    }
}
