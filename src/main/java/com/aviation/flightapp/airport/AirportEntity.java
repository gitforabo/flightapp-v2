package com.aviation.flightapp.airport;

import java.util.List;

import com.aviation.flightapp.flight.FlightEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "airports")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AirportEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code; 
    private String name; 
    private String city; 

    // Обратная связь: список рейсов, вылетающих отсюда
    @OneToMany(mappedBy = "departureAirport") // указывает на поле departureAirport в классе FlightEntity
    private List<FlightEntity> departingFlights;
}
