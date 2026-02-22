package com.aviation.flightapp.flight;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service // Помечаем класс как сервис для бизнес-логики
@AllArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final FlightMapper mapper;

    // Добавление рейса (Spring сам поймет, Passenger это или Cargo по данным из JSON)
    public Flight createFlight(Flight flightToCreate) { // получаем DTO и возвращаем DTO
        var entityToSave = mapper.toEntity(flightToCreate); // DTO -> Entity
        FlightEntity savedEntity = flightRepository.save(entityToSave); // сохраняем в репо
        return mapper.toDto(savedEntity); // Entity -> DTO 
    }

    // public List<Flight> getAllFlights() {
    //     return flightRepository.findAll();
    // }

    // Пример бизнес-логики: найти рейсы с высоким приоритетом
    public List<FlightEntity> getHighPriorityFlights() {
        return flightRepository.findAll().stream()
                .filter(f -> f.calculatePriority() > 50)
                .toList();
    }
}
