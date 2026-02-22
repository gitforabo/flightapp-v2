package com.aviation.flightapp.passengerflight;

import com.aviation.flightapp.flight.FlightEntity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("PASSENGER")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PassengerFlightEntity extends FlightEntity {
    private int passengerCount;

    // @Override
    // protected int calculatePriority() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'calculatePriority'");
    // }
}
