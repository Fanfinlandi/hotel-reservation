package com.example.hotel.application.usecase;

import com.example.hotel.domain.model.Reservation;

public interface CreateReservationUseCase {
    Reservation create(Reservation reservation);
}
