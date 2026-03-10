package com.chethana.restaurant_management_system.dao.custom.impl;

import com.chethana.restaurant_management_system.dao.CRUDUtil;
import com.chethana.restaurant_management_system.dao.custom.MenuItemDAO;
import com.chethana.restaurant_management_system.entity.MenuItem;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MenuItemDAOImpl implements MenuItemDAO {

    @Override
    public ArrayList<MenuItem> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rs = CRUDUtil.execute("SELECT * FROM menu_item");
        ArrayList<MenuItem> list = new ArrayList<>();
        return getMenuItems(rs, list);
    }

        private ArrayList<MenuItem> getMenuItems(ResultSet rs, ArrayList<MenuItem> list) throws SQLException, ClassNotFoundException {
          while (rs.next()) {
              int menuItemId = rs.getInt("menu_Item_Id");
              String name = rs.getString("name");
              String category = rs.getString("category");
              String description = rs.getString("description");
              BigDecimal price = rs.getBigDecimal("price");
              boolean availability = rs.getBoolean("availability");
              MenuItem menuItem = new MenuItem(menuItemId,name,category,description,price,availability);
              list.add(menuItem);

          }
          return list;
        }


    @Override
    public boolean save(MenuItem menuItem) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("INSERT INTO menu_item (menu_Item_Id,name,category,description,price,availability) VALUES (?,?,?,?,?,?)",
                menuItem.getMenuItemId(),
                menuItem.getName(),
                menuItem.getCategory(),
                menuItem.getDescription(),
                menuItem.getPrice(),
                menuItem.getAvailability());
    }

    @Override
    public boolean update(MenuItem menuItem) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("UPDATE menu_item SET menu_Item_Id=?,name=?,category=?,description=?,price=?,availability=? WHERE menu_Item_Id=?",
                menuItem.getMenuItemId(),
                menuItem.getName(),
                menuItem.getCategory(),
                menuItem.getDescription(),
                menuItem.getPrice(),
                menuItem.getAvailability(),
                menuItem.getMenuItemId());
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM menu_item WHERE menu_Item_Id=?", id);
    }

    @Override
    public MenuItem find(int id) throws SQLException, ClassNotFoundException {
        ResultSet rs = CRUDUtil.execute("SELECT * FROM menu_item WHERE menu_Item_Id=?", id);
        if(rs.next()) {
            return new MenuItem(
            rs.getInt("menu_Item_Id"),
            rs.getString("name"),
             rs.getString("category"),
            rs.getString("description"),
            rs.getBigDecimal("price"),
           rs.getBoolean("availability")
            );
        }
        return null;
    }

    @Override
    public ArrayList<MenuItem> findAll() throws SQLException, ClassNotFoundException {
        ResultSet rs = CRUDUtil.execute("SELECT * FROM menu_item");
        ArrayList<MenuItem> menuItems = new ArrayList<>();
        return getMenuItems(rs, menuItems);
    }

    @Override
    public ArrayList<MenuItem> search(String text) throws SQLException, ClassNotFoundException {

        ResultSet rst = CRUDUtil.execute(
                "SELECT * FROM menu_item WHERE menu_Item_Id LIKE ? OR name LIKE ? OR category LIKE ? OR description LIKE ? OR price LIKE ? OR availability LIKE ?",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%"
        );

        ArrayList<MenuItem> menuItemList = new ArrayList<>();

        while (rst.next()) {
            menuItemList.add(
                    new MenuItem(
                            rst.getInt("menu_Item_Id"),
                            rst.getString("name"),
                            rst.getString("category"),
                            rst.getString("description"),
                            rst.getBigDecimal("price"),
                            rst.getBoolean("availability")
                    )
            );
        }

        return menuItemList;

    }
}
