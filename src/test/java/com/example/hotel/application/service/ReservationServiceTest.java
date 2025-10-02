package com.example.hotel.application.service;

import com.example.hotel.domain.exceptions.ReservationNotFoundException;
import com.example.hotel.domain.model.Reservation;
import com.example.hotel.inmemory.InMemoryReservationRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservationServiceTest {
    @Test
    void testCreateAndFindReservation() {
        var repository = new InMemoryReservationRepository();
        var service = new ReservationService(repository);

        Reservation reservation = new Reservation(
                1L, null, null,
                LocalDate.of(2025,1,1),
                LocalDate.of(2025,1,5)
        );

        service.create(reservation);

        Reservation found = service.getById(1L);
        assertEquals(1L, found.getId());
    }

    @Test
    void testReservationNotFound() {
        var service = new ReservationService(new InMemoryReservationRepository());
        assertThrows(ReservationNotFoundException.class, () -> service.getById(99L));
    }
}
