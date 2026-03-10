package com.chethana.restaurant_management_system.bo.custom.impl;

import com.chethana.restaurant_management_system.bo.custom.StaffBO;
import com.chethana.restaurant_management_system.dao.DAOFactory;
import com.chethana.restaurant_management_system.dao.custom.ReservationDAO;
import com.chethana.restaurant_management_system.dao.custom.StaffDAO;
import com.chethana.restaurant_management_system.dto.CustomerDTO;
import com.chethana.restaurant_management_system.dto.StaffDTO;
import com.chethana.restaurant_management_system.entity.Customer;
import com.chethana.restaurant_management_system.entity.Staff;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StaffBOImpl implements StaffBO {
    StaffDAO staffDAO = (StaffDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.STAFF);

    @Override
    public boolean saveStaff(StaffDTO staff) throws SQLException, ClassNotFoundException {
        return staffDAO.save(new Staff(staff.getStaffId(),staff.getStaffCode(),staff.getName(),staff.getEmail(),staff.getContact(),staff.getRole(),staff.getUsername(),staff.getPassword(),staff.getHireDate(),staff.getStatus()));
    }

    @Override
    public boolean updateStaff(StaffDTO staff) throws SQLException, ClassNotFoundException {
        return staffDAO.update(new Staff(staff.getStaffId(),staff.getStaffCode(),staff.getName(),staff.getEmail(),staff.getContact(),staff.getRole(),staff.getUsername(),staff.getPassword(),staff.getHireDate(),staff.getStatus()));
    }

    @Override
    public boolean deleteStaff(int staffId) throws SQLException, ClassNotFoundException {
        return staffDAO.delete(staffId);
    }

    @Override
    public ArrayList<StaffDTO> getAllStaff() throws SQLException, ClassNotFoundException {
        ArrayList<Staff> staffs = staffDAO.getAll();
        ArrayList<StaffDTO> staffDTOS = new ArrayList<>();
        for (Staff staff : staffs) {
            staffDTOS.add(new StaffDTO(staff.getStaffId(),staff.getStaffCode(),staff.getName(),staff.getEmail(),staff.getContact(),staff.getRole(),staff.getUsername(),staff.getPassword(),staff.getHireDate(),staff.getStatus()));
        }
        return staffDTOS;
    }

    @Override
    public ArrayList<StaffDTO> searchStaff(String text) throws SQLException, ClassNotFoundException {
        ArrayList<Staff> staffs = staffDAO.search(text);
        ArrayList<StaffDTO> staffDTOS = new ArrayList<>();
        for (Staff staff : staffs) {
            staffDTOS.add(new StaffDTO(staff.getStaffId(),staff.getStaffCode(),staff.getName(),staff.getEmail(),staff.getContact(),staff.getRole(),staff.getUsername(),staff.getPassword(),staff.getHireDate(),staff.getStatus()));
        }

        return staffDTOS;
    }

    @Override
    public String getDistinctRoles() {
        return "";
    }

    @Override
    public List<StaffDTO> getStaffByRole(String role) {
        return List.of();
    }

    @Override
    public StaffDTO getStaffById(int staffId) {
        return null;
    }

    @Override
    public boolean checkStaffCodeExists(String trim) {
        return false;
    }

    @Override
    public boolean checkUsernameExists(String trim) {
        return false;
    }
}
