package com.chethana.restaurant_management_system.view.tdm;

import org.jetbrains.annotations.NotNull;

public class CustomerTM implements Comparable<CustomerTM>{
    private int customerId;
    private String name;
    private String email;
    private String contact;

    public CustomerTM(){}

    public CustomerTM(int customerId, String name, String email, String contact) {
        this.customerId = customerId;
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



    @Override
    public int compareTo( CustomerTM o) {
        return this.name.compareTo(o.name);

    }
}
