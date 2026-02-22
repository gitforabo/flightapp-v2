package com.aviation.flightapp.flight;

import java.time.LocalDateTime;

import com.aviation.flightapp.airport.AirportEntity;
import com.aviation.flightapp.cargoflight.CargoFlightEntity;
import com.aviation.flightapp.passengerflight.PassengerFlightEntity;
import com.aviation.flightapp.pilot.PilotEntity;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity // сущность БД. Один репозиторий (FlightRepository) = Одна независимая сущность (Entity).
@Table(name = "flights") // Имя таблицы
@Inheritance(strategy = InheritanceType.SINGLE_TABLE) // Все наследники в одной таблице
@DiscriminatorColumn(name = "flight_type") // Колонка для различения типов
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "flight_type", visible = true)
@JsonSubTypes({
        @JsonSubTypes.Type(value = PassengerFlightEntity.class, name = "PASSENGER"),
        @JsonSubTypes.Type(value = CargoFlightEntity.class, name = "CARGO")
})
public abstract class FlightEntity {
    @Id // Первичный ключ
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Автоинкремент (1, 2, 3...) создаеться в БД
    private Long id;

    @Column(name = "flight_number", nullable = false)
    @NotBlank(message = "Номер рейса не может быть пустым") // Валидация, не пропускает пустых
    private String flightNumber;

    @ManyToOne
    @JoinColumn(name = "departure_airport_id") // В таблице flights появится колонка departure_airport_id
    @NotNull(message = "Аэропорт вылета должен быть указан")
    private AirportEntity departureAirport;

    @NotBlank(message = "Город прибытия обязателен")
    private String arrivalCity;

    @NotNull(message = "Время прибытия обязательно")
    private LocalDateTime arrivalTime;

    @Min(value = 0, message = "Задержка не может быть отрицательной")
    private int delay;

    @ManyToOne
    @JoinColumn(name = "pilot_id") // В таблице flights появится колонка pilot_id
    private PilotEntity pilot;

    //protected abstract int calculatePriority();
}
