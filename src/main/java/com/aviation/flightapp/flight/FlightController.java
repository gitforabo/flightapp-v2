package com.aviation.flightapp.flight;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/flights")
@AllArgsConstructor
public class FlightController {

    private final FlightService flightService;

    // МЕТОД ДЛЯ ДОБАВЛЕНИЯ
    @PostMapping // 
    public Flight addFlight(@RequestBody @Valid Flight flightToCreate) { // @RequestBody превращает JSON из запроса в объект Java
        return flightService.createFlight(flightToCreate); // @Valid не пропускает некорректные данные
    } // Структура БД напрямую жестко НЕ связывается с API, работает DTO
    /*
      {
        "flight_type": "PASSENGER",
        "arrivalCity": "Shymkent",
        "arrivalTime": "2026-02-22T15:30:00",
        "delay": 80,
        "passengerCount": 15,
        "departureAirport": {
            "code": "JFK",
            "name": "Kennedy International",
            "city": "New York"
        },
        "flightNumber": "KC333",
        "pilot": {
            "name": "Nursultan Nazarbayev",
            "experienceYears": 30
        }
      }
    */

    @GetMapping // http://localhost:8080/api/flights?delay=15&flightNumber=PA-501
    public List<Flight> getAllFlight(
        @RequestParam(name = "flightNumber", required = false) String flightNumber,
        @RequestParam(name = "arrivalCity", required = false) String arrivalCity,
        @RequestParam(name = "delay", required = false) Integer delay
    ) {
        // Упаковываем параметры в объект-фильтр (Record SearchFilter)
        var filter = new SearchFilter(flightNumber, arrivalCity, delay);
        return flightService.searchAllByFilter(filter);
    }

}
