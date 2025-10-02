package com.example.hotel.domain;

import com.example.hotel.domain.model.Guest;
import com.example.hotel.domain.model.Reservation;
import com.example.hotel.domain.model.Room;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservationTest {
    @Test
    void reservationFields() {
        Guest guest = new Guest(1L, "Jan Kowalski", "jan@example.com");
        Room room = new Room(1L, "101", 2);
        Reservation r = new Reservation(1L, guest, room, LocalDate.of(2025,6,1), LocalDate.of(2025,6,5));
        assertEquals(1L, r.getId());
        assertEquals("Jan Kowalski", r.getGuest().getName());
        assertEquals("101", r.getRoom().getNumber());
    }
}
