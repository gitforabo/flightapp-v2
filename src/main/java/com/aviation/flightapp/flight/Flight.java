package com.aviation.flightapp.flight;

import java.time.LocalDateTime;

import com.aviation.flightapp.airport.Airport;
import com.aviation.flightapp.pilot.Pilot;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public abstract class Flight {
    private Long id;
    private String flightNumber;
    private Airport departureAirport;
    private String arrivalCity;
    private LocalDateTime arrivalTime;
    private int delay;
    private Pilot pilot;
}