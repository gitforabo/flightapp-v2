package com.aviation.flightapp.flight;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aviation.flightapp.airport.AirportEntity;
import com.aviation.flightapp.airport.AirportRepository;
import com.aviation.flightapp.pilot.PilotEntity;
import com.aviation.flightapp.pilot.PilotRepository;

import lombok.AllArgsConstructor;

@Service // Помечаем класс как сервис для бизнес-логики
@AllArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final AirportRepository airportRepository;
    private final PilotRepository pilotRepository;
    private final FlightMapper mapper;

    // Добавление рейса (Spring сам поймет, Passenger это или Cargo по данным из JSON)
    // public Flight createFlight(Flight flightToCreate) { // получаем DTO и возвращаем DTO
    //     var entityToSave = mapper.toEntity(flightToCreate); // DTO -> Entity
    //     FlightEntity savedEntity = flightRepository.save(entityToSave); // сохраняем в репо
    //     return mapper.toDto(savedEntity); // Entity -> DTO 
    // }

    public Flight createFlight(Flight flightToCreate) {
        // 1. Конвертируем DTO в Entity (поля будут заполнены, но аэропорт может быть "пустым" объектом)
        FlightEntity entityToSave = mapper.toEntity(flightToCreate);

        // 2. ИСПРАВЛЕНИЕ: Достаем настоящий аэропорт из БД по ID
        if (flightToCreate.getDepartureAirport() != null && flightToCreate.getDepartureAirport().getId() != null) {
            Long airportId = flightToCreate.getDepartureAirport().getId();
            
            // Находим аэропорт. Если его нет — бросаем ошибку.
            AirportEntity managedAirport = airportRepository.findById(airportId)
                .orElseThrow(() -> new RuntimeException("Аэропорт с ID " + airportId + " не найден в базе!"));
            
            // Принудительно устанавливаем "живой" объект аэропорта в сущность полета
            entityToSave.setDepartureAirport(managedAirport);
        }

        if (flightToCreate.getPilot() != null && flightToCreate.getPilot().getId() != null) {
            Long pilotId = flightToCreate.getPilot().getId();
            PilotEntity realPilot = pilotRepository.findById(pilotId)
                .orElseThrow(() -> new RuntimeException("Пилот с ID " + pilotId + " не найден!"));
            entityToSave.setPilot(realPilot);
        }

        // 3. Сохраняем и конвертируем обратно в DTO
        FlightEntity savedEntity = flightRepository.save(entityToSave);
        return mapper.toDto(savedEntity);
    }

    // Пример бизнес-логики: найти рейсы с высоким приоритетом
    public List<FlightEntity> getHighPriorityFlights() {
        return flightRepository.findAll().stream()
                .filter(f -> f.calculatePriority() > 50)
                .toList();
    }
}
