package com.example.hotel.domain.model;

import java.time.LocalDate;

public class Reservation {
    private Long id;
    private Guest guest;
    private Room room;
    private LocalDate startDate;
    private LocalDate endDate;

    public Reservation(Long id, Guest guest, Room room, LocalDate startDate, LocalDate endDate) {
        this.id = id; this.guest = guest; this.room = room; this.startDate = startDate; this.endDate = endDate;
    }

    public Long getId() { return id; }
    public Guest getGuest() { return guest; }
    public Room getRoom() { return room; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
}
