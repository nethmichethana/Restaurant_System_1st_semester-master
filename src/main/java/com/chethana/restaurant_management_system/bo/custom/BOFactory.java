package com.chethana.restaurant_management_system.bo.custom;

import com.chethana.restaurant_management_system.bo.SuperBO;
import com.chethana.restaurant_management_system.bo.custom.impl.*;

public class BOFactory {

    private static BOFactory instance;

    private BOFactory() {
    }

    public static BOFactory getInstance() {
        return instance == null ? instance = new BOFactory() : instance;
    }

    public enum BOTypes {
        CUSTOMER,INVENTORY,MENU,QUERY,RESERVATION
    }

    public SuperBO getBOFactory(BOTypes boType) {
        switch (boType) {
            case CUSTOMER:
                return new CustomerBOImpl();
            case INVENTORY:
                return new InventoryBOImpl();
            case MENU:
                return new MenuItemBOImpl();
//            case ORDER:
//                return new OrderBOImpl();
            case QUERY:
//                return new QueryBOImpl();
            case RESERVATION:
                return new ReservationBOImpl();
            default:
                return null;
        }

    }
}
