package com.example.hotel.domain.repository;

import com.example.hotel.domain.model.Room;

import java.util.List;
import java.util.Optional;

public interface RoomRepository {
    Room save(Room room);
    Optional<Room> findById(Long id);
    List<Room> findAll();
    void delete(Long id);
}
