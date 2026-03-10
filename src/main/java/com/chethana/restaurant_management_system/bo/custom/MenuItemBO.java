package com.chethana.restaurant_management_system.bo.custom;

import com.chethana.restaurant_management_system.bo.SuperBO;
import com.chethana.restaurant_management_system.dto.MenuItemDTO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface MenuItemBO extends SuperBO {

    boolean saveMenu(MenuItemDTO menu) throws SQLException, ClassNotFoundException;

    boolean updateMenu(MenuItemDTO menu) throws SQLException, ClassNotFoundException;

    boolean deleteMenu(int menuItemId) throws SQLException, ClassNotFoundException;

    ArrayList<MenuItemDTO> getAllMenus() throws SQLException, ClassNotFoundException;

    ArrayList<MenuItemDTO> searchMenuItem(String text) throws SQLException, ClassNotFoundException;

    String getDistinctCategories();

    List<MenuItemDTO> getMenusByCategory(String category);
}
