package com.chethana.restaurant_management_system.bo.custom.impl;

import com.chethana.restaurant_management_system.bo.custom.CustomerBO;
import com.chethana.restaurant_management_system.dao.CrudDAO;
import com.chethana.restaurant_management_system.dao.DAOFactory;
import com.chethana.restaurant_management_system.dao.custom.CustomerDAO;
import com.chethana.restaurant_management_system.dao.custom.impl.CustomerDAOImpl;
import com.chethana.restaurant_management_system.dto.CustomerDTO;
import com.chethana.restaurant_management_system.entity.Customer;

import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerBOImpl implements CustomerBO {

    CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);
    @Override
    public boolean saveCustomer(CustomerDTO customer) throws SQLException, ClassNotFoundException {
      return  customerDAO.save(new Customer(customer.getCustomerId(), customer.getCustomerCode(), customer.getName(), customer.getEmail(), customer.getContact()));

    }

    @Override
    public boolean updateCustomer(CustomerDTO customer) throws SQLException, ClassNotFoundException {
        return customerDAO.update(new Customer(customer.getCustomerId(),customer.getCustomerCode(),customer.getName(),customer.getEmail(),customer.getContact()));

    }

    @Override
    public boolean deleteCustomer(int id) throws SQLException, ClassNotFoundException {
       return customerDAO.delete(id);
    }

    @Override
    public ArrayList<CustomerDTO> getAllCustomers() throws SQLException, ClassNotFoundException {
        ArrayList<Customer> customers = customerDAO.getAll();
        ArrayList<CustomerDTO> customerDTO = new ArrayList<>();
        for (Customer customer : customers) {
            customerDTO.add(new CustomerDTO(customer.getCustomerId(), customer.getCustomerCode(), customer.getName(), customer.getEmail(), customer.getContact()));
        }
        return customerDTO;
    }

    @Override
    public ArrayList<CustomerDTO> searchCustomers(String text) throws SQLException, ClassNotFoundException {
        ArrayList<Customer> customers = customerDAO.search(text);
        ArrayList<CustomerDTO> customerDTO = new ArrayList<>();
        for (Customer customer : customers) {
            customerDTO.add(new CustomerDTO(customer.getCustomerId(), customer.getCustomerCode(), customer.getName(), customer.getEmail(), customer.getContact()));
        }

        return customerDTO;
    }

    @Override
    public void printCustomerReport() {

    }

    @Override
    public boolean checkCustomerCodeExists(String trim) {
        return false;
    }

    @Override
    public boolean checkEmailExists(String email) {
        return false;
    }
}
