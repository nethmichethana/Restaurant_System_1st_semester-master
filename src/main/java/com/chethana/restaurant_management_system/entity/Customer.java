package com.chethana.restaurant_management_system.entity;

public class Customer {
    private int customerId;
    private String customerCode;
    private String name;
    private String email;
    private String contact;



    public Customer(String customerId, String customerCode, String name, String email, String contact) {}

    public Customer(int customerId, String customerCode, String name, String email, String contact) {
        this.customerId = customerId;
        this.customerCode = customerCode;
        this.name = name;
        this.email = email;
        this.contact = contact;

    }



    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
