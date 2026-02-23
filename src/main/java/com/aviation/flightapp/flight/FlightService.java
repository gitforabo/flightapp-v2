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
        // 1 Получаем из репозитории FlightEntity объекты
        List<FlightEntity> allFlightEntities = flightRepository.searchByFilter(
            filter.flightNumber(), // поли объекта Record
            filter.arrivalCity(),
            filter.delay());
        
        // 2 Превращаем список Entity в список DTO
        return allFlightEntities.stream()
            .map(flightMapper::toDto) // Для каждого элемента вызываем маппер
            .toList(); // Собираем результат в List
    }

    // Пример бизнес-логики: найти рейсы с высоким приоритетом
    // public List<FlightEntity> getHighPriorityFlights() {
    //     return flightRepository.findAll().stream()
    //             .filter(f -> f.calculatePriority() > 50)
    //             .toList();
    // }
}
