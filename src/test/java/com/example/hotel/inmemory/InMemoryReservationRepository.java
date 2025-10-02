package com.example.hotel.inmemory;

import com.example.hotel.domain.model.Reservation;
import com.example.hotel.domain.repository.ReservationRepository;

import java.util.*;

public class InMemoryReservationRepository implements ReservationRepository {
    private final Map<Long, Reservation> storage = new HashMap<>();

    @Override
    public Reservation save(Reservation reservation) {
        storage.put(reservation.getId(), reservation);
        return reservation;
    }

    @Override
    public Optional<Reservation> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Reservation> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }
}
