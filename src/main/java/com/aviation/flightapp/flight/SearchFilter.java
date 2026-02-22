package com.aviation.flightapp.flight;

public record SearchFilter(
    String flightNumber,
    String arrivalCity,
    int delay
) {
    
}
