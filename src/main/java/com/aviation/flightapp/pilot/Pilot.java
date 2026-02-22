package com.aviation.flightapp.pilot;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pilot {
    private Long id;
    private String name;  
    private Integer experienceYears;
}
