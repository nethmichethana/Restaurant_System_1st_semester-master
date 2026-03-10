package com.chethana.restaurant_management_system.dao;

import java.sql.SQLException;
import java.util.ArrayList;

public interface CrudDAO<T> extends SuperDAO {

    public ArrayList<T> getAll() throws SQLException, ClassNotFoundException;
    boolean save(T CustomerDTO) throws SQLException, ClassNotFoundException ;
    boolean update(T entity) throws SQLException, ClassNotFoundException;
    boolean delete(int id) throws SQLException, ClassNotFoundException;
    T find(int id) throws SQLException, ClassNotFoundException;
    ArrayList<T> findAll() throws SQLException, ClassNotFoundException;
    ArrayList<T> search(String text) throws SQLException, ClassNotFoundException;



}
