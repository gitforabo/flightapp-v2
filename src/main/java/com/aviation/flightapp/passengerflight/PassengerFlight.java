package com.aviation.flightapp.passengerflight;

import com.aviation.flightapp.flight.Flight;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PassengerFlight extends Flight {
    private int passengerCount;
}
