package com.chethana.restaurant_management_system.dao.custom.impl;

import com.chethana.restaurant_management_system.dao.CRUDUtil;
import com.chethana.restaurant_management_system.dao.custom.CustomerDAO;
import com.chethana.restaurant_management_system.entity.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class CustomerDAOImpl implements CustomerDAO {
    @Override
    public ArrayList<Customer> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rs = CRUDUtil.execute("SELECT * FROM customer");
        ArrayList<Customer> customers = new ArrayList<Customer>();
        return getCustomers(rs, customers);
    }

    private ArrayList<Customer> getCustomers(ResultSet rs, ArrayList<Customer> customers) throws SQLException {
        while (rs.next()) {
            int customerId = rs.getInt("customer_id");
            String customerCode = rs.getString("customer_code");
            String name = rs.getString("name");
            String email = rs.getString("email");
            String contact = rs.getString("contact");
            Customer entity = new Customer(customerId, customerCode, name, email, contact);
            customers.add(entity);
        }
        return customers;
    }

    @Override
    public boolean save(Customer customer) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute(

                "INSERT INTO customer (customer_code,name,email,contact) VALUES (?,?,?,?)",
                customer.getCustomerCode(),
                customer.getName(),
                customer.getEmail(),
                customer.getContact()
        );
    }

    @Override
    public boolean update(Customer customer) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute(
                "UPDATE customer SET customer_code=?,name=?,email=?,contact=? WHERE customer_id=?",
                customer.getCustomerCode(),
                customer.getName(),
                customer.getEmail(),
                customer.getContact(),
                customer.getCustomerId()
        );
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM Customer WHERE customer_id=?", id);
    }

    @Override
    public Customer find(int id) throws SQLException, ClassNotFoundException {
         ResultSet rs = CRUDUtil.execute(
                "SELECT * FROM customer WHERE customer_id=?", id);
         if(rs.next()) {
             return new Customer(
             rs.getInt("customer_id"),
             rs.getString("customer_code"),
             rs.getString("name"),
             rs.getString("email"),
             rs.getString("contact")
             );
         }
        return null;
    }

    @Override
    public ArrayList<Customer> findAll() throws SQLException, ClassNotFoundException {
        ResultSet rs = CRUDUtil.execute("SELECT * FROM customer");
        ArrayList<Customer> customers = new ArrayList<>();
        return getCustomers(rs, customers);
    }

    @Override
    public ArrayList<Customer> search(String text) throws SQLException, ClassNotFoundException {

        ResultSet rst = CRUDUtil.execute(
                "SELECT * FROM customer WHERE customer_code LIKE ? OR name LIKE ? OR email LIKE ? OR contact LIKE ?",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%",
                "%" + text + "%"
        );

        ArrayList<Customer> customerList = new ArrayList<>();

        while (rst.next()) {
            customerList.add(
                    new Customer(
                            rst.getInt("customer_id"),
                            rst.getString("customer_code"),
                            rst.getString("name"),
                            rst.getString("email"),
                            rst.getString("contact")
                    )
            );
        }

        return customerList;

    }
}
