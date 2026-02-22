package com.aviation.flightapp.flight;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service // Помечаем класс как сервис для бизнес-логики
@AllArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final FlightMapper flightMapper;

    public Flight createFlight(Flight flightToCreate) {
        FlightEntity entityToSave = flightMapper.toEntity(flightToCreate);
        FlightEntity savedEntity = flightRepository.save(entityToSave); // Сохраняем в реппо
        return flightMapper.toDto(savedEntity); // конвертируем обратно в DTO
    }

    public List<Flight> searchAllByFilter(SearchFilter filter) {
        List<FlightEntity> allFlightEntities = flightRepository.searchByFilter(
            filter.flightNumber(), 
            filter.arrivalCity(), 
            filter.delay());
        
        return allFlightEntities.stream().map(flightMapper::toDto).toList();
    }

    // Пример бизнес-логики: найти рейсы с высоким приоритетом
    // public List<FlightEntity> getHighPriorityFlights() {
    //     return flightRepository.findAll().stream()
    //             .filter(f -> f.calculatePriority() > 50)
    //             .toList();
    // }
}
