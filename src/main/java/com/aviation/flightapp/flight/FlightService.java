package com.aviation.flightapp.flight;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service // Помечаем класс как сервис для бизнес-логики
@AllArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final FlightMapper mapper;

    public Flight createFlight(Flight flightToCreate) {
        FlightEntity entityToSave = mapper.toEntity(flightToCreate);
        FlightEntity savedEntity = flightRepository.save(entityToSave); // Сохраняем в реппо
        return mapper.toDto(savedEntity); // конвертируем обратно в DTO
    }

    // Пример бизнес-логики: найти рейсы с высоким приоритетом
    // public List<FlightEntity> getHighPriorityFlights() {
    //     return flightRepository.findAll().stream()
    //             .filter(f -> f.calculatePriority() > 50)
    //             .toList();
    // }
}
