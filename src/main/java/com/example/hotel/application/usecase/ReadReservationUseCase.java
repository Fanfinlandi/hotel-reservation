package com.example.hotel.application.usecase;

import com.example.hotel.domain.model.Reservation;

import java.util.List;

public interface ReadReservationUseCase {
    Reservation getById(Long id);
    List<Reservation> getAll();
}
