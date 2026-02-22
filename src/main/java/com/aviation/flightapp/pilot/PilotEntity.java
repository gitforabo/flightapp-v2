package com.aviation.flightapp.pilot;

import java.util.List;

import com.aviation.flightapp.flight.FlightEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pilots")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PilotEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Имя пилота не может быть пустым")
    @Column(name = "pilot_name", nullable = false)
    private String name;  

    @Min(value = 0, message = "Опыт не может быть отрицательным") 
    @Column(name = "experience_years", nullable = false)
    private Integer experienceYears;

    // СВЯЗЬ: Один пилот — много рейсов
    // mappedBy = "pilot" означает, что в классе Flight должно быть поле "pilot"
    @OneToMany(mappedBy = "pilot") 
    private List<FlightEntity> flights;
}
