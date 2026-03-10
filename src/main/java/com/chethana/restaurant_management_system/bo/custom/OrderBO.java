package com.chethana.restaurant_management_system.bo.custom;

import com.chethana.restaurant_management_system.bo.SuperBO;
import com.chethana.restaurant_management_system.dto.*;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public interface OrderBO extends SuperBO {
    boolean saveOrder(OrderDTO orderDTO) throws SQLException, ClassNotFoundException ;
    boolean updateOrder(OrderDTO orderDTO) throws SQLException, ClassNotFoundException;
    boolean deleteOrder(int id) throws SQLException, ClassNotFoundException;
    List<String> getDistinctStatus() throws SQLException,ClassNotFoundException;
    int getTotalOrdersCount() throws SQLException,ClassNotFoundException;
    int getOrdersCountByStatus(String completed) throws SQLException,ClassNotFoundException;
    BigDecimal getTodayRevenue() throws SQLException,ClassNotFoundException;
    List<CustomerDTO> getAllCustomersForCombo() throws SQLException,ClassNotFoundException;
    List<StaffDTO> getAllWaitersForCombo() throws SQLException,ClassNotFoundException;
    List<MenuItemDTO> getAllMenuItemsForCombo() throws SQLException,ClassNotFoundException;
    List<OrderDTO> getOrdersByDate(LocalDate date) throws SQLException, ClassNotFoundException;
    List<OrderDTO> getOrdersByStatus(String status) throws SQLException, ClassNotFoundException;
    boolean updateOrderStatus(int orderId, String cancelled) throws SQLException, ClassNotFoundException;
    OrderItemDTO getOrderItems(int orderId);
    List<OrderDTO> searchOrders(String search) throws SQLException, ClassNotFoundException;
    List<OrderDTO> getAllOrders() throws SQLException, ClassNotFoundException;
    ArrayList<OrderDTO> getAll() throws SQLException, ClassNotFoundException;
}
