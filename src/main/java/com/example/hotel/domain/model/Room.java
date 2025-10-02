package com.example.hotel.domain.model;

public class Room {
    private Long id;
    private String number;
    private int capacity;

    public Room(Long id, String number, int capacity) {
        this.id = id; this.number = number; this.capacity = capacity;
    }

    public Long getId() { return id; }
    public String getNumber() { return number; }
    public int getCapacity() { return capacity; }
}
