package com.chethana.restaurant_management_system.bo.custom;

import com.chethana.restaurant_management_system.bo.SuperBO;
import com.chethana.restaurant_management_system.dto.CustomerDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface CustomerBO extends SuperBO {


    boolean saveCustomer(CustomerDTO customer) throws SQLException, ClassNotFoundException;

    boolean updateCustomer(CustomerDTO customer) throws SQLException, ClassNotFoundException;

    boolean deleteCustomer(int customerId) throws SQLException, ClassNotFoundException;

    ArrayList<CustomerDTO> getAllCustomers() throws SQLException, ClassNotFoundException;

    ArrayList<CustomerDTO> searchCustomers(String text) throws SQLException, ClassNotFoundException;

    void printCustomerReport();

    boolean checkEmailExists(String email);

    boolean checkCustomerCodeExists(String trim);
}

