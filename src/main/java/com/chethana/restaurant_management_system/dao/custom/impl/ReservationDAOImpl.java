package com.chethana.restaurant_management_system.dao.custom.impl;

import com.chethana.restaurant_management_system.dao.CRUDUtil;
import com.chethana.restaurant_management_system.dao.custom.ReservationDAO;
import com.chethana.restaurant_management_system.entity.Reservation;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ReservationDAOImpl implements ReservationDAO {
    @Override
    public ArrayList<Reservation> getAll() throws SQLException, ClassNotFoundException {

        ResultSet rs = CRUDUtil.execute(
                "SELECT r.reservation_id,r.customer_id,c.name,c.contact," +
                        "r.date,r.time,r.number_of_guests,r.table_number,r.status,r.special_requests " +
                        "FROM reservation r JOIN customer c ON r.customer_id=c.customer_id"
        );

        ArrayList<Reservation> list = new ArrayList<>();

        while (rs.next()) {

            Reservation r = new Reservation();

            r.setReservationId(rs.getInt("reservation_id"));
            r.setCustomerId(rs.getInt("customer_id"));
            r.setCustomerName(rs.getString("name"));
            r.setCustomerContact(rs.getString("contact"));

            r.setReservationDate(rs.getDate("date").toLocalDate());
            r.setReservationTime(rs.getTime("time").toLocalTime());

            r.setNumberOfGuests(rs.getInt("number_of_guests"));
            r.setTableNumber(rs.getString("table_number"));
            r.setStatus(rs.getString("status"));
            r.setSpecialRequests(rs.getString("special_requests"));

            list.add(r);
        }

        return list;
    }

    @Override
    public boolean save(Reservation reservation) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("INSERT INTO reservation (customer_id, date, time, number_of_guests, status, special_requests) VALUES (?, ?, ?, ?, ?, ?)",
                reservation.getCustomerId(),
                reservation.getReservationDate(),
                reservation.getReservationTime(),
                reservation.getNumberOfGuests(),
                reservation.getStatus(),
                reservation.getSpecialRequests());
    }

    @Override
    public boolean update(Reservation reservation) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("UPDATE reservation SET customer_id=?, date=?, time=?, number_of_guests=?, status=?, special_requests=? WHERE reservation_id=?",
                reservation.getCustomerId(),
                reservation.getReservationDate(),
                reservation.getReservationTime(),
                reservation.getNumberOfGuests(),
                reservation.getStatus(),
                reservation.getSpecialRequests(),
                reservation.getReservationId()

                );
    }

    @Override
    public boolean delete(int id) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM reservation WHERE reservation_id=?", id);
    }

    @Override
    public Reservation find(int id) throws SQLException, ClassNotFoundException {

        ResultSet rs = CRUDUtil.execute(
                "SELECT * FROM reservation WHERE reservation_id=?",
                id
        );

        if (rs.next()) {

            return new Reservation(
                    rs.getInt("reservation_id"),
                    rs.getInt("customer_id"),
                    rs.getDate("date").toLocalDate(),
                    rs.getTime("time").toLocalTime(),
                    rs.getString("status"),
                    rs.getInt("number_of_guests")
            );
        }

        return null;
    }

    @Override
    public ArrayList<Reservation> findAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public ArrayList<Reservation> search(String text) throws SQLException, ClassNotFoundException {
        return null;
    }
}
