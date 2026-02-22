package com.aviation.flightapp.flight;

import java.time.LocalDateTime;

import com.aviation.flightapp.airport.Airport;
import com.aviation.flightapp.cargoflight.CargoFlight;
import com.aviation.flightapp.passengerflight.PassengerFlight;
import com.aviation.flightapp.pilot.Pilot;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "flight_type", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = PassengerFlight.class, name = "PASSENGER"),
        @JsonSubTypes.Type(value = CargoFlight.class, name = "CARGO")
})
public abstract class Flight {
    private Long id;
    private String flightNumber;
    private Airport departureAirport;
    private String arrivalCity;
    private LocalDateTime arrivalTime;
    private int delay;
    private Pilot pilot;
}