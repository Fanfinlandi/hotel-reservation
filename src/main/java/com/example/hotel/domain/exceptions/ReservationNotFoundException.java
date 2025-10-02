package com.example.hotel.domain.exceptions;

public class ReservationNotFoundException extends DomainException {
    public ReservationNotFoundException(String message) { super(message); }
}
