package com.aviation.flightapp;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.aviation.flightapp.airport.Airport;
import com.aviation.flightapp.airport.AirportRepository;
import com.aviation.flightapp.cargoflight.CargoFlight;
import com.aviation.flightapp.flight.FlightMapper;
import com.aviation.flightapp.flight.FlightRepository;
import com.aviation.flightapp.passengerflight.PassengerFlight;
import com.aviation.flightapp.pilot.Pilot;
import com.aviation.flightapp.pilot.PilotRepository;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
// Заполняем БД начальными данными
public class DataInitializer implements CommandLineRunner {

    private final FlightRepository flightRepository;
    private final AirportRepository airportRepository;
    private final PilotRepository pilotRepository;
    private final FlightMapper flightMapper;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- Наполнение базы данных начальными данными ---");

        Airport almaty = new Airport();
        almaty.setCode("ALA");
        almaty.setName("Almaty International Airport");
        almaty.setCity("Almaty");

        Airport astana = new Airport();
        astana.setName("Nursultan Nazarbayev International");
        astana.setCode("NQZ");
        astana.setCity("Astana");

        Airport nyc = new Airport();
        nyc.setName("John F. Kennedy International");
        nyc.setCode("JFK");
        nyc.setCity("New York");

        airportRepository.save(flightMapper.mapAirportToEntity(almaty));
        airportRepository.save(flightMapper.mapAirportToEntity(astana));
        airportRepository.save(flightMapper.mapAirportToEntity(astana));

        Pilot pilot1 = Pilot.builder()
                .name("Kasym-Jomart Tokaev")
                .experienceYears(5)
                .build();

        Pilot pilot2 = Pilot.builder()
                .name("Nursultan Nazarbayev")
                .experienceYears(30)
                .build();

        pilotRepository.save(flightMapper.mapPilottToEntity(pilot1));
        pilotRepository.save(flightMapper.mapPilottToEntity(pilot2));

        PassengerFlight p1 = new PassengerFlight();
        p1.setFlightNumber("PA-501");
        p1.setDepartureAirport(nyc);
        p1.setArrivalCity("London");
        p1.setArrivalTime(LocalDateTime.now().plusHours(5));
        p1.setDelay(15);
        p1.setPilot(pilot2);
        p1.setPassengerCount(255);

        PassengerFlight p2 = new PassengerFlight();
        p2.setFlightNumber("PA-503");
        p2.setDepartureAirport(astana);
        p2.setArrivalCity("Paris");
        p2.setArrivalTime(LocalDateTime.now().plusHours(7));
        p2.setDelay(15);
        p2.setPilot(pilot1);
        p2.setPassengerCount(255);

        CargoFlight c1 = new CargoFlight();
        c1.setFlightNumber("CA-502");
        c1.setDepartureAirport(astana);
        c1.setArrivalCity("Paris");
        c1.setArrivalTime(LocalDateTime.now().plusHours(7));
        c1.setDelay(15);
        c1.setPilot(pilot1);
        c1.setCargoWeight(255);

        CargoFlight c2 = new CargoFlight();
        c2.setFlightNumber("CA-504");
        c2.setDepartureAirport(astana);
        c2.setArrivalCity("Paris");
        c2.setArrivalTime(LocalDateTime.now().plusHours(7));
        c2.setDelay(15);
        c2.setPilot(pilot1);
        c2.setCargoWeight(255);

        flightRepository.save(flightMapper.toEntity(p1));
        flightRepository.save(flightMapper.toEntity(p2));
        flightRepository.save(flightMapper.toEntity(c1));
        flightRepository.save(flightMapper.toEntity(c2));

        System.out.println("--- Данные успешно сохранены! ---");
        System.out.println("Аэропортов в базе: " + airportRepository.count());
        System.out.println("Рейсов в базе: " + flightRepository.count());
    }
}