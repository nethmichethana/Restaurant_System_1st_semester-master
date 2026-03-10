package com.chethana.restaurant_management_system.dao.custom.impl;

import com.chethana.restaurant_management_system.dao.CRUDUtil;
import com.chethana.restaurant_management_system.dao.custom.StaffDAO;
import com.chethana.restaurant_management_system.entity.Customer;
import com.chethana.restaurant_management_system.entity.Staff;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class StaffDAOImpl implements StaffDAO {
    @Override
    public ArrayList<Staff> getAll() throws SQLException, ClassNotFoundException {

        ResultSet rs = CRUDUtil.execute("SELECT * FROM staff");
        ArrayList<Staff> staff = new ArrayList<Staff>();
        return getStaff(rs, staff);
    }
    private ArrayList<Staff> getStaff(ResultSet rs, ArrayList<Staff> staff) throws SQLException {
        while (rs.next()) {
            int staffId = rs.getInt("staff_id");
            String staffCode = rs.getString("staff_code");
            String name = rs.getString("name");
            String email = rs.getString("email");
            String contact = rs.getString("contact");
            String role = rs.getString("role");
            String username = rs.getString("username");
            String password = rs.getString("password");
            LocalDate hireDate = rs.getDate("hire_date").toLocalDate();
            String status = rs.getString("status");

            Staff entity = new Staff(staffId, staffCode, name, email, contact,role,username, password, hireDate, status);
            staff.add(entity);
        }
        return staff;
    }

    @Override
    public boolean save(Staff staff) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("INSERT INTO staff (staff_id,staff_code,name,email,contact,role,username,password,hire_date,status) VALUES (?,?,?,?,?,?,?,?,?,?)",
                staff.getStaffId(),
                staff.getStaffCode(),
                staff.getName(),
                staff.getEmail(),
                staff.getContact(),
                staff.getRole(),
                staff.getUsername(),
                staff.getPassword(),
                staff.getHireDate(),
                staff.getStatus()
        );
    }

    @Override
    public boolean update(Staff staff) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("UPDATE staff SET staff_id=?,staff_code=?,name=?,email=?,contact=?,role=?,username=?,password=?,hire_date=?,status=? WHERE staff_id=?",
                staff.getStaffId(),
                staff.getStaffCode(),
                staff.getName(),
                staff.getEmail(),
                staff.getContact(),
                staff.getRole(),
                staff.getUsername(),
                staff.getPassword(),
                staff.getHireDate(),
                staff.getStatus(),
                staff.getStaffId()
        );
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM staff WHERE staff_id=?", id);
    }

    @Override
    public Staff find(int id) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public ArrayList<Staff> findAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public ArrayList<Staff> search(String searchText) throws SQLException, ClassNotFoundException{
        ResultSet rs = CRUDUtil.execute("SELECT * FROM staff WHERE name LIKE ? OR email LIKE ? OR staff_code LIKE ? OR contact LIKE ?",

                "%" + searchText + "%",
                     "%" + searchText + "%",
                     "%" + searchText + "%",
                     "%" + searchText + "%"
        );
        ArrayList<Staff> staffList = new ArrayList<>();

        while (rs.next()) {
            staffList.add(
                    new Staff(
             rs.getInt("staff_id"),
             rs.getString("staff_code"),
             rs.getString("name"),
             rs.getString("email"),
             rs.getString("contact"),
             rs.getString("role"),
             rs.getString("username"),
             rs.getString("password"),
             rs.getDate("hire_date").toLocalDate(),
             rs.getString("status")
                    )

            );


        }
        return staffList;

    }
}
