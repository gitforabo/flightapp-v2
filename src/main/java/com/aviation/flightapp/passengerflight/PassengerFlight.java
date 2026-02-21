package com.aviation.flightapp.passengerflight;

import com.aviation.flightapp.flight.Flight;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PassengerFlight extends Flight {
    private int passengerCount;
}
