package com.example.hotel.domain.repository;

import com.example.hotel.domain.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    Reservation save(Reservation reservation);
    Optional<Reservation> findById(Long id);
    List<Reservation> findAll();
    void delete(Long id);
}
