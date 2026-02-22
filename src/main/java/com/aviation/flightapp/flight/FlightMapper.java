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

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class FlightMapper {
    private final AirportRepository airportRepository;
    private final PilotRepository pilotRepository;

    // ENTITY -> DTO
    // Конвертирует JPA Entity в DTO объект для отправки клиенту (Controller ->
    // JSON)
    // Hibernate Entity нельзя отдавать напрямую наружу (плохая практика).
    public Flight toDto(FlightEntity flightEntity) {
        if (flightEntity == null) {
            return null;
        }
        Flight flight; // Создаем DTO нужного типа (Passenger или Cargo)

        // Проверяем тип Entity
        if (flightEntity instanceof PassengerFlightEntity pfe) {
            PassengerFlight pf = new PassengerFlight(); // Создаем Passenger DTO
            pf.setPassengerCount(pfe.getPassengerCount()); // Копируем специфическое поле
            flight = pf; // DTO = PassengerFlight

        } else if (flightEntity instanceof CargoFlightEntity cfe) {
            CargoFlight cf = new CargoFlight(); // Создаем Cargo DTO
            cf.setCargoWeight(cfe.getCargoWeight()); // Копируем специфическое поле
            flight = cf;

        } else { // Если тип неизвестен — это ошибка архитектуры
            throw new IllegalArgumentException(
                    "Неизвестный тип рейса: " + flightEntity.getClass().getName());
        }
        mapEntityToDto(flightEntity, flight); // Копируем общие поля
        return flight; // возвращаем нужный DTO
    }

    // DTO -> ENTITY
    // Конвертирует DTO (пришедший из JSON) в JPA Entity для сохранения в БД
    public FlightEntity toEntity(Flight flight) {
        if (flight == null) {
            return null;
        }
        FlightEntity flightEntity;

        // Проверяем тип DTO
        if (flight instanceof PassengerFlight pf) {
            PassengerFlightEntity pfe = new PassengerFlightEntity();
            pfe.setPassengerCount(pf.getPassengerCount()); // Копируем специфическое поле
            flightEntity = pfe;

        } else if (flight instanceof CargoFlight cf) {
            CargoFlightEntity cfe = new CargoFlightEntity();
            cfe.setCargoWeight(cf.getCargoWeight()); // Копируем специфическое поле
            flightEntity = cfe;

        } else {
            throw new IllegalArgumentException(
                    "Неизвестный тип рейса: " + flight.getClass().getName());
        }

        mapDtoToEntity(flight, flightEntity); // Копируем общие поля
        return flightEntity; // возвращаем нужный ENTITY
    }

    // BASE ENTITY -> DTO
    // Копирует общие поля из Entity в DTO
    private void mapEntityToDto(FlightEntity entity, Flight flight) {
        flight.setId(entity.getId()); // ID генерируется БД — обязательно копируем
        flight.setFlightNumber(entity.getFlightNumber());
        // Конвертируем AirportEntity -> Airport DTO
        flight.setDepartureAirport(mapAirportToDto(entity.getDepartureAirport()));
        flight.setArrivalCity(entity.getArrivalCity());
        flight.setArrivalTime(entity.getArrivalTime());
        flight.setDelay(entity.getDelay());
        // Конвертируем PilotEntity -> Pilot DTO
        flight.setPilot(mapPilotToDto(entity.getPilot()));
    }

    // BASE DTO -> ENTITY
    // Копирует общие поля из DTO в Entity
    private void mapDtoToEntity(Flight flight, FlightEntity entity) {
        entity.setId(flight.getId()); // Важно для UPDATE операций
        entity.setFlightNumber(flight.getFlightNumber());
        // Получаем managed AirportEntity
        entity.setDepartureAirport(mapAirportToEntity(flight.getDepartureAirport()));
        entity.setArrivalCity(flight.getArrivalCity());
        entity.setArrivalTime(flight.getArrivalTime());
        entity.setDelay(flight.getDelay());
        // Получаем managed PilotEntity
        entity.setPilot(mapPilottToEntity(flight.getPilot()));
    }

    // AIRPORT DTO -> ENTITY
    public AirportEntity mapAirportToEntity(Airport airport) {
        if (airport == null) {
            return null;
        }
        // Если есть ID — получаем существующий Airport из БД
        if (airport.getId() != null) {
            return airportRepository.findById(airport.getId())
                    .orElseThrow(() -> new RuntimeException("Airport not found id=" + airport.getId()));
        }
        // Если ID нет — создаем новый Airport
        AirportEntity airportEntity = new AirportEntity();
        airportEntity.setCode(airport.getCode());
        airportEntity.setName(airport.getName());
        airportEntity.setCity(airport.getCity());

        return airportRepository.save(airportEntity); // Сохраняем в БД, чтобы объект стал managed
    }

    // PILOT DTO -> ENTITY
    public PilotEntity mapPilottToEntity(Pilot pilot) {
        if (pilot == null) {
            return null;
        }
        // Если есть ID — получаем из БД
        if (pilot.getId() != null) {
            return pilotRepository.findById(pilot.getId())
                    .orElseThrow(() -> new RuntimeException("Pilot not found id=" + pilot.getId()));
        }
        // Если нет ID — создаем нового Pilot
        PilotEntity pilotEntity = new PilotEntity();
        pilotEntity.setName(pilot.getName());
        pilotEntity.setExperienceYears(pilot.getExperienceYears());

        return pilotRepository.save(pilotEntity); // Сохраняем в БД, чтобы объект стал managed
    }

    // ENTITY -> DTO (Airport)
    private Airport mapAirportToDto(AirportEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Airport(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getCity());
    }

    // ENTITY -> DTO (Pilot)
    private Pilot mapPilotToDto(PilotEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Pilot(
                entity.getId(),
                entity.getName(),
                entity.getExperienceYears());
    }
}