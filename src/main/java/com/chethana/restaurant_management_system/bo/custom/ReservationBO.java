package com.chethana.restaurant_management_system.bo.custom;

import com.chethana.restaurant_management_system.bo.SuperBO;
import com.chethana.restaurant_management_system.dto.CustomerDTO;
import com.chethana.restaurant_management_system.dto.ReservationDTO;
import com.chethana.restaurant_management_system.entity.Reservation;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface ReservationBO extends SuperBO {

    public boolean saveReservation(ReservationDTO reservation) throws SQLException, ClassNotFoundException;
    public boolean updateReservation(ReservationDTO reservation) throws SQLException, ClassNotFoundException;
    public boolean deleteReservation(int id) throws SQLException, ClassNotFoundException;
    int getTotalReservationsCount();
    int getReservationsCountByStatus(String confirmed);
    int getTodayReservationsCount();
    int getTotalGuestsCount();
    List<ReservationDTO> getReservationsByDate(LocalDate date);
    List<ReservationDTO> getReservationsByStatus(String status);
    boolean updateReservationStatus(int reservationId, String confirmed);
    List<CustomerDTO> getAllCustomersForCombo();

    List<ReservationDTO> getAllReservations();

    List<ReservationDTO> searchReservations(String search);
}
