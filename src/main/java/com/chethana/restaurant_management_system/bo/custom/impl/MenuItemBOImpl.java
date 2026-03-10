package com.chethana.restaurant_management_system.bo.custom.impl;

import com.chethana.restaurant_management_system.bo.custom.MenuItemBO;
import com.chethana.restaurant_management_system.dao.DAOFactory;
import com.chethana.restaurant_management_system.dao.custom.MenuItemDAO;
import com.chethana.restaurant_management_system.dto.MenuItemDTO;
import com.chethana.restaurant_management_system.entity.MenuItem;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MenuItemBOImpl implements MenuItemBO {

    MenuItemDAO menuDAO = (MenuItemDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.MENU);

    @Override
    public boolean saveMenu(MenuItemDTO menu) throws SQLException, ClassNotFoundException {
        return menuDAO.save(new MenuItem(menu.getMenuItemId(), menu.getName(), menu.getCategory(), menu.getDescription(), menu.getPrice(), menu.getAvailability()));
    }

    @Override
    public boolean updateMenu(MenuItemDTO menu) throws SQLException, ClassNotFoundException {
        return menuDAO.update(new MenuItem(menu.getMenuItemId(), menu.getName(), menu.getCategory(), menu.getDescription(), menu.getPrice(), menu.getAvailability()));
    }

    @Override
    public boolean deleteMenu(int menuItemId) throws SQLException, ClassNotFoundException {
        return menuDAO.delete(menuItemId);
    }

    @Override
    public ArrayList<MenuItemDTO> getAllMenus() throws SQLException, ClassNotFoundException {
        ArrayList<MenuItem> menuItems = menuDAO.getAll();
        ArrayList<MenuItemDTO> menuItemDTOS = new ArrayList<>();
        for (MenuItem menuItem : menuItems) {
            menuItemDTOS.add(new MenuItemDTO(menuItem.getMenuItemId(), menuItem.getName(), menuItem.getCategory(), menuItem.getDescription(), menuItem.getPrice(), menuItem.getAvailability()));
        }
        return menuItemDTOS;
    }

    @Override
    public ArrayList<MenuItemDTO> searchMenuItem(String text) throws SQLException, ClassNotFoundException {
        ArrayList<MenuItem> menuItems = menuDAO.search(text);
        ArrayList<MenuItemDTO> menuItemDTOS = new ArrayList<>();
        for (MenuItem menuItem : menuItems) {
            menuItemDTOS.add(new MenuItemDTO(menuItem.getMenuItemId(), menuItem.getName(), menuItem.getCategory(), menuItem.getDescription(), menuItem.getPrice(), menuItem.getAvailability()));
        }

        return menuItemDTOS;
    }

    @Override
    public String getDistinctCategories() {
        return "";
    }

    @Override
    public List<MenuItemDTO> getMenusByCategory(String category) {
        return List.of();
    }
}
