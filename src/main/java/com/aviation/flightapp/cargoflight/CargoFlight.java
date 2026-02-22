package com.aviation.flightapp.cargoflight;

import com.aviation.flightapp.flight.Flight;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CargoFlight extends Flight {
    private double cargoWeight;
}
