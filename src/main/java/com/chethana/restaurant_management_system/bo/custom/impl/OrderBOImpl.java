package com.chethana.restaurant_management_system.bo.custom.impl;

import com.chethana.restaurant_management_system.bo.custom.OrderBO;
import com.chethana.restaurant_management_system.dao.DAOFactory;
import com.chethana.restaurant_management_system.dao.custom.CustomerDAO;
import com.chethana.restaurant_management_system.dao.custom.MenuItemDAO;
import com.chethana.restaurant_management_system.dao.custom.OrderDAO;
import com.chethana.restaurant_management_system.dao.custom.StaffDAO;
import com.chethana.restaurant_management_system.dto.*;
import com.chethana.restaurant_management_system.entity.Order;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderBOImpl implements OrderBO {

    private final OrderDAO orderDAO = (OrderDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.ORDER);

    @Override
    public boolean saveOrder(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
        Order order = new Order(
                orderDTO.getCustomerId(),
                orderDTO.getStaffId(),
                orderDTO.getTotalAmount(),
                orderDTO.getStatus(),
                orderDTO.getPaymentMethod(),
                orderDTO.getNotes()
        );
        return orderDAO.save(order);
    }

    @Override
    public boolean updateOrder(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
        Order order = new Order(orderDTO.getStatus(), orderDTO.getOrderId());
        return orderDAO.update(order);
    }

    @Override
    public boolean deleteOrder(int id) throws SQLException, ClassNotFoundException {
        return orderDAO.delete(id);
    }

    @Override
    public List<String> getDistinctStatus() throws SQLException, ClassNotFoundException {

        List<String> statusList = new ArrayList<>();
        statusList.add("Pending");
        statusList.add("Confirmed");
        statusList.add("Cancelled");
        statusList.add("Completed");
        return statusList;
    }

    @Override
    public int getTotalOrdersCount() throws SQLException, ClassNotFoundException {
        return orderDAO.getAll().size();
    }

    @Override
    public int getOrdersCountByStatus(String status) throws SQLException, ClassNotFoundException {
        int count = 0;
        for (Order order : orderDAO.getAll()) {
            if (order.getStatus().equalsIgnoreCase(status)) count++;
        }
        return count;
    }

    @Override
    public BigDecimal getTodayRevenue() throws SQLException, ClassNotFoundException {
        BigDecimal total = BigDecimal.ZERO;
        LocalDate today = LocalDate.now();
        for (Order order : orderDAO.getAll()) {
            if (order.getOrderTime().toLocalDate().isEqual(today)) {
                total = total.add(order.getTotalAmount());
            }
        }
        return total;
    }
    @Override
    public List<CustomerDTO> getAllCustomersForCombo() throws SQLException, ClassNotFoundException {
        List<CustomerDTO> list = new ArrayList<>();
        var customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);
        for (var c : customerDAO.getAll()) {
            list.add(new CustomerDTO(c.getCustomerId(), c.getName(), c.getContact(), c.getEmail()));
        }
        return  list;
    }

    @Override
    public List<StaffDTO> getAllWaitersForCombo() throws SQLException, ClassNotFoundException {
        List<StaffDTO> list = new ArrayList<>();
        var staffDAO = (StaffDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.STAFF);
        for (var s : staffDAO.getAll()) {
            if ("WAITER".equalsIgnoreCase(s.getRole())) {
                list.add(new StaffDTO(s.getStaffId(), s.getName(), s.getRole()));
            }
        }
        return list;
    }

    @Override
    public List<MenuItemDTO> getAllMenuItemsForCombo() throws SQLException, ClassNotFoundException {
        List<MenuItemDTO> list = new ArrayList<>();
        var menuDAO = (MenuItemDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.MENU);
        for (var m : menuDAO.getAll()) {
            list.add(new MenuItemDTO(m.getMenuItemId(), m.getName(), m.getPrice()));
        }
        return list;
    }

    @Override
    public List<OrderDTO> getOrdersByDate(LocalDate date) throws SQLException, ClassNotFoundException {
        List<OrderDTO> list = new ArrayList<>();
        for (Order order : orderDAO.getAll()) {
            if (order.getOrderTime().toLocalDate().isEqual(date)) {
                list.add(convertToDTO(order));
            }
        }
        return list;
    }

    @Override
    public List<OrderDTO> getOrdersByStatus(String status) throws SQLException, ClassNotFoundException {
        List<OrderDTO> list = new ArrayList<>();
        for (Order order : orderDAO.getAll()) {
            if (order.getStatus().equalsIgnoreCase(status)) {
                list.add(convertToDTO(order));
            }
        }
        return list;
    }

    @Override
    public boolean updateOrderStatus(int orderId, String status) throws SQLException, ClassNotFoundException {
        return orderDAO.update(new Order(status, orderId));
    }

    @Override
    public OrderItemDTO getOrderItems(int orderId) {
        return null;
    }

    @Override
    public List<OrderDTO> searchOrders(String search) throws SQLException, ClassNotFoundException {
        List<OrderDTO> list = new ArrayList<>();
        for (Order order : orderDAO.search(search)) {
            list.add(convertToDTO(order));
        }
        return list;
    }

    @Override
    public List<OrderDTO> getAllOrders() throws SQLException, ClassNotFoundException {
        List<OrderDTO> list = new ArrayList<>();
        for (Order order : orderDAO.getAll()) {
            list.add(convertToDTO(order));
        }
        return list;
    }

    @Override
    public ArrayList<OrderDTO> getAll() throws SQLException, ClassNotFoundException {
        return null;
    }
    private OrderDTO convertToDTO(Order order) {
        return new OrderDTO(
                order.getOrderId(),
                order.getOrderCode(),
                order.getCustomerId(),
                order.getCustomerName(),
                order.getStaffId(),
                order.getStaffName(),
                order.getOrderTime(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getPaymentMethod(),
                order.getNotes()
        );
    }
}