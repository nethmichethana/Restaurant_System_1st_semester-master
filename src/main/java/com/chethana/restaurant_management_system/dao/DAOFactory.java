package com.chethana.restaurant_management_system.dao;

import com.chethana.restaurant_management_system.dao.custom.impl.*;

public class DAOFactory {
    private static DAOFactory instance;
    private DAOFactory(){}
    public static DAOFactory getInstance(){return instance == null ? instance = new DAOFactory() : instance;}

    public enum DAOTypes{
        INVENTORY, CUSTOMER,MENU,ORDER,RESERVATION,STAFF
    }
    public SuperDAO getDAO(DAOTypes type){
        switch (type){
            case CUSTOMER:
                return new CustomerDAOImpl();
            case INVENTORY:
                return new InventoryDAOImpl();
            case MENU:
                return new MenuItemDAOImpl();
            case ORDER:
                return new OrderDAOImpl();
            case RESERVATION:
                return new ReservationDAOImpl();
            case STAFF:
                return new StaffDAOImpl();

            default:
                return null;
        }
    }


}
