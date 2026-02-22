package com.aviation.flightapp.cargoflight;

import com.aviation.flightapp.flight.FlightEntity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("CARGO")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CargoFlightEntity extends FlightEntity{
    private double cargoWeight;

    // @Override
    // protected int calculatePriority() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'calculatePriority'");
    // }
}
