package com.chethana.restaurant_management_system.bo.custom;

import com.chethana.restaurant_management_system.bo.SuperBO;
import com.chethana.restaurant_management_system.dto.CustomerDTO;
import com.chethana.restaurant_management_system.dto.InventoryDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface InventoryBO extends SuperBO {

    boolean saveInventory(InventoryDTO inventory) throws SQLException, ClassNotFoundException;

    boolean updateInventory(InventoryDTO inventory) throws SQLException, ClassNotFoundException;

    boolean deleteInventory(int id) throws SQLException, ClassNotFoundException;

    ArrayList<InventoryDTO> getAllInventory() throws SQLException, ClassNotFoundException;

    ArrayList<InventoryDTO> searchInventory(String text) throws SQLException, ClassNotFoundException;

    boolean checkItemNameExists(String trim);
}
