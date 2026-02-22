package com.aviation.flightapp.flight;

import org.springframework.stereotype.Component;

import com.aviation.flightapp.airport.Airport;
import com.aviation.flightapp.airport.AirportEntity;
import com.aviation.flightapp.airport.AirportRepository;
import com.aviation.flightapp.cargoflight.CargoFlight;
import com.aviation.flightapp.cargoflight.CargoFlightEntity;
import com.aviation.flightapp.passengerflight.PassengerFlight;
import com.aviation.flightapp.passengerflight.PassengerFlightEntity;
import com.aviation.flightapp.pilot.Pilot;
import com.aviation.flightapp.pilot.PilotEntity;
import com.aviation.flightapp.pilot.PilotRepository;

@Component
public class FlightMapper {

    private final AirportRepository airportRepository;
    private final PilotRepository pilotRepository;

    public FlightMapper(AirportRepository airportRepository, PilotRepository pilotRepository) {
        this.airportRepository = airportRepository;
        this.pilotRepository = pilotRepository;
    }

    // Entity → DTO
    public Flight toDto(FlightEntity flightEntity) {
        if (flightEntity instanceof PassengerFlightEntity pfe) {
            PassengerFlight pf = new PassengerFlight();
            mapEntityToDto(pfe, pf);
            pf.setPassengerCount(pfe.getPassengerCount());
            return pf;
        } else if (flightEntity instanceof CargoFlightEntity cfe) {
            CargoFlight cf = new CargoFlight();
            mapEntityToDto(cfe, cf);
            cf.setCargoWeight(cfe.getCargoWeight());
            return cf;
        }
        throw new IllegalArgumentException("Неизвестный тип рейса: " + flightEntity.getClass());
    }

    // DTO → Entity
    public FlightEntity toEntity(Flight flight) {
        if (flight instanceof PassengerFlight pf) {
            PassengerFlightEntity pfe = new PassengerFlightEntity();
            mapDtoToEntity(pf, pfe);
            pfe.setPassengerCount(pf.getPassengerCount());
            return pfe;
        } else if (flight instanceof CargoFlight cf) {
            CargoFlightEntity cfe = new CargoFlightEntity();
            mapDtoToEntity(cf, cfe);
            cfe.setCargoWeight(cf.getCargoWeight());
            return cfe;
        }
        throw new IllegalArgumentException("Неизвестный тип DTO");
    }

    private void mapEntityToDto(FlightEntity entity, Flight flight) {
        flight.setFlightNumber(entity.getFlightNumber());
        if (entity.getDepartureAirport() != null)
            flight.setDepartureAirport(mapAirportToDto(entity.getDepartureAirport()));
        flight.setArrivalCity(entity.getArrivalCity());
        flight.setArrivalTime(entity.getArrivalTime());
        flight.setDelay(entity.getDelay());
        flight.setPilot(mapPilotToDto(entity.getPilot()));
    }

    private void mapDtoToEntity(Flight flight, FlightEntity entity) {
        entity.setFlightNumber(flight.getFlightNumber());
        entity.setArrivalCity(flight.getArrivalCity());
        entity.setArrivalTime(flight.getArrivalTime());
        entity.setDelay(flight.getDelay());
    }

    private Airport mapAirportToDto(AirportEntity entity) {
        if (entity == null)
            return null;
        return new Airport(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getCity());
    }

    private Pilot mapPilotToDto(PilotEntity entity) {
        if (entity == null)
            return null;
        return new Pilot(
                entity.getId(),
                entity.getName(),
                entity.getExperienceYears());
    }

}