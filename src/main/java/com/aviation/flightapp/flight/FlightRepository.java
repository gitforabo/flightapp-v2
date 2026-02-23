package com.aviation.flightapp.flight;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FlightRepository extends JpaRepository<FlightEntity, Long>{
    
    // JPQL запрос, который умеет игнорировать пустые фильтры
    /* Логика (:param IS NULL OR field = :param):
       - Если клиент не прислал flightNumber, то ":flightNumber IS NULL" станет true.
       - По правилам логики (true OR что-угодно) всегда дает true.
       - Значит, это условие не будет фильтровать записи, и поиск вернет всё.
    */
    @Query("""
        SELECT r from FlightEntity r
             LEFT JOIN FETCH r.departureAirport
             LEFT JOIN FETCH r.pilot
             WHERE (:flightNumber IS NULL OR r.flightNumber = :flightNumber)
             AND (:arrivalCity IS NULL OR r.arrivalCity = :arrivalCity)
             AND (:delay IS NULL OR r.delay = :delay)
        """)
    List<FlightEntity> searchByFilter(
        @Param("flightNumber") String flightNumber,
        @Param("arrivalCity") String arrivalCity,
        @Param("delay") Integer delay
    );
}
