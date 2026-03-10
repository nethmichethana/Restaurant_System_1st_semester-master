package com.chethana.restaurant_management_system.dao.custom.impl;

import com.chethana.restaurant_management_system.dao.CRUDUtil;
import com.chethana.restaurant_management_system.dao.custom.OrderDAO;
import com.chethana.restaurant_management_system.entity.Order;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderDAOImpl implements OrderDAO {
    @Override
    public ArrayList<Order> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT o.order_id, o.order_code, o.customer_id, c.name AS customer_name, " +
                "o.staff_id, s.name AS staff_name, o.order_time, o.total_amount, o.status, o.payment_method, o.notes " +
                "FROM orders o " +
                "JOIN customer c ON o.customer_id = c.customer_id " +
                "JOIN staff s ON o.staff_id = s.staff_id " +
                "ORDER BY o.order_time DESC";

        ResultSet rs = CRUDUtil.execute(sql);
        ArrayList<Order> list = new ArrayList<>();
        while(rs.next()){
            list.add(new Order(
                    rs.getInt("order_id"),
                    rs.getString("order_code"),
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getInt("staff_id"),
                    rs.getString("staff_name"),
                    rs.getTimestamp("order_time").toLocalDateTime(),
                    rs.getBigDecimal("total_amount"),
                    rs.getString("status"),
                    rs.getString("payment_method"),
                    rs.getString("notes")
            ));
        }
        return list;
    }
    @Override
    public boolean save(Order order) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("INSERT INTO orders (customer_id, staff_id, total_amount, status, payment_method, notes) VALUES (?, ?, ?, ?, ?, ?)",
                order.getCustomerId(),
                order.getStaffId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getPaymentMethod(),
                order.getNotes());
    }

    @Override
    public boolean update(Order order) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("UPDATE orders SET status=? WHERE order_id=?",
                order.getStatus(),
                order.getOrderId());

    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM orders WHERE order_id=?", id);
    }


    @Override
    public Order find(int id) throws SQLException, ClassNotFoundException {
        String sql = "SELECT o.order_id, o.order_code, o.customer_id, c.name AS customer_name, " +
                "o.staff_id, s.name AS staff_name, o.order_time, o.total_amount, o.status, o.payment_method, o.notes " +
                "FROM orders o " +
                "JOIN customer c ON o.customer_id = c.customer_id " +
                "JOIN staff s ON o.staff_id = s.staff_id " +
                "WHERE o.order_id=?";
        ResultSet rs = CRUDUtil.execute(sql, id);
        if(rs.next()){
            return new Order(
                    rs.getInt("order_id"),
                    rs.getString("order_code"),
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getInt("staff_id"),
                    rs.getString("staff_name"),
                    rs.getTimestamp("order_time").toLocalDateTime(),
                    rs.getBigDecimal("total_amount"),
                    rs.getString("status"),
                    rs.getString("payment_method"),
                    rs.getString("notes")
            );
        }
        return null;
    }


    @Override
    public ArrayList<Order> findAll() throws SQLException, ClassNotFoundException {
        return getAll();
    }
    @Override
    public ArrayList<Order> search(String text) throws SQLException, ClassNotFoundException {
        String sql = "SELECT o.order_id, o.order_code, o.customer_id, c.name AS customer_name, " +
                "o.staff_id, s.name AS staff_name, o.order_time, o.total_amount, o.status, o.payment_method, o.notes " +
                "FROM orders o " +
                "JOIN customer c ON o.customer_id = c.customer_id " +
                "JOIN staff s ON o.staff_id = s.staff_id " +
                "WHERE c.name LIKE ? OR s.name LIKE ? OR o.order_code LIKE ? OR o.status LIKE ?";
        ResultSet rs = CRUDUtil.execute(sql, "%" + text + "%", "%" + text + "%", "%" + text + "%", "%" + text + "%");
        ArrayList<Order> list = new ArrayList<>();
        while(rs.next()){
            list.add(new Order(
                    rs.getInt("order_id"),
                    rs.getString("order_code"),
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getInt("staff_id"),
                    rs.getString("staff_name"),
                    rs.getTimestamp("order_time").toLocalDateTime(),
                    rs.getBigDecimal("total_amount"),
                    rs.getString("status"),
                    rs.getString("payment_method"),
                    rs.getString("notes")
            ));
        }
        return list;
    }
}
