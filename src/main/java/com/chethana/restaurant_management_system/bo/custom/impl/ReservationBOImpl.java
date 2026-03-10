package com.chethana.restaurant_management_system.bo.custom.impl;

import com.chethana.restaurant_management_system.bo.custom.ReservationBO;
import com.chethana.restaurant_management_system.dao.DAOFactory;
import com.chethana.restaurant_management_system.dao.custom.CustomerDAO;
import com.chethana.restaurant_management_system.dao.custom.ReservationDAO;
import com.chethana.restaurant_management_system.dto.CustomerDTO;
import com.chethana.restaurant_management_system.dto.ReservationDTO;
import com.chethana.restaurant_management_system.entity.Customer;
import com.chethana.restaurant_management_system.entity.Reservation;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationBOImpl implements ReservationBO {

    ReservationDAO reservationDAO = (ReservationDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.RESERVATION);
    CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER);

    public boolean saveReservation(ReservationDTO reservation) throws SQLException, ClassNotFoundException {
        return reservationDAO.save(new Reservation(reservation.getCustomerId(),reservation.getReservationDate(),reservation.getReservationTime(),reservation.getStatus(),reservation.getNumberOfGuests()));


    }

    @Override
    public boolean updateReservation(ReservationDTO reservation)
            throws SQLException, ClassNotFoundException {

        return reservationDAO.update(new Reservation(

                reservation.getReservationId(),
                reservation.getCustomerId(),
                reservation.getReservationDate(),
                reservation.getReservationTime(),
                reservation.getStatus(),
                reservation.getNumberOfGuests()

        ));
    }

    @Override
    public boolean deleteReservation(int id) throws SQLException, ClassNotFoundException {
        return reservationDAO.delete(id);
    }

    @Override
    public int getTotalReservationsCount() {
        return 0;
    }

    @Override
    public int getReservationsCountByStatus(String confirmed) {
        return 0;
    }

    @Override
    public int getTodayReservationsCount() {
        return 0;
    }

    @Override
    public int getTotalGuestsCount() {
        return 0;
    }

    @Override
    public List<ReservationDTO> getReservationsByDate(LocalDate date) {
        return List.of();
    }

    @Override
    public List<ReservationDTO> getReservationsByStatus(String status) {
        return List.of();
    }

    @Override
    public boolean updateReservationStatus(int reservationId, String confirmed) {
        return false;
    }
    @Override
    public List<CustomerDTO> getAllCustomersForCombo() {

        try {

            List<Customer> customers = customerDAO.getAll();
            List<CustomerDTO> list = new ArrayList<>();

            for (Customer c : customers) {

                list.add(new CustomerDTO(
                        c.getCustomerId(),
                        c.getCustomerCode(),
                        c.getName(),
                        c.getEmail(),
                        c.getContact()
                ));
            }

            return list;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return List.of();
    }

    @Override
    public List<ReservationDTO> getAllReservations() {

        try {

            List<Reservation> list = reservationDAO.getAll();

            List<ReservationDTO> dtoList = new ArrayList<>();

            for (Reservation r : list) {

                dtoList.add(new ReservationDTO(
                        r.getReservationId(),
                        r.getCustomerId(),
                        r.getCustomerName(),
                        r.getCustomerContact(),
                        r.getReservationDate(),
                        r.getReservationTime(),
                        r.getNumberOfGuests(),
                        r.getTableNumber(),
                        r.getStatus(),
                        r.getSpecialRequests()
                ));
            }

            return dtoList;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return List.of();
    }

    @Override
    public List<ReservationDTO> searchReservations(String search) {
        return List.of();
    }
}
