package com.aviation.flightapp.flight;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/flights")
@AllArgsConstructor
public class FlightController {

    private final FlightService flightService;

    @PostMapping // // МЕТОД ДЛЯ ДОБАВЛЕНИЯ
    public Flight addFlight(@RequestBody @Valid Flight flightToCreate) { // @RequestBody превращает JSON из запроса в объект Java
        return flightService.createFlight(flightToCreate); // @Valid не пропускает некорректные данные
    } // Структура БД напрямую жестко НЕ связывается с API, работает DTO

}
