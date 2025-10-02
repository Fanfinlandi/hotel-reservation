package com.example.hotel.application.service;

import com.example.hotel.application.usecase.*;
import com.example.hotel.domain.exceptions.ReservationNotFoundException;
import com.example.hotel.domain.model.Reservation;
import com.example.hotel.domain.repository.ReservationRepository;

import java.util.List;

public class ReservationService implements CreateReservationUseCase, ReadReservationUseCase, UpdateReservationUseCase, DeleteReservationUseCase {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public Reservation create(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException("Reservation not found: " + id));
    }

    @Override
    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation update(Reservation reservation) {
        if (reservation.getId() == null || reservationRepository.findById(reservation.getId()).isEmpty()) {
            throw new ReservationNotFoundException("Reservation not found: " + reservation.getId());
        }
        return reservationRepository.save(reservation);
    }

    @Override
    public void delete(Long id) {
        reservationRepository.delete(id);
    }
}
