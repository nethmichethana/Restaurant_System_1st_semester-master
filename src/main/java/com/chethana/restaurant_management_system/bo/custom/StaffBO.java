package com.chethana.restaurant_management_system.bo.custom;

import com.chethana.restaurant_management_system.bo.SuperBO;
import com.chethana.restaurant_management_system.dto.CustomerDTO;
import com.chethana.restaurant_management_system.dto.StaffDTO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface StaffBO extends SuperBO {
    boolean saveStaff(StaffDTO staff) throws SQLException, ClassNotFoundException;

    boolean updateStaff(StaffDTO staff) throws SQLException, ClassNotFoundException;

    boolean deleteStaff(int staffId) throws SQLException, ClassNotFoundException;

    ArrayList<StaffDTO> getAllStaff() throws SQLException, ClassNotFoundException;

    ArrayList<StaffDTO> searchStaff(String text) throws SQLException, ClassNotFoundException;

    String getDistinctRoles();

    List<StaffDTO> getStaffByRole(String role);

    StaffDTO getStaffById(int staffId);

    boolean checkStaffCodeExists(String trim);

    boolean checkUsernameExists(String trim);
}
